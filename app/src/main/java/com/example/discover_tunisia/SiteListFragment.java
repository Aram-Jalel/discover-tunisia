package com.example.discover_tunisia;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
public class SiteListFragment extends Fragment {

    private final List<Site> allSites = new ArrayList<>();
    private final List<TextView> chips = new ArrayList<>();
    private SiteAdapter adapter;
    private TextView textEmpty;
    private TextView textCount;
    private EditText editSearch;
    private Spinner spinnerGouvernorat;
    private LinearLayout layoutChips;
    private String selectedCategorie = SiteFilter.TOUS;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_site_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        loadDemoSites();

        textEmpty = view.findViewById(R.id.textEmpty);
        textCount = view.findViewById(R.id.textCount);
        editSearch = view.findViewById(R.id.editSearch);
        spinnerGouvernorat = view.findViewById(R.id.spinnerGouvernorat);
        layoutChips = view.findViewById(R.id.layoutChips);
        RecyclerView recycler = view.findViewById(R.id.recyclerSites);

        adapter = new SiteAdapter(site -> {
            Intent intent = new Intent(requireContext(), SiteDetailActivity.class);
            intent.putExtra(SiteDetailActivity.EXTRA_SITE, site);
            startActivity(intent);
        });
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(adapter);

        setupChips();
        setupSpinnerGouvernorat();

        editSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                applyFilters();
            }
            @Override public void afterTextChanged(Editable s) { }
        });

        applyFilters();
    }
    private void setupChips() {
        TreeSet<String> categories = new TreeSet<>();
        for (Site s : allSites) {
            categories.add(s.getCategorie());
        }
        List<String> values = new ArrayList<>();
        values.add(SiteFilter.TOUS);
        values.addAll(categories);

        float d = getResources().getDisplayMetrics().density;
        for (String value : values) {
            TextView chip = new TextView(requireContext());
            if (value.equals(SiteFilter.TOUS)) {
                chip.setText(value);
            } else {
                chip.setText(CategorieStyle.emoji(value) + " "
                        + CategorieStyle.majuscule(value));
            }
            chip.setTag(value);
            chip.setTextSize(15);
            chip.setPadding((int) (16 * d), (int) (10 * d), (int) (16 * d), (int) (10 * d));

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.setMarginEnd((int) (8 * d));
            chip.setLayoutParams(lp);

            chip.setOnClickListener(v -> {
                selectedCategorie = (String) v.getTag();
                updateChipStyles();
                applyFilters();
            });

            layoutChips.addView(chip);
            chips.add(chip);
        }
        updateChipStyles();
    }

    private void updateChipStyles() {
        for (TextView chip : chips) {
            if (chip.getTag().equals(selectedCategorie)) {
                chip.setBackgroundResource(R.drawable.bg_chip_selected);
                chip.setTextColor(Color.WHITE);
            } else {
                chip.setBackgroundResource(R.drawable.bg_chip);
                chip.setTextColor(Color.parseColor("#1A2238"));
            }
        }
    }
    private void setupSpinnerGouvernorat() {
        TreeSet<String> values = new TreeSet<>();
        for (Site s : allSites) {
            values.add(s.getGouvernorat());
        }
        List<String> options = new ArrayList<>();
        options.add(SiteFilter.TOUS);
        options.addAll(values);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                requireContext(), R.layout.spinner_item, options);
        spinnerAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerGouvernorat.setAdapter(spinnerAdapter);
        spinnerGouvernorat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyFilters();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
    }
    private void applyFilters() {
        String gouv = (String) spinnerGouvernorat.getSelectedItem();
        List<Site> result = SiteFilter.filter(
                allSites, editSearch.getText().toString(), gouv, selectedCategorie);
        adapter.setSites(result);
        textCount.setText(result.size() + " sites");
        textEmpty.setVisibility(result.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void loadDemoSites() {
        allSites.add(new Site("Amphitheatre d'El Jem",
                "Surnommé le Colisée de la Tunisie, ce monument romain du IIIe siècle accueillait des combats de gladiateurs. "
                        + "Classé à l'UNESCO depuis 1979, il est l'un des amphithéâtres les mieux conservés au monde.",
                "Mahdia", "patrimoine", 35.2964, 10.7068, "el_jem"));
        allSites.add(new Site("Medina de Tunis",
                "Cœur historique de la capitale, elle forme un labyrinthe de ruelles, souks, palais et monuments autour de la mosquée Zitouna. "
                        + "Elle est inscrite au patrimoine mondial de l'UNESCO depuis 1979.",
                "Tunis", "culture", 36.7986, 10.1706, "medina_tunis"));
        allSites.add(new Site("Plage de Hammamet",
                "Station balnéaire emblématique du cap Bon réputée pour ses longues plages de sable fin et ses eaux calmes. "
                        + "Sa médina fortifiée et sa kasbah dominent directement la mer.",
                "Nabeul", "plage", 36.4000, 10.6167, "hammamet"));
        allSites.add(new Site("Parc national de l'Ichkeul",
                "Organisé autour d'un lac et de marais au pied du djebel Ichkeul, ce parc abrite des milliers d'oiseaux migrateurs chaque hiver. "
                        + "Le site est classé au patrimoine mondial de l'UNESCO.",
                "Bizerte", "nature", 37.1500, 9.6700, "ichkeul"));
        allSites.add(new Site("Site de Carthage",
                "Ancienne capitale punique puis grande cité romaine, elle offre une vue imprenable sur le golfe de Tunis. "
                        + "On y visite notamment les thermes d'Antonin et les ports puniques, classés à l'UNESCO.",
                "Tunis", "patrimoine", 36.8528, 10.3233, "carthage"));
        allSites.add(new Site("Sidi Bou Said",
                "Perché sur une falaise au-dessus de la mer, ce village est célèbre pour ses maisons blanches aux portes et volets bleus. "
                        + "Ses ruelles pavées et ses cafés traditionnels en font une balade incontournable.",
                "Tunis", "culture", 36.8700, 10.3414, "sidi_bou_said"));
        allSites.add(new Site("Dougga",
                "L'antique Thugga est l'un des sites romains les mieux préservés d'Afrique du Nord, entouré d'oliveraies. "
                        + "Classé à l'UNESCO, il dévoile un grand théâtre, le temple du Capitole et des mausolées.",
                "Beja", "patrimoine", 36.4233, 9.2203, "dougga"));
        allSites.add(new Site("Grande Mosquee de Kairouan",
                "Fondée au VIIe siècle, elle est l'un des plus anciens et prestigieux monuments de l'islam au Maghreb. "
                        + "Elle se distingue par sa vaste cour à arcades et son minaret massif.",
                "Kairouan", "culture", 35.6821, 10.0998, "kairouan"));
        allSites.add(new Site("Medina de Sousse",
                "Ancienne Hadrumète, Sousse possède une médina fortifiée dominant le port avec son ribat et sa grande mosquée. "
                        + "Elle est inscrite au patrimoine mondial de l'UNESCO depuis 1988.",
                "Sousse", "patrimoine", 35.8256, 10.6369, "sousse"));
        allSites.add(new Site("Oasis de Chebika",
                "Nichée dans un canyon rocheux au pied du djebel el-Negueb, cette oasis de montagne abrite une source et une cascade. "
                        + "C'est une étape incontournable des circuits désertiques du sud-ouest.",
                "Tozeur", "nature", 34.3167, 7.9500, "chebika"));
        allSites.add(new Site("Plage de Sidi Mahrez",
                "Sur la côte nord-est de Djerba, cette longue plage de sable clair est bordée d'eaux turquoise peu profondes. "
                        + "Elle est idéale pour la baignade et les activités nautiques à proximité de Houmt Souk.",
                "Medenine", "plage", 33.8089, 11.0036, "sidi_mahrez"));
        allSites.add(new Site("Tabarka",
                "Station balnéaire du nord-ouest connue pour ses côtes rocheuses, ses fonds marins riches en corail et son fort génois. "
                        + "Entourée de forêts de chênes-lièges, elle accueille aussi un célèbre festival de jazz.",
                "Jendouba", "plage", 36.9544, 8.7580, "tabarka"));
        allSites.add(new Site("Matmata",
                "Village berbère du sud célèbre pour ses habitations troglodytes creusées sous terre pour se protéger de la chaleur. "
                        + "Son paysage lunaire a notamment servi de décor à la saga Star Wars.",
                "Gabes", "culture", 33.5447, 9.9675, "matmata"));
        allSites.add(new Site("Bulla Regia",
                "Cité romaine originale célèbre pour ses villas construites en partie sous terre afin de garder la fraîcheur en été. "
                        + "On y admire de superbes mosaïques, des thermes et un théâtre.",
                "Jendouba", "patrimoine", 36.5578, 8.7550, "bulla_regia"));
    }

}