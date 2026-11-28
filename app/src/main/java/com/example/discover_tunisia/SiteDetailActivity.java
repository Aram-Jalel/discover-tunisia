package com.example.discover_tunisia;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SiteDetailActivity extends AppCompatActivity {

    public static final String EXTRA_SITE = "site";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_detail);

        Site site = (Site) getIntent().getSerializableExtra(EXTRA_SITE);
        if (site == null) {
            // Gestion d'erreur: pas de site recu
            Toast.makeText(this, "Site introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        ((TextView) findViewById(R.id.detailNom)).setText(site.getNom());
        ((TextView) findViewById(R.id.detailGouvernorat)).setText(
                site.getGouvernorat() + " - " + site.getCategorie());
        ((TextView) findViewById(R.id.detailDescription)).setText(site.getDescription());
        ((TextView) findViewById(R.id.detailLocalisation)).setText(
                "Localisation: " + site.getLatitude() + ", " + site.getLongitude());

        Button retour = findViewById(R.id.buttonRetour);
        retour.setOnClickListener(v -> finish());

        // PLACEHOLDERS: ykamlouhom Membre 3 (itineraire) w Membre 4 (favori, carte)
        findViewById(R.id.buttonFavori).setOnClickListener(v ->
                Toast.makeText(this, "Favori: bientot", Toast.LENGTH_SHORT).show());
        findViewById(R.id.buttonItineraire).setOnClickListener(v ->
                Toast.makeText(this, "Itineraire: bientot", Toast.LENGTH_SHORT).show());
        findViewById(R.id.buttonCarte).setOnClickListener(v ->
                Toast.makeText(this, "Carte: bientot", Toast.LENGTH_SHORT).show());
    }
}