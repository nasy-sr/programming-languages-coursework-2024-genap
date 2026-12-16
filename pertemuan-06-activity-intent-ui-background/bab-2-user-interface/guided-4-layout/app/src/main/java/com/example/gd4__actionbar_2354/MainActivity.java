package com.example.gd4__actionbar_2354;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvHasil = findViewById(R.id.tvHasil);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.softdrink || id == R.id.coffee || id == R.id.milk ||
                id == R.id.tea || id == R.id.syrup || id == R.id.milkshake || id == R.id.fruity_juice) {
            tvHasil.setText(getString(R.string.you_chose, item.getTitle()));
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Menu Lainnya ditekan!", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }}
