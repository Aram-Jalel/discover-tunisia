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

// Ecran "Explore": liste des sites + recherche + filtres.
// C'est un Fragment, bech yetfta7 fil west el bottom bar mte3 MainActivity.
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
        // On reutilise le layout activity_site_list.xml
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

    // Chips de categorie: "Tous" + categories distinctes du catalogue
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

    // Chip selectionne = bleu + texte blanc, les autres = gris clair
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

    // Spinner gouvernorat: "Tous" + gouvernorats distincts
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

    // Recherche par nom + categorie (chips) + gouvernorat (spinner), combines
    private void applyFilters() {
        String gouv = (String) spinnerGouvernorat.getSelectedItem();
        List<Site> result = SiteFilter.filter(
                allSites, editSearch.getText().toString(), gouv, selectedCategorie);
        adapter.setSites(result);
        textCount.setText(result.size() + " sites");
        textEmpty.setVisibility(result.isEmpty() ? View.VISIBLE : View.GONE);
    }

    // Catalogue de demo TEMPORAIRE (descriptions rédigées pour le projet).
    // IMPORTANT: verifier les faits avec les sources (UNESCO, Wikipedia) et les citer fil README.
    private void loadDemoSites() {
        allSites.add(new Site("Amphitheatre d'El Jem",
                "Surnommé le Colisée de la Tunisie, l'amphithéâtre d'El Jem est l'un des plus grands et des mieux conservés du monde romain. "
                        + "Construit au IIIe siècle dans l'ancienne Thysdrus, il accueillait des dizaines de milliers de spectateurs pour les combats de gladiateurs. "
                        + "Classé au patrimoine mondial de l'UNESCO depuis 1979, il reçoit aussi un festival de musique symphonique en été.",
                "Mahdia", "patrimoine", 35.2964, 10.7068, "el_jem"));
        allSites.add(new Site("Medina de Tunis",
                "Cœur historique de la capitale, la médina de Tunis est un labyrinthe de ruelles, de souks et de monuments hérités du Moyen Âge. "
                        + "On y trouve la mosquée Zitouna, des palais, des medersas et des souks spécialisés dans les parfums, les tissus ou le cuivre. "
                        + "Elle est inscrite au patrimoine mondial de l'UNESCO depuis 1979.",
                "Tunis", "culture", 36.7986, 10.1706, "medina_tunis"));
        allSites.add(new Site("Plage de Hammamet",
                "Station balnéaire emblématique du cap Bon, Hammamet s'étire le long d'un golfe aux eaux calmes et aux longues plages de sable fin. "
                        + "Sa médina fortifiée et sa kasbah dominent la mer, et la ville est réputée pour ses jasmins. "
                        + "C'est une destination idéale pour la baignade, les sports nautiques et les balades au coucher du soleil.",
                "Nabeul", "plage", 36.4000, 10.6167, "hammamet"));
        allSites.add(new Site("Parc national de l'Ichkeul",
                "Le parc national de l'Ichkeul s'organise autour d'un lac peu profond et de marais, au pied du djebel Ichkeul. "
                        + "Chaque hiver, de nombreux oiseaux migrateurs, dont des canards et des oies, viennent s'y reposer. "
                        + "Le site est classé au patrimoine mondial de l'UNESCO et reconnu comme zone humide d'importance internationale.",
                "Bizerte", "nature", 37.1500, 9.6700, "ichkeul"));
        allSites.add(new Site("Site de Carthage",
                "Fondée selon la tradition par les Phéniciens, Carthage fut la grande rivale de Rome avant d'être détruite puis reconstruite par les Romains. "
                        + "Le site regroupe notamment les thermes d'Antonin, les ports puniques et le tophet, avec une belle vue sur le golfe de Tunis. "
                        + "Il est inscrit au patrimoine mondial de l'UNESCO depuis 1979.",
                "Tunis", "patrimoine", 36.8528, 10.3233, "carthage"));
        allSites.add(new Site("Sidi Bou Said",
                "Perché sur une falaise au-dessus du golfe de Tunis, ce village est célèbre pour ses maisons blanches aux portes et aux fenêtres bleues. "
                        + "Ses ruelles pavées, ses jardins fleuris et ses cafés, comme le Café des Nattes, en font une balade très appréciée. "
                        + "Le village doit son nom à un saint soufi, Abou Saïd al-Béji.",
                "Tunis", "culture", 36.8700, 10.3414, "sidi_bou_said"));
        allSites.add(new Site("Dougga",
                "Dougga, l'antique Thugga, est l'un des sites romains les mieux préservés d'Afrique du Nord, dans un paysage de collines et d'oliveraies. "
                        + "On y découvre un grand théâtre, le temple du Capitole, des mausolées et de nombreuses maisons romaines. "
                        + "Le site est inscrit au patrimoine mondial de l'UNESCO depuis 1997.",
                "Beja", "patrimoine", 36.4233, 9.2203, "dougga"));
        allSites.add(new Site("Grande Mosquee de Kairouan",
                "Considérée comme l'une des villes saintes de l'islam, Kairouan abrite la Grande Mosquée, fondée au VIIe siècle. "
                        + "Elle est célèbre pour sa vaste cour, sa salle de prière à colonnes et son minaret massif. "
                        + "La médina de Kairouan est classée au patrimoine mondial de l'UNESCO depuis 1988.",
                "Kairouan", "culture", 35.6821, 10.0998, "kairouan"));
        allSites.add(new Site("Medina de Sousse",
                "Ancienne Hadrumète, Sousse possède une médina fortifiée qui domine le port, avec son ribat et sa grande mosquée. "
                        + "Ses ruelles abritent des souks, des maisons traditionnelles et un musée archéologique réputé pour ses mosaïques romaines. "
                        + "La médina est classée au patrimoine mondial de l'UNESCO depuis 1988.",
                "Sousse", "patrimoine", 35.8256, 10.6369, "sousse"));
        allSites.add(new Site("Oasis de Chebika",
                "Au pied du djebel el-Negueb, près de la frontière algérienne, Chebika est une oasis de montagne nichée dans un canyon de roche. "
                        + "Une petite source alimente des palmiers et une cascade, au milieu d'un paysage désertique spectaculaire. "
                        + "C'est une étape appréciée des circuits du sud-ouest, avec Tamerza et Mides.",
                "Tozeur", "nature", 34.3167, 7.9500, "chebika"));
        allSites.add(new Site("Plage de Sidi Mahrez",
                "Sur la côte nord-est de l'île de Djerba, la plage de Sidi Mahrez s'étire en une longue bande de sable clair bordée d'eaux turquoise peu profondes. "
                        + "Elle est idéale pour la baignade, le farniente et les activités nautiques, avec de nombreux hôtels à proximité. "
                        + "Houmt Souk, le chef-lieu de l'île, se trouve à quelques kilomètres.",
                "Medenine", "plage", 33.8089, 11.0036, "sidi_mahrez"));
        allSites.add(new Site("Tabarka",
                "Station balnéaire du nord-ouest, Tabarka est connue pour ses côtes rocheuses, ses fonds marins riches en corail et son fort génois bâti sur un îlot relié à la ville. "
                        + "La plongée, la pêche et les forêts de chênes-lièges des environs en font une destination variée. "
                        + "La ville accueille aussi un festival de jazz en été.",
                "Jendouba", "plage", 36.9544, 8.7580, "tabarka"));
        allSites.add(new Site("Matmata",
                "Village berbère du sud tunisien, Matmata est connu pour ses habitations troglodytes creusées autour d'une cour centrale, qui protègent de la chaleur du désert. "
                        + "Plusieurs maisons se visitent encore. "
                        + "Son paysage lunaire a servi de décor à des films, dont la saga Star Wars.",
                "Gabes", "culture", 33.5447, 9.9675, "matmata"));
        allSites.add(new Site("Bulla Regia",
                "Cité romaine du nord-ouest de la Tunisie, Bulla Regia est célèbre pour ses maisons construites en partie sous terre afin d'échapper à la chaleur de l'été. "
                        + "On y visite des salles voûtées, de belles mosaïques, des thermes et un théâtre. "
                        + "C'est l'un des sites archéologiques les plus originaux du pays.",
                "Jendouba", "patrimoine", 36.5578, 8.7550, "bulla_regia"));
    }
}