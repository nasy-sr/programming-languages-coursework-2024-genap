package com.example.contacts_2354;

import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class InsertContact extends AppCompatActivity {

    private EditText etNama, etPhone;
    private Button btnSimpan;
    private String namaExtra = null, phoneExtra = null; // data untuk mode edit

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert);

        etNama = findViewById(R.id.etNama);
        etPhone = findViewById(R.id.etPhone);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Cek apakah activity ini dibuka untuk mengedit
        namaExtra = getIntent().getStringExtra("nama");
        phoneExtra = getIntent().getStringExtra("phone");

        if (namaExtra != null && phoneExtra != null) {
            etNama.setText(namaExtra);
            etPhone.setText(phoneExtra);
            btnSimpan.setText("Perbarui Kontak");
        }

        btnSimpan.setOnClickListener(view -> {
            String nama = etNama.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (TextUtils.isEmpty(nama) || TextUtils.isEmpty(phone)) {
                Toast.makeText(this, "Nama dan nomor tidak boleh kosong", Toast.LENGTH_SHORT).show();
            } else if (namaExtra != null && phoneExtra != null) {
                // Mode Edit: hapus dulu kontak lama, lalu simpan ulang
                deleteContact(phoneExtra);
                insertContact(nama, phone);
            } else if (!contactExists(phone)) {
                insertContact(nama, phone);
            } else {
                Toast.makeText(this, "Nomor sudah ada", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean contactExists(String phoneNumber) {
        ContentResolver cr = getContentResolver();
        Cursor cursor = cr.query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                new String[]{ContactsContract.CommonDataKinds.Phone.NUMBER},
                null, null, null);

        if (cursor != null) {
            int numberIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);
            if (numberIndex != -1) {
                while (cursor.moveToNext()) {
                    String number = cursor.getString(numberIndex);
                    if (number != null &&
                            number.replaceAll("\\D", "").equals(phoneNumber.replaceAll("\\D", ""))) {
                        cursor.close();
                        return true;
                    }
                }
            }
            cursor.close();
        }
        return false;
    }

    private void insertContact(String nama, String phone) {
        ArrayList<ContentProviderOperation> ops = new ArrayList<>();

        ops.add(ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI)
                .withValue(ContactsContract.RawContacts.ACCOUNT_TYPE, null)
                .withValue(ContactsContract.RawContacts.ACCOUNT_NAME, null)
                .build());

        ops.add(ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI)
                .withValueBackReference(ContactsContract.Data.RAW_CONTACT_ID, 0)
                .withValue(ContactsContract.Data.MIMETYPE,
                        ContactsContract.CommonDataKinds.StructuredName.CONTENT_ITEM_TYPE)
                .withValue(ContactsContract.CommonDataKinds.StructuredName.DISPLAY_NAME, nama)
                .build());

        ops.add(ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI)
                .withValueBackReference(ContactsContract.Data.RAW_CONTACT_ID, 0)
                .withValue(ContactsContract.Data.MIMETYPE,
                        ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE)
                .withValue(ContactsContract.CommonDataKinds.Phone.NUMBER, phone)
                .withValue(ContactsContract.CommonDataKinds.Phone.TYPE,
                        ContactsContract.CommonDataKinds.Phone.TYPE_MOBILE)
                .build());

        try {
            getContentResolver().applyBatch(ContactsContract.AUTHORITY, ops);
            Toast.makeText(this, "Kontak berhasil disimpan", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) {
            Log.e("InsertContact", "Gagal menambahkan kontak", e);
            Toast.makeText(this, "Gagal menyimpan kontak", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteContact(String phone) {
        ContentResolver cr = getContentResolver();
        Cursor cur = cr.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);

        if (cur != null) {
            int idIndex = cur.getColumnIndex(ContactsContract.CommonDataKinds.Phone.CONTACT_ID);
            int nomorIndex = cur.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);

            while (cur.moveToNext()) {
                String id = cur.getString(idIndex);
                String nomor = cur.getString(nomorIndex);

                if (nomor != null && nomor.replaceAll("\\D", "").equals(phone.replaceAll("\\D", ""))) {
                    Uri uri = ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, Long.parseLong(id));
                    cr.delete(uri, null, null);
                    break;
                }
            }
            cur.close();
        }
    }
}

