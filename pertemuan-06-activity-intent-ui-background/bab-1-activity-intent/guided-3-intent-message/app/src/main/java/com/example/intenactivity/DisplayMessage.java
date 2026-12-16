package com.example.intenactivity;

import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Objects;

public class DisplayMessage extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Buat root layout (tengah, vertical)
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.parseColor("#F3E5F5")); // Soft purple background
        layout.setPadding(40, 40, 40, 40);

        Intent intent = getIntent();
        String message = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);

        // Emoji lucu
        TextView emojiView = new TextView(this);
        emojiView.setTextSize(64);
        emojiView.setGravity(Gravity.CENTER);

        // Teks warna
        TextView textView = new TextView(this);
        textView.setTextSize(24);
        textView.setGravity(Gravity.CENTER);
        textView.setText(String.format("Anda memilih warna %s", message));

        // Warna & Emoji
        if (Objects.equals(message, "Merah")) {
            emojiView.setText("❤️");
            textView.setTextColor(Color.parseColor("#7F1D1D"));
        } else if (Objects.equals(message, "Hijau")) {
            emojiView.setText("🍀");
            textView.setTextColor(Color.parseColor("#15803D"));
        } else if (Objects.equals(message, "Biru")) {
            emojiView.setText("💧");
            textView.setTextColor(Color.parseColor("#93C5FD"));
        }

        // Tombol kembali
        Button backButton = new Button(this);
        backButton.setText("Kembali");
        backButton.setBackgroundColor(Color.parseColor("#BA68C8")); // Soft purple
        backButton.setTextColor(Color.WHITE);
        backButton.setPadding(8, 8, 8, 8);
        backButton.setOnClickListener(v -> finish());


        // Animasi fade-in
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        layout.startAnimation(fadeIn);

        // Tambahkan ke layout
        layout.addView(emojiView);
        layout.addView(textView);
        layout.addView(backButton);

        setContentView(layout);
    }
}
