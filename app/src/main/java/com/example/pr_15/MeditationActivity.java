package com.example.pr_15;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MeditationActivity extends BaseActivity {

    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meditation);
        applyWindowInsets(R.id.rootLayout);

        // Back button
        TextView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Play button
        Button btnPlay = findViewById(R.id.btnPlay);
        btnPlay.setOnClickListener(v ->
                Toast.makeText(this, "▶  Playing...", Toast.LENGTH_SHORT).show());

        // Favorite toggle — custom action
        Button btnFavorite = findViewById(R.id.btnFavorite);
        btnFavorite.setOnClickListener(v -> {
            isFavorite = !isFavorite;
            if (isFavorite) {
                btnFavorite.setText(R.string.favorite_remove);
                btnFavorite.setBackgroundResource(R.drawable.bg_button_primary);
                btnFavorite.setTextColor(getColor(R.color.white));
                Toast.makeText(this, R.string.added_to_favorites, Toast.LENGTH_SHORT).show();
            } else {
                btnFavorite.setText(R.string.favorite_add);
                btnFavorite.setBackgroundResource(R.drawable.bg_feeling_card);
                btnFavorite.setTextColor(getColor(R.color.colorPrimary));
                Toast.makeText(this, R.string.removed_from_favorites, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
