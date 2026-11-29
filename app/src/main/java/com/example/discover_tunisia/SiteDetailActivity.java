package com.example.discover_tunisia;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SiteDetailActivity extends AppCompatActivity {

    public static final String EXTRA_SITE = "extra_site";
    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_detail);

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

        Site site = (Site) getIntent().getSerializableExtra(EXTRA_SITE);
        if (site == null) {
            site = new Site("Amphitheatre d'El Jem",
                    "Un des plus grands amphitheatres romains conserves.",
                    "Mahdia", "patrimoine", 35.2964, 10.7068, "el_jem");
        }

        final Site currentSite = site;

        int imgResId = SiteImages.drawableId(this, currentSite);
        if (imgResId != 0) {
            ivDetailImage.setImageResource(imgResId);
        } else {
            ivDetailImage.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        tvDetailCategory.setText(CategorieStyle.majuscule(currentSite.getCategorie()));
        GradientDrawable catBg = new GradientDrawable();
        catBg.setCornerRadius(28f);
        catBg.setColor(Color.parseColor(CategorieStyle.bgHex(currentSite.getCategorie())));
        tvDetailCategory.setBackground(catBg);
        tvDetailCategory.setTextColor(Color.parseColor(CategorieStyle.textHex(currentSite.getCategorie())));

        tvDetailName.setText(currentSite.getNom());
        tvDetailGovernorate.setText(currentSite.getGouvernorat());
        tvDetailCoords.setText(currentSite.getLatitude() + ", " + currentSite.getLongitude());
        tvDetailDescription.setText(currentSite.getDescription());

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

        btnAddItinerary.setOnClickListener(v ->
                Toast.makeText(this,
                        "Ajouté à l'itinéraire : " + currentSite.getNom(),
                        Toast.LENGTH_SHORT).show());

        btnShowMap.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:" + currentSite.getLatitude() + "," + currentSite.getLongitude()
                    + "?q=" + Uri.encode(currentSite.getNom()));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(Intent.createChooser(mapIntent, "Ouvrir avec"));
        });
    }
}