package com.example.discover_tunisia;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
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
            chip.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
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
        float d = getResources().getDisplayMetrics().density;
        for (TextView chip : chips) {
            boolean isSelected = chip.getTag().equals(selectedCategorie);
            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(22 * d);

            if (isSelected) {
                bg.setColor(requireContext().getColor(R.color.primary));
                chip.setBackground(bg);
                chip.setTextColor(Color.WHITE);
            } else {
                bg.setColor(requireContext().getColor(R.color.card));
                bg.setStroke((int) (1.5f * d), requireContext().getColor(R.color.border));
                chip.setBackground(bg);
                chip.setTextColor(requireContext().getColor(R.color.text_primary));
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
        allSites.clear();
        allSites.add(new Site("Amphitheatre d'El Jem",
                "Un des plus grands amphitheatres romains conserves.",
                "Mahdia", "patrimoine", 35.2964, 10.7068, "el_jem"));
        allSites.add(new Site("Medina de Tunis",
                "Vieille ville classee a l'UNESCO.",
                "Tunis", "culture", 36.7986, 10.1706, "medina_tunis"));
        allSites.add(new Site("Plage de Hammamet",
                "Plage de sable fin sur le golfe de Hammamet.",
                "Nabeul", "plage", 36.4000, 10.6167, "hammamet"));
        allSites.add(new Site("Parc national de l'Ichkeul",
                "Lac et zone humide classes.",
                "Bizerte", "nature", 37.1500, 9.6700, "ichkeul"));
        allSites.add(new Site("Site de Carthage",
                "Vestiges de la cite antique de Carthage.",
                "Tunis", "patrimoine", 36.8528, 10.3233, "carthage"));
        allSites.add(new Site("Sidi Bou Said",
                "Village blanc et bleu face a la mer.",
                "Tunis", "culture", 36.8700, 10.3414, "sidi_bou_said"));
        allSites.add(new Site("Dougga",
                "Ville romaine anciennement Thugga, classee UNESCO.",
                "Beja", "patrimoine", 36.4233, 9.2203, "dougga"));
        allSites.add(new Site("Grande Mosquee de Kairouan",
                "Un des plus anciens lieux de culte musulman du Maghreb.",
                "Kairouan", "culture", 35.6821, 10.0998, "kairouan"));
        allSites.add(new Site("Medina de Sousse",
                "Medina fortifiee au bord de la mer.",
                "Sousse", "patrimoine", 35.8256, 10.6369, "sousse"));
        allSites.add(new Site("Oasis de Chebika",
                "Oasis de montagne avec cascades pres de Tozeur.",
                "Tozeur", "nature", 34.3167, 7.9500, "chebika"));
        allSites.add(new Site("Plage de Sidi Mahrez",
                "Longue plage de sable de l'ile de Djerba.",
                "Medenine", "plage", 33.8089, 11.0036, "sidi_mahrez"));
        allSites.add(new Site("Tabarka",
                "Station balneaire et site de plongee.",
                "Jendouba", "plage", 36.9544, 8.7580, "tabarka"));
        allSites.add(new Site("Matmata",
                "Villages troglodytes berberes.",
                "Gabes", "culture", 33.5447, 9.9675, "matmata"));
        allSites.add(new Site("Bulla Regia",
                "Site romain connu pour ses maisons souterraines.",
                "Jendouba", "patrimoine", 36.5578, 8.7550, "bulla_regia"));

    }
    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}