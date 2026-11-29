package com.example.discover_tunisia;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class SiteDetailActivity extends AppCompatActivity {

    public static final String EXTRA_SITE = "extra_site";

    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_detail);

        Site site = (Site) getIntent().getSerializableExtra(EXTRA_SITE);
        if (site == null) {
            Toast.makeText(this, "Site introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        ImageView ivDetailImage = findViewById(R.id.ivDetailImage);
        ImageView ivFavoriteIcon = findViewById(R.id.ivFavoriteIcon);
        View btnBack = findViewById(R.id.btnBack);
        View btnFavorite = findViewById(R.id.btnFavorite);
        TextView tvDetailCategory = findViewById(R.id.tvDetailCategory);
        TextView tvDetailName = findViewById(R.id.tvDetailName);
        TextView tvDetailGovernorate = findViewById(R.id.tvDetailGovernorate);
        TextView tvDetailCoords = findViewById(R.id.tvDetailCoords);
        TextView tvDetailDescription = findViewById(R.id.tvDetailDescription);
        Button btnAddItinerary = findViewById(R.id.btnAddItinerary);
        Button btnShowMap = findViewById(R.id.btnShowMap);

        tvDetailName.setText(site.getNom());
        tvDetailGovernorate.setText(site.getGouvernorat());
        tvDetailCategory.setText(site.getCategorie());
        tvDetailDescription.setText(site.getDescription());
        tvDetailCoords.setText(String.format(Locale.US,
                "Localisation : %.4f, %.4f", site.getLatitude(), site.getLongitude()));

        applyCategoryBadgeStyle(tvDetailCategory, site.getCategorie());

        btnBack.setOnClickListener(v -> finish());

        btnFavorite.setOnClickListener(v -> {
            isFavorite = !isFavorite;
            ivFavoriteIcon.setImageResource(isFavorite
                    ? android.R.drawable.btn_star_big_on
                    : android.R.drawable.btn_star_big_off);
            Toast.makeText(this,
                    isFavorite ? "Ajouté aux favoris" : "Retiré des favoris",
                    Toast.LENGTH_SHORT).show();
        });

        btnAddItinerary.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Ajouté à l'itinéraire : " + site.getNom(),
                    Toast.LENGTH_SHORT).show();
        });

        btnShowMap.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Carte : " + site.getLatitude() + ", " + site.getLongitude(),
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void applyCategoryBadgeStyle(TextView badge, String categorie) {
        String cat = categorie == null ? "" : categorie.toLowerCase(Locale.ROOT);
        switch (cat) {
            case "culture":
                badge.setBackgroundColor(Color.parseColor("#DBEAFE"));
                badge.setTextColor(Color.parseColor("#1D4ED8"));
                break;
            case "nature":
                badge.setBackgroundColor(Color.parseColor("#DCFCE7"));
                badge.setTextColor(Color.parseColor("#15803D"));
                break;
            case "plage":
                badge.setBackgroundColor(Color.parseColor("#CFFAFE"));
                badge.setTextColor(Color.parseColor("#0E7490"));
                break;
            default:
                badge.setBackgroundColor(Color.parseColor("#FEF3C7"));
                badge.setTextColor(Color.parseColor("#B45309"));
                break;
        }
    }
}