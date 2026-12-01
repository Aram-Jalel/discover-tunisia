package com.example.discover_tunisia;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SiteDetailActivity extends AppCompatActivity {

    public static final String EXTRA_SITE = "extra_site";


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
        boolean initialFav = FavorisStore.isFavori(this, currentSite);
        ivFavoriteIcon.setImageResource(initialFav
                ? android.R.drawable.btn_star_big_on
                : android.R.drawable.btn_star_big_off);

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
            boolean nouveauEtat = FavorisStore.toggle(this, currentSite);
            ivFavoriteIcon.setImageResource(nouveauEtat
                    ? android.R.drawable.btn_star_big_on
                    : android.R.drawable.btn_star_big_off);
            Toast.makeText(this,
                    nouveauEtat ? "Ajouté aux favoris" : "Retiré des favoris",
                    Toast.LENGTH_SHORT).show();
        });
        btnAddItinerary.setOnClickListener(v ->
                ItineraireFragment.dialogAjouter(this, currentSite));

        tvDetailCoords.setOnClickListener(v ->
                MapHelper.openSiteInMaps(this, currentSite));

        btnShowMap.setOnClickListener(v ->
                MapHelper.openSiteInMaps(this, currentSite));
    }
}