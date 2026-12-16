package com.example.aplikasikalkulator_2354;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText angka_pertama, angka_kedua;
    Button tambah, kurang, kali, bagi, bersihkan;
    TextView hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        angka_pertama = findViewById(R.id.angka_pertama);
        angka_kedua = findViewById(R.id.angka_kedua);
        tambah = findViewById(R.id.tambah);
        kurang = findViewById(R.id.kurang);
        kali = findViewById(R.id.kali);
        bagi = findViewById(R.id.bagi);
        bersihkan = findViewById(R.id.bersihkan);
        hasil = findViewById(R.id.hasil);

        tambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!angka_pertama.getText().toString().isEmpty() &&
                        !angka_kedua.getText().toString().isEmpty()) {
                    double angka1 = Double.parseDouble(angka_pertama.getText().toString());
                    double angka2 = Double.parseDouble(angka_kedua.getText().toString());
                    double result = angka1 + angka2;
                    hasil.setText(String.valueOf(result));
                } else {
                    Toast.makeText(MainActivity.this,
                            "Mohon masukkan Angka pertama & Kedua", Toast.LENGTH_LONG).show();
                }
            }
        });

        kurang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!angka_pertama.getText().toString().isEmpty() &&
                        !angka_kedua.getText().toString().isEmpty()) {
                    double angka1 = Double.parseDouble(angka_pertama.getText().toString());
                    double angka2 = Double.parseDouble(angka_kedua.getText().toString());
                    double result = angka1 - angka2;
                    hasil.setText(String.valueOf(result));
                } else {
                    Toast.makeText(MainActivity.this,
                            "Mohon masukkan Angka pertama & Kedua", Toast.LENGTH_LONG).show();
                }
            }
        });

        kali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!angka_pertama.getText().toString().isEmpty() &&
                        !angka_kedua.getText().toString().isEmpty()) {
                    double angka1 = Double.parseDouble(angka_pertama.getText().toString());
                    double angka2 = Double.parseDouble(angka_kedua.getText().toString());
                    double result = angka1 * angka2;
                    hasil.setText(String.valueOf(result));
                } else {
                    Toast.makeText(MainActivity.this,
                            "Mohon masukkan Angka pertama & Kedua", Toast.LENGTH_LONG).show();
                }
            }
        });

        bagi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!angka_pertama.getText().toString().isEmpty() &&
                        !angka_kedua.getText().toString().isEmpty()) {
                    double angka1 = Double.parseDouble(angka_pertama.getText().toString());
                    double angka2 = Double.parseDouble(angka_kedua.getText().toString());

                    if (angka2 != 0) {
                        double result = angka1 / angka2;
                        hasil.setText(String.valueOf(result));
                    } else {
                        Toast.makeText(MainActivity.this,
                                "Tidak bisa dibagi dengan nol", Toast.LENGTH_LONG).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this,
                            "Mohon masukkan Angka pertama & Kedua", Toast.LENGTH_LONG).show();
                }
            }
        });

        bersihkan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                angka_pertama.setText("");
                angka_kedua.setText("");
                hasil.setText("0");
                angka_pertama.requestFocus();
            }
        });
    }
}