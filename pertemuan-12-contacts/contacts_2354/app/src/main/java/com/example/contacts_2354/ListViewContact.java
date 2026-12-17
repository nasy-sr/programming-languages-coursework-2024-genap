package com.example.contacts_2354;

import android.Manifest;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.util.ArrayList;
import java.util.List;

public class ListViewContact extends AppCompatActivity {

    private final List<ModelContact> myList = new ArrayList<>();
    private ListView listView;
    private AdapterContact adapter;
    private Button btnAdd;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        listView = findViewById(R.id.listKontak);
        btnAdd = findViewById(R.id.btnAdd);
        searchView = findViewById(R.id.searchView);

        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.READ_CONTACTS, Manifest.permission.WRITE_CONTACTS}, 1);

        getContacts();

        btnAdd.setOnClickListener(v -> gotoInsert());

        listView.setOnItemClickListener((parent, view, position, id) -> {
            ModelContact kontak = adapter.getItem(position);

            AlertDialog.Builder dialog = new AlertDialog.Builder(ListViewContact.this);
            dialog.setTitle("Detail Kontak");
            dialog.setMessage("Nama: " + kontak.getNama() + "\nTelepon: " + kontak.getPhone());

            dialog.setPositiveButton("Hapus", (d, which) -> {
                deleteContact(kontak.getPhone());
            });

            dialog.setNegativeButton("Tutup", null);

            dialog.setNeutralButton("Edit", (d, which) -> {
                Intent intent = new Intent(ListViewContact.this, InsertContact.class);
                intent.putExtra("nama", kontak.getNama());
                intent.putExtra("phone", kontak.getPhone());
                startActivity(intent);
            });

            dialog.show();
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.getFilter().filter(query);
                hideKeyboard();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return true;
            }
        });
    }

    private void getContacts() {
        myList.clear();
        ContentResolver cr = getContentResolver();
        Cursor cursor = cr.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);

        if (cursor != null) {
            int nameIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME);
            int phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);

            while (cursor.moveToNext()) {
                String nama = cursor.getString(nameIndex);
                String phone = cursor.getString(phoneIndex);
                myList.add(new ModelContact(nama, phone));
            }
            cursor.close();
        }

        adapter = new AdapterContact(this, R.layout.activity_contact, myList);
        listView.setAdapter(adapter);
        Toast.makeText(this, myList.size() + " kontak ditemukan", Toast.LENGTH_SHORT).show();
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
                    int deleted = cr.delete(uri, null, null);
                    if (deleted > 0) {
                        Toast.makeText(this, "Kontak dihapus", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Gagal menghapus kontak", Toast.LENGTH_SHORT).show();
                    }
                    getContacts();
                    break;
                }
            }
            cur.close();
        }
    }

    private void gotoInsert() {
        Intent intent = new Intent(ListViewContact.this, InsertContact.class);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getContacts();
    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }
}
