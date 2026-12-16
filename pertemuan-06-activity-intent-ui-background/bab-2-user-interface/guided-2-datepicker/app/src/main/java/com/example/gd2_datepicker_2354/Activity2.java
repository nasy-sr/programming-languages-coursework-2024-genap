package com.example.gd2_datepicker_2354;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Activity2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        Bundle extras = getIntent().getExtras();
        TextView show = findViewById(R.id.hasil);
        if (extras != null) {
            String date = extras.getString("date");
            show.setText(getString(R.string.birth_date_text, date));
        }
    }
}
