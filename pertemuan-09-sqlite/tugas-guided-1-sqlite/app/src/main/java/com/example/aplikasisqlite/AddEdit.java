package com.example.aplikasisqlite;

import androidx.appcompat.app.AppCompatActivity;
import android.content.*;
import android.os.Bundle;
import android.widget.*;
import com.example.aplikasisqlite.helper.DbHelper;

public class AddEdit extends AppCompatActivity {

    EditText edtNama, edtAlamat;
    Button btnSubmit, btnCancel;
    DbHelper dbHelper;
    String id, nama, alamat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        dbHelper = new DbHelper(this);
        edtNama = findViewById(R.id.edt_nama);
        edtAlamat = findViewById(R.id.edt_alamat);
        btnSubmit = findViewById(R.id.btn_submit);
        btnCancel = findViewById(R.id.btn_cancel);

        id = getIntent().getStringExtra("id");
        nama = getIntent().getStringExtra("nama");
        alamat = getIntent().getStringExtra("alamat");

        if (id != null) {
            edtNama.setText(nama);
            edtAlamat.setText(alamat);
        }

        btnSubmit.setOnClickListener(v -> {
            String namaInput = edtNama.getText().toString();
            String alamatInput = edtAlamat.getText().toString();

            if (id == null) {
                dbHelper.insert(namaInput, alamatInput);
                Toast.makeText(this, "Data disimpan", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.update(id, namaInput, alamatInput);
                Toast.makeText(this, "Data diupdate", Toast.LENGTH_SHORT).show();
            }
            finish();
        });

        btnCancel.setOnClickListener(v -> finish());
    }
}
