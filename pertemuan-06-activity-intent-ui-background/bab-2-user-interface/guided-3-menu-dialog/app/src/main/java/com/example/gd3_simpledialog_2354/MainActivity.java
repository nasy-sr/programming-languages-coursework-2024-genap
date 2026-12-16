package com.example.gd3_simpledialog_2354;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.view.LayoutInflater;
import android.app.AlertDialog;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText txtQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtQuestion = findViewById(R.id.txtQuestion);
    }

    public void eventFood(View view) {
        int id = view.getId();
        if (id == R.id.btnFood2) {
            showCustomJanjiJiwaDialog();
        } else {
            String selectedFood = "";
            if (id == R.id.btnFood1) {
                selectedFood = getString(R.string.food1);
            } else if (id == R.id.btnFood3) {
                selectedFood = getString(R.string.food3);
            }
            showConfirmationDialog(selectedFood);
        }
    }

    private void showCustomJanjiJiwaDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        LayoutInflater inflater = getLayoutInflater();
        View customView = inflater.inflate(R.layout.janjijiwa, null);

        builder.setView(customView);
        builder.setTitle("Konfirmasi");

        builder.setPositiveButton("YES", (dialog, which) -> {
            showLoading(getString(R.string.food2));
        });

        builder.setNegativeButton("NO", (dialog, which) -> dialog.dismiss());

        builder.setNeutralButton("CANCEL", (dialog, which) -> {
            Toast.makeText(this, "Pemilihan dibatalkan", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        builder.show();
    }

    private void showConfirmationDialog(String food) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(getString(R.string.Question));
        builder.setMessage(getString(R.string.confirm_message, food));

        builder.setPositiveButton("YES", (dialog, which) -> showLoading(food));
        builder.setNegativeButton("NO", (dialog, which) -> dialog.dismiss());
        builder.setNeutralButton("CANCEL", (dialog, which) -> {
            Toast.makeText(this, "Pemilihan dibatalkan", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        builder.show();
    }

    private void showLoading(String foodChoice) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Loading...");
        builder.setMessage("Please wait");
        builder.setCancelable(false);
        AlertDialog dialog = builder.create();
        dialog.show();

        new Handler().postDelayed(() -> {
            dialog.dismiss();
            showSelectionResult(foodChoice);
        }, 2000);
    }

    private void showSelectionResult(String foodChoice) {
        txtQuestion.setText(foodChoice + " has been chosen!");

        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Selection Result");
        builder.setMessage(foodChoice + " has been chosen!");
        builder.setPositiveButton("OK", (dialogInterface, i) -> dialogInterface.dismiss());
        builder.show();
    }
}

