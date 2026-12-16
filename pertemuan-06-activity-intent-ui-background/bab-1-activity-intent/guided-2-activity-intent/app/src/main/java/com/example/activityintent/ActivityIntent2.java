package com.example.activityintent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ActivityIntent2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intent2);

        Button next = (Button) findViewById(R.id.button2);
        next.setOnClickListener(v -> {
            // Membuka Activity MainActivity
            startActivity(new Intent(ActivityIntent2.this, MainActivity.class));
        });
    }
}
