package com.example.latihandatabase_2354.main;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import com.example.latihandatabase_2354.R;
import com.example.latihandatabase_2354.control.AndroidOpenDbHelper;
import com.example.latihandatabase_2354.model.User;

public class UpdateAndDelete extends Activity {

    private EditText editUsername, editPassword;
    private AndroidOpenDbHelper dbHelper;
    private String oldUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.update_and_delete);

        dbHelper = new AndroidOpenDbHelper(this);
        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        Button updateButton = findViewById(R.id.buttonUpdate);
        Button deleteButton = findViewById(R.id.buttonDelete);
        Button cancelButton = findViewById(R.id.buttonCancel);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            oldUsername = bundle.getString("username");
            editUsername.setText(oldUsername);
            editPassword.setText(bundle.getString("password"));
        }

        updateButton.setOnClickListener(v -> {
            String newUsername = editUsername.getText().toString();
            String newPassword = editPassword.getText().toString();
            dbHelper.delete(oldUsername);
            dbHelper.insert(new User(newUsername, newPassword));
            finish();
        });

        deleteButton.setOnClickListener(v -> {
            dbHelper.delete(oldUsername);
            finish();
        });

        cancelButton.setOnClickListener(v -> finish());
    }
}
