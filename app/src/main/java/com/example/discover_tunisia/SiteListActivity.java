package com.example.discover_tunisia;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class SiteListActivity extends AppCompatActivity {

    private final List<Site> allSites = new ArrayList<>();
    private SiteAdapter adapter;
    private TextView textEmpty;
    private EditText editSearch;
    private Spinner spinnerGouvernorat;
    private Spinner spinnerCategorie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_list);

        loadDemoSites();

        textEmpty = findViewById(R.id.textEmpty);
        editSearch = findViewById(R.id.editSearch);
        spinnerGouvernorat = findViewById(R.id.spinnerGouvernorat);
        spinnerCategorie = findViewById(R.id.spinnerCategorie);
        RecyclerView recycler = findViewById(R.id.recyclerSites);

        adapter = new SiteAdapter(site -> {
            Intent intent = new Intent(this, SiteDetailActivity.class);
            intent.putExtra(SiteDetailActivity.EXTRA_SITE, site);
            startActivity(intent);
        });
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        setupSpinner(spinnerGouvernorat, true);
        setupSpinner(spinnerCategorie, false);

        editSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                applyFilters();
            }
            @Override public void afterTextChanged(Editable s) { }
        });

        applyFilters();
    }

    // Spinner: "Tous" + valeurs distinctes du catalogue
    private void setupSpinner(Spinner spinner, boolean gouvernorat) {
        TreeSet<String> values = new TreeSet<>();
        for (Site s : allSites) {
            values.add(gouvernorat ? s.getGouvernorat() : s.getCategorie());
        }
        List<String> options = new ArrayList<>();
        options.add(SiteFilter.TOUS);
        options.addAll(values);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, options);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyFilters();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    // Recherche par nom + filtre gouvernorat + filtre categorie (combines)
    private void applyFilters() {
        String gouv = (String) spinnerGouvernorat.getSelectedItem();
        String cat = (String) spinnerCategorie.getSelectedItem();
        List<Site> result = SiteFilter.filter(
                allSites, editSearch.getText().toString(), gouv, cat);
        adapter.setSites(result);
        textEmpty.setVisibility(result.isEmpty() ? View.VISIBLE : View.GONE);
    }

    // Catalogue de demo TEMPORAIRE. A verifier: coordonnees + citer les sources
    // (textes/images) fil README avant la remise.
    private void loadDemoSites() {
        allSites.add(new Site("Amphitheatre d'El Jem",
                "Un des plus grands amphitheatres romains conserves.",
                "Mahdia", "patrimoine", 35.2964, 10.7068));
        allSites.add(new Site("Medina de Tunis",
                "Vieille ville classee a l'UNESCO.",
                "Tunis", "culture", 36.7986, 10.1706));
        allSites.add(new Site("Plage de Hammamet",
                "Plage de sable fin sur le golfe de Hammamet.",
                "Nabeul", "plage", 36.4000, 10.6167));
        allSites.add(new Site("Parc national de l'Ichkeul",
                "Lac et zone humide classes.",
                "Bizerte", "nature", 37.1500, 9.6700));
        allSites.add(new Site("Site de Carthage",
                "Vestiges de la cite antique de Carthage.",
                "Tunis", "patrimoine", 36.8528, 10.3233));
        allSites.add(new Site("Sidi Bou Said",
                "Village blanc et bleu face a la mer.",
                "Tunis", "culture", 36.8700, 10.3414));
        allSites.add(new Site("Dougga",
                "Ville romaine anciennement Thugga, classee UNESCO.",
                "Beja", "patrimoine", 36.4233, 9.2203));
        allSites.add(new Site("Grande Mosquee de Kairouan",
                "Un des plus anciens lieux de culte musulman du Maghreb.",
                "Kairouan", "culture", 35.6821, 10.0998));
        allSites.add(new Site("Medina de Sousse",
                "Medina fortifiee au bord de la mer.",
                "Sousse", "patrimoine", 35.8256, 10.6369));
        allSites.add(new Site("Oasis de Chebika",
                "Oasis de montagne avec cascades pres de Tozeur.",
                "Tozeur", "nature", 34.3167, 7.9500));
        allSites.add(new Site("Plage de Sidi Mahrez",
                "Longue plage de sable de l'ile de Djerba.",
                "Medenine", "plage", 33.8089, 11.0036));
        allSites.add(new Site("Tabarka",
                "Station balneaire et site de plongee.",
                "Jendouba", "plage", 36.9544, 8.7580));
        allSites.add(new Site("Matmata",
                "Villages troglodytes berberes.",
                "Gabes", "culture", 33.5447, 9.9675));
        allSites.add(new Site("Bulla Regia",
                "Site romain connu pour ses maisons souterraines.",
                "Jendouba", "patrimoine", 36.5578, 8.7550));
    }
}