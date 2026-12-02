package com.example.discover_tunisia;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ItineraireFragment extends Fragment {

    private final List<String> noms = new ArrayList<>();
    private EtapeAdapter adapter;
    private Spinner spinnerItineraire;
    private TextView textInfo;
    private TextView textVide;
    private TextView btnNouveau;
    private TextView btnSupprimer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_itineraire, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        spinnerItineraire = view.findViewById(R.id.spinnerItineraire);
        textInfo = view.findViewById(R.id.textInfoItineraire);
        textVide = view.findViewById(R.id.textVideItineraire);
        btnNouveau = view.findViewById(R.id.btnNouveau);
        btnSupprimer = view.findViewById(R.id.btnSupprimer);
        RecyclerView recycler = view.findViewById(R.id.recyclerEtapes);

        adapter = new EtapeAdapter(new EtapeAdapter.Listener() {
            @Override
            public void onMonter(int position) {
                deplacer(position, -1);
            }

            @Override
            public void onDescendre(int position) {
                deplacer(position, 1);
            }

            @Override
            public void onRetirer(int position) {
                retirer(position);
            }
        });
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(adapter);

        float d = getResources().getDisplayMetrics().density;
        GradientDrawable fondBouton = new GradientDrawable();
        fondBouton.setCornerRadius(22 * d);
        fondBouton.setColor(Color.parseColor("#1E40AF"));
        btnNouveau.setBackground(fondBouton);
        btnNouveau.setTextColor(Color.WHITE);

        spinnerItineraire.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int position, long id) {
                if (position < noms.size()) {
                    ItineraireStore.setActif(noms.get(position));
                    afficherEtapes();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        btnNouveau.setOnClickListener(v -> dialogNouveau(requireContext(), this::rafraichir));
        btnSupprimer.setOnClickListener(v -> confirmerSuppression());
    }

    @Override
    public void onResume() {
        super.onResume();
        rafraichir();
    }

    private void rafraichir() {
        noms.clear();
        noms.addAll(ItineraireStore.noms(requireContext()));
        boolean aucun = noms.isEmpty();

        spinnerItineraire.setVisibility(aucun ? View.GONE : View.VISIBLE);
        btnSupprimer.setVisibility(aucun ? View.GONE : View.VISIBLE);

        if (!aucun) {
            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                    requireContext(), R.layout.spinner_item, noms);
            spinnerAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
            spinnerItineraire.setAdapter(spinnerAdapter);
            int index = noms.indexOf(ItineraireStore.getActif());
            spinnerItineraire.setSelection(Math.max(index, 0));
        }
        afficherEtapes();
    }

    private String nomActif() {
        if (noms.isEmpty()) {
            return null;
        }
        String actif = ItineraireStore.getActif();
        if (actif == null || !noms.contains(actif)) {
            actif = noms.get(0);
            ItineraireStore.setActif(actif);
        }
        return actif;
    }

    private void afficherEtapes() {
        String nom = nomActif();
        if (nom == null) {
            adapter.setEtapes(new ArrayList<>());
            textInfo.setVisibility(View.GONE);
            textVide.setText("Aucun itinéraire.\nAppuyez sur « + Nouveau » pour créer le premier.");
            textVide.setVisibility(View.VISIBLE);
            return;
        }
        List<Site> etapes = ItineraireStore.sites(requireContext(), nom);
        adapter.setEtapes(etapes);

        int n = etapes.size();
        textInfo.setVisibility(View.VISIBLE);
        textInfo.setText(n + (n > 1 ? " étapes" : " étape") + " · ✓ Sauvegardé");
        textVide.setText("Cet itinéraire est vide.\nOuvrez un site et appuyez sur « Add to itinerary ».");
        textVide.setVisibility(n == 0 ? View.VISIBLE : View.GONE);
    }

    private void deplacer(int position, int delta) {
        ItineraireStore.deplacer(requireContext(), nomActif(), position, delta);
        afficherEtapes();
    }

    private void retirer(int position) {
        ItineraireStore.retirer(requireContext(), nomActif(), position);
        afficherEtapes();
        Toast.makeText(requireContext(), "Étape retirée", Toast.LENGTH_SHORT).show();
    }

    private void confirmerSuppression() {
        String nom = nomActif();
        if (nom == null) {
            return;
        }
        new AlertDialog.Builder(requireContext())
                .setTitle("Supprimer l'itinéraire")
                .setMessage("Supprimer « " + nom + " » ?")
                .setNegativeButton("Annuler", null)
                .setPositiveButton("Supprimer", (dialog, which) -> {
                    ItineraireStore.supprimer(requireContext(), nom);
                    rafraichir();
                })
                .show();
    }

    public static void dialogNouveau(Context context, Runnable apres) {
        EditText champ = new EditText(context);
        champ.setHint("Nom de l'itinéraire");
        champ.setSingleLine(true);
        champ.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);

        int marge = (int) (24 * context.getResources().getDisplayMetrics().density);
        FrameLayout conteneur = new FrameLayout(context);
        conteneur.setPadding(marge, marge / 2, marge, 0);
        conteneur.addView(champ, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));

        AlertDialog dialog = new AlertDialog.Builder(context)
                .setTitle("Nouvel itinéraire")
                .setView(conteneur)
                .setNegativeButton("Annuler", null)
                .setPositiveButton("Créer", null)
                .create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String erreur = ItineraireStore.creer(context, champ.getText().toString());
            if (erreur != null) {
                champ.setError(erreur);
                return;
            }
            dialog.dismiss();
            if (apres != null) {
                apres.run();
            }
        });
    }

    public static void dialogAjouter(Context context, Site site) {
        List<String> noms = ItineraireStore.noms(context);

        if (noms.isEmpty()) {
            ItineraireStore.creer(context, "Mon itinéraire");
            ajouter(context, "Mon itinéraire", site);
            return;
        }

        if (noms.size() == 1) {
            ajouter(context, noms.get(0), site);
            return;
        }

        String[] choix = new String[noms.size() + 1];
        for (int i = 0; i < noms.size(); i++) {
            choix[i] = noms.get(i);
        }
        choix[noms.size()] = "+ Nouvel itinéraire";

        new AlertDialog.Builder(context)
                .setTitle("Ajouter à l'itinéraire")
                .setItems(choix, (dialog, which) -> {
                    if (which == noms.size()) {
                        dialogNouveau(context,
                                () -> ajouter(context, ItineraireStore.getActif(), site));
                    } else {
                        ajouter(context, noms.get(which), site);
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private static void ajouter(Context context, String nom, Site site) {
        String erreur = ItineraireStore.ajouter(context, nom, site);
        Toast.makeText(context,
                erreur != null ? erreur : "Ajouté à « " + nom + " »",
                Toast.LENGTH_SHORT).show();
    }
}