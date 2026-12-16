package com.example.aplikasicatatanharian_2354;

import android.Manifest;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

public class InsertAndViewActivity extends AppCompatActivity implements View.OnClickListener {

    public static final int REQUEST_CODE_STORAGE = 100;
    private EditText edtFileName, edtContent;
    private Button btnSimpan;

    private boolean isEditMode = false;
    private String namaFile = "";
    private String isiAwal = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert_and_view);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        edtFileName = findViewById(R.id.editFilename);
        edtContent = findViewById(R.id.editContent);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnSimpan.setOnClickListener(this);

        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("filename")) {
            namaFile = extras.getString("filename");
            edtFileName.setText(namaFile);
            edtFileName.setEnabled(false); // tidak boleh ubah nama saat edit
            isEditMode = true;
            getSupportActionBar().setTitle("Ubah Catatan");
            if (periksaIzinPenyimpanan()) {
                bacaFile();
            }
        } else {
            getSupportActionBar().setTitle("Tambah Catatan");
        }

        if (Build.VERSION.SDK_INT >= 23) {
            periksaIzinPenyimpanan();
        }
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnSimpan) {
            if (periksaIzinPenyimpanan()) {
                if (!isiAwal.equals(edtContent.getText().toString())) {
                    tampilkanDialogKonfirmasiPenyimpanan();
                } else {
                    finish();
                }
            }
        }
    }

    private boolean periksaIzinPenyimpanan() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                return true;
            } else {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_CODE_STORAGE);
                return false;
            }
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE_STORAGE && grantResults.length > 0 &&
                grantResults[0] == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            if (isEditMode) {
                bacaFile();
            }
        }
    }

    private void bacaFile() {
        File file = new File(getExternalFilesDir(null) + "/kominfo.proyek1", namaFile);
        if (file.exists()) {
            StringBuilder builder = new StringBuilder();
            try {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    builder.append(line).append("\n");
                }
                reader.close();
                isiAwal = builder.toString();
                edtContent.setText(isiAwal);
            } catch (IOException e) {
                Toast.makeText(this, "Gagal membaca file", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void simpanFile() {
        String nama = edtFileName.getText().toString();
        String isi = edtContent.getText().toString();

        if (nama.isEmpty()) {
            Toast.makeText(this, "Nama file tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        String path = getExternalFilesDir(null) + "/kominfo.proyek1";
        File folder = new File(path);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, nama);
        try {
            FileOutputStream fos = new FileOutputStream(file, false);
            fos.write(isi.getBytes());
            fos.flush();
            fos.close();
            Toast.makeText(this, "Catatan disimpan", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Gagal menyimpan", Toast.LENGTH_SHORT).show();
        }

        finish();
    }

    private void tampilkanDialogKonfirmasiPenyimpanan() {
        new AlertDialog.Builder(this)
                .setTitle("Simpan Catatan")
                .setMessage("Apakah Anda yakin ingin menyimpan catatan ini?")
                .setPositiveButton("Ya", (dialog, which) -> simpanFile())
                .setNegativeButton("Tidak", null)
                .show();
    }

    @Override
    public void onBackPressed() {
        if (!isiAwal.equals(edtContent.getText().toString())) {
            tampilkanDialogKonfirmasiPenyimpanan();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
