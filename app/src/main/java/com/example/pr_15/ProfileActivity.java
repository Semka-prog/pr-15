package com.example.pr_15;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ProfileActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        applyWindowInsets(R.id.rootLayout);

        // Back button
        TextView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Language toggle — restarts the app stack with new language
        Button btnChangeLang = findViewById(R.id.btnChangeLang);
        btnChangeLang.setOnClickListener(v -> {
            SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
            String current = prefs.getString("language", "en");
            String newLang = current.equals("en") ? "ru" : "en";
            prefs.edit().putString("language", newLang).apply();
            Toast.makeText(this, R.string.language_changed, Toast.LENGTH_SHORT).show();

            // Restart from HomeActivity with a fresh back stack
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
