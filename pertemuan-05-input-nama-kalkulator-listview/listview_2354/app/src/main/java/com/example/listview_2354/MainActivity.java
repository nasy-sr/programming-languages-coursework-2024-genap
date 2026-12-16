package com.example.listview_2354;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lvItem;
    private final String[] namanegara = new String[]{
            "Indonesia", "Malaysia", "Singapore",
            "Italia", "Inggris", "Belanda",
            "Argentina", "Chile", "Mesir", "Uganda",
            "Jepang", "Korea Selatan", "Thailand", "Vietnam", "Filipina",
            "Kanada", "Meksiko", "Australia", "Selandia Baru",
            "Jerman", "Prancis", "Spanyol", "Rusia",
            "Afrika Selatan", "Nigeria", "Brasil", "Peru",
            "Pakistan", "India", "Tiongkok"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvItem = findViewById(R.id.list_view);
        EditText searchBar = findViewById(R.id.search_bar);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.custom_list_item,
                R.id.custom_text,
                namanegara
        );

        lvItem.setAdapter(adapter);

        lvItem.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(
                    MainActivity.this,
                    "Memilih: " + parent.getItemAtPosition(position),
                    Toast.LENGTH_SHORT
            ).show();
        });

        searchBar.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)) {

                String query = v.getText().toString().trim();
                Toast.makeText(MainActivity.this, "Mencari: " + query, Toast.LENGTH_SHORT).show();

                ArrayAdapter<String> filteredAdapter = new ArrayAdapter<>(
                        MainActivity.this,
                        R.layout.custom_list_item,
                        R.id.custom_text,
                        filterData(query)
                );
                lvItem.setAdapter(filteredAdapter);

                return true;
            }
            return false;
        });
    }

    private String[] filterData(String query) {
        List<String> result = new ArrayList<>();
        for (String negara : namanegara) {
            if (negara.toLowerCase().contains(query.toLowerCase())) {
                result.add(negara);
            }
        }
        return result.toArray(new String[0]);
    }
}