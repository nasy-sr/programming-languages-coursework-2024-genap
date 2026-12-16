package com.example.inputnama_2354;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText TextNama;
    TextView LabelHasil;
    Button BtnTampil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // ⬅️ Pindahkan ke atas

        // Hubungkan ke komponen layout
        TextNama = findViewById(R.id.TxtNama);
        LabelHasil = findViewById(R.id.Label2);
        BtnTampil = findViewById(R.id.BtnTampil);
        Button BtnClear = findViewById(R.id.BtnClear);

        BtnTampil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = TextNama.getText().toString().trim();

                if (nama.isEmpty()) {
                    LabelHasil.setText("Nama belum diisi 😅");
                } else if (nama.length() < 3) {
                    LabelHasil.setText("Namanya terlalu pendek 😬");
                } else if (!nama.matches("[a-zA-Z\\s]+")) {
                    LabelHasil.setText("Nama hanya boleh huruf dan spasi ✋");
                } else {
                    LabelHasil.setText("Hai, " + nama + " 💖");
                }
            }
        });

        BtnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextNama.setText("");
                LabelHasil.setText("");
            }
        });
    }
}
