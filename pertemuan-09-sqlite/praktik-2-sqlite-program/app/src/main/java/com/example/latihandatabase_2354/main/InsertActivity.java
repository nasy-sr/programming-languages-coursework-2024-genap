package com.example.latihandatabase_2354.main;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import com.example.latihandatabase_2354.R;
import com.example.latihandatabase_2354.control.AndroidOpenDbHelper;
import com.example.latihandatabase_2354.model.User;

public class InsertActivity extends Activity {

    private EditText editUsername, editPassword;
    private AndroidOpenDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert);

        dbHelper = new AndroidOpenDbHelper(this);
        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        Button saveButton = findViewById(R.id.buttonSave);
        Button cancelButton = findViewById(R.id.buttonCancel);

        saveButton.setOnClickListener(v -> {
            String username = editUsername.getText().toString();
            String password = editPassword.getText().toString();
            dbHelper.insert(new User(username, password));
            finish();
        });

        cancelButton.setOnClickListener(v -> finish());
    }
}
