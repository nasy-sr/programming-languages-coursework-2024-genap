package com.example.activityintent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Aktifkan fitur EdgeToEdge
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Atur padding untuk sistem bar (atas/bawah)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inisialisasi tombol dan buat intent
        Button next = findViewById(R.id.button);
        next.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ActivityIntent2.class);
            startActivity(intent);
        });
    }
}
