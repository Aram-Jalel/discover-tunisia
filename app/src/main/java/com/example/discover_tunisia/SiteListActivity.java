package com.example.discover_tunisia;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SiteListActivity extends AppCompatActivity {

    private final List<Site> allSites = new ArrayList<>();
    private SiteAdapter adapter;
    private TextView textEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_list);

        loadDemoSites();

        textEmpty = findViewById(R.id.textEmpty);
        EditText editSearch = findViewById(R.id.editSearch);
        RecyclerView recycler = findViewById(R.id.recyclerSites);

        adapter = new SiteAdapter(site ->
                // TODO: hna nftahou el fiche detaillee (etape jeya)
                Toast.makeText(this, site.getNom(), Toast.LENGTH_SHORT).show());
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        editSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                applySearch(s.toString());
            }
            @Override public void afterTextChanged(Editable s) { }
        });

        applySearch("");
    }

    // Recherche par nom (ma yfar9ch bin kbir w sghir)
    private void applySearch(String query) {
        String q = query.trim().toLowerCase(Locale.ROOT);
        List<Site> result = new ArrayList<>();
        for (Site s : allSites) {
            if (s.getNom().toLowerCase(Locale.ROOT).contains(q)) {
                result.add(s);
            }
        }
        adapter.setSites(result);
        // Liste vide => "Aucun résultat"
        textEmpty.setVisibility(result.isEmpty() ? View.VISIBLE : View.GONE);
    }

    // Catalogue de démo TEMPORAIRE (ghadi yet3awdh bel catalogue mte3 el Team Leader)
    private void loadDemoSites() {
        allSites.add(new Site("Amphithéâtre d'El Jem",
                "Un des plus grands amphithéâtres romains conservés.",
                "Mahdia", "patrimoine", 35.2964, 10.7068));
        allSites.add(new Site("Médina de Tunis",
                "Vieille ville classée à l'UNESCO.",
                "Tunis", "culture", 36.7986, 10.1706));
        allSites.add(new Site("Plage de Hammamet",
                "Plage de sable fin sur le golfe de Hammamet.",
                "Nabeul", "plage", 36.4000, 10.6167));
        allSites.add(new Site("Parc national de l'Ichkeul",
                "Lac et zone humide classés.",
                "Bizerte", "nature", 37.1500, 9.6700));
        allSites.add(new Site("Site de Carthage",
                "Vestiges de la cité antique de Carthage.",
                "Tunis", "patrimoine", 36.8528, 10.3233));
    }
}