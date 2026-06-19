package com.example.pr_15;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class HomeActivity extends BaseActivity {

    private LinearLayout selectedFeeling = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        applyWindowInsets(R.id.rootLayout);

        // Language toggle button
        TextView btnLanguage = findViewById(R.id.btnLanguage);
        btnLanguage.setOnClickListener(v -> toggleLanguage());

        // Daily meditation card — navigate to MeditationActivity
        Button btnStartNow = findViewById(R.id.btnStartNow);
        btnStartNow.setOnClickListener(v ->
                startActivity(new Intent(this, MeditationActivity.class)));

        // Feeling cards
        setupFeelingCard(R.id.feelAnxious, R.string.anxious);
        setupFeelingCard(R.id.feelHappy, R.string.happy);
        setupFeelingCard(R.id.feelSad, R.string.sad);
        setupFeelingCard(R.id.feelAngry, R.string.angry);
        setupFeelingCard(R.id.feelWorried, R.string.worried);
        setupFeelingCard(R.id.feelCalm, R.string.calm);

        // Bottom navigation
        LinearLayout navHome = findViewById(R.id.navHome);
        LinearLayout navMeditate = findViewById(R.id.navMeditate);
        LinearLayout navProfile = findViewById(R.id.navProfile);

        navHome.setOnClickListener(v -> { /* already here */ });
        navMeditate.setOnClickListener(v ->
                startActivity(new Intent(this, MeditationActivity.class)));
        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void setupFeelingCard(int viewId, int stringId) {
        LinearLayout card = findViewById(viewId);
        card.setOnClickListener(v -> {
            // Reset previously selected card
            if (selectedFeeling != null) {
                selectedFeeling.setBackgroundResource(R.drawable.bg_feeling_card);
                setCardTextColor(selectedFeeling, getColor(R.color.colorTextSecondary));
            }
            // Highlight this card
            card.setBackgroundResource(R.drawable.bg_feeling_selected);
            setCardTextColor(card, getColor(R.color.colorText));
            selectedFeeling = card;

            // Show toast with selected feeling
            String feeling = getString(stringId);
            Toast.makeText(this, getString(R.string.you_feel) + feeling, Toast.LENGTH_SHORT).show();
        });
    }

    private void setCardTextColor(LinearLayout card, int color) {
        for (int i = 0; i < card.getChildCount(); i++) {
            View child = card.getChildAt(i);
            if (child instanceof TextView) {
                ((TextView) child).setTextColor(color);
            }
        }
    }

    private void toggleLanguage() {
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        String current = prefs.getString("language", "en");
        String newLang = current.equals("en") ? "ru" : "en";
        prefs.edit().putString("language", newLang).apply();
        recreate();
    }
}
