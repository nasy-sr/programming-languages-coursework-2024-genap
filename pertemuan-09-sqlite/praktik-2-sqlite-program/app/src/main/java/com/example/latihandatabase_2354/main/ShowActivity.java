package com.example.latihandatabase_2354.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import com.example.latihandatabase_2354.R;
import com.example.latihandatabase_2354.control.AndroidOpenDbHelper;
import com.example.latihandatabase_2354.model.User;
import java.util.ArrayList;
import java.util.List;

public class ShowActivity extends Activity {

    AndroidOpenDbHelper dbHelper;
    List<User> userList;
    List<String> usernames;
    ArrayAdapter<String> adapter;
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.list_data);

        dbHelper = new AndroidOpenDbHelper(this);
        listView = findViewById(R.id.listView);
        Button addNewData = findViewById(R.id.buttonAdd);

        addNewData.setOnClickListener(v -> {
            Intent intent = new Intent(ShowActivity.this, InsertActivity.class);
            startActivity(intent);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(ShowActivity.this, UpdateAndDelete.class);
            intent.putExtra("username", userList.get(position).getUsername());
            intent.putExtra("password", userList.get(position).getPassword());
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadList();
    }

    private void loadList() {
        userList = dbHelper.getAllUsers();
        usernames = new ArrayList<>();
        for (User user : userList) {
            usernames.add(user.getUsername());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, usernames);
        listView.setAdapter(adapter);
    }
}
