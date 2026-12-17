package com.example.aplikasisqlite;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.*;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import com.example.aplikasisqlite.adapter.Adapter;
import com.example.aplikasisqlite.helper.DbHelper;
import com.example.aplikasisqlite.model.Data;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    List<Data> itemList = new ArrayList<>();
    Adapter adapter;
    DbHelper dbHelper;
    FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DbHelper(this);
        listView = findViewById(R.id.list);
        fab = findViewById(R.id.fab);

        adapter = new Adapter(this, itemList);
        listView.setAdapter(adapter);

        fab.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddEdit.class));
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            final String idx = itemList.get(position).getId();
            final CharSequence[] dialogItem = {"Edit", "Delete"};
            AlertDialog.Builder dialog = new AlertDialog.Builder(MainActivity.this);
            dialog.setItems(dialogItem, (dialog1, which) -> {
                switch (which) {
                    case 0:
                        Intent intent = new Intent(MainActivity.this, AddEdit.class);
                        intent.putExtra("id", itemList.get(position).getId());
                        intent.putExtra("nama", itemList.get(position).getNama());
                        intent.putExtra("alamat", itemList.get(position).getAlamat());
                        startActivity(intent);
                        break;
                    case 1:
                        dbHelper.delete(idx);
                        itemList.clear();
                        getAllData();
                        break;
                }
            });
            dialog.show();
            return false;
        });
    }

    private void getAllData() {
        itemList.clear();
        itemList.addAll(dbHelper.getAllData());
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getAllData();
    }
}
