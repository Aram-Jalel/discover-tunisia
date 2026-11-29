package com.example.discover_tunisia;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ItineraireStore {

    private static final String PREFS_NAME = "discover_tunisia_itineraires";
    private static final String KEY_DATA = "itineraires";
    private static final int NOM_MAX = 40;

    private static LinkedHashMap<String, List<Site>> data;
    private static String actif;

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    private static void charger(Context context) {
        if (data != null) {
            return;
        }
        data = new LinkedHashMap<>();
        String json = prefs(context).getString(KEY_DATA, null);
        if (json == null) {
            return;
        }
        try {
            JSONArray tableau = new JSONArray(json);
            for (int i = 0; i < tableau.length(); i++) {
                JSONObject obj = tableau.getJSONObject(i);
                List<Site> sites = new ArrayList<>();
                JSONArray liste = obj.getJSONArray("sites");
                for (int j = 0; j < liste.length(); j++) {
                    JSONObject s = liste.getJSONObject(j);
                    sites.add(new Site(
                            s.getString("nom"),
                            s.optString("description"),
                            s.optString("gouvernorat"),
                            s.optString("categorie"),
                            s.optDouble("latitude"),
                            s.optDouble("longitude"),
                            s.optString("imageName")));
                }
                data.put(obj.getString("nom"), sites);
            }
        } catch (JSONException e) {
            data = new LinkedHashMap<>();
        }
    }

    private static void sauver(Context context) {
        try {
            JSONArray tableau = new JSONArray();
            for (Map.Entry<String, List<Site>> entree : data.entrySet()) {
                JSONObject obj = new JSONObject();
                obj.put("nom", entree.getKey());
                JSONArray liste = new JSONArray();
                for (Site site : entree.getValue()) {
                    JSONObject s = new JSONObject();
                    s.put("nom", site.getNom());
                    s.put("description", site.getDescription());
                    s.put("gouvernorat", site.getGouvernorat());
                    s.put("categorie", site.getCategorie());
                    s.put("latitude", site.getLatitude());
                    s.put("longitude", site.getLongitude());
                    s.put("imageName", site.getImageName());
                    liste.put(s);
                }
                obj.put("sites", liste);
                tableau.put(obj);
            }
            prefs(context).edit().putString(KEY_DATA, tableau.toString()).apply();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static List<String> noms(Context context) {
        charger(context);
        return new ArrayList<>(data.keySet());
    }

    public static List<Site> sites(Context context, String nom) {
        charger(context);
        List<Site> liste = data.get(nom);
        return liste == null ? new ArrayList<>() : new ArrayList<>(liste);
    }

    public static String getActif() {
        return actif;
    }

    public static void setActif(String nom) {
        actif = nom;
    }

    public static String creer(Context context, String brut) {
        charger(context);
        String nom = brut == null ? "" : brut.trim();
        if (nom.isEmpty()) {
            return "Le nom est obligatoire";
        }
        if (nom.length() > NOM_MAX) {
            return "40 caractères maximum";
        }
        for (String existant : data.keySet()) {
            if (existant.equalsIgnoreCase(nom)) {
                return "Un itinéraire porte déjà ce nom";
            }
        }
        data.put(nom, new ArrayList<>());
        actif = nom;
        sauver(context);
        return null;
    }

    public static void supprimer(Context context, String nom) {
        charger(context);
        data.remove(nom);
        if (nom != null && nom.equals(actif)) {
            actif = null;
        }
        sauver(context);
    }

    public static String ajouter(Context context, String nom, Site site) {
        charger(context);
        List<Site> liste = data.get(nom);
        if (liste == null) {
            return "Itinéraire introuvable";
        }
        for (Site s : liste) {
            if (s.getNom().equals(site.getNom())) {
                return "Ce site est déjà dans l'itinéraire";
            }
        }
        liste.add(site);
        actif = nom;
        sauver(context);
        return null;
    }

    public static void retirer(Context context, String nom, int position) {
        charger(context);
        List<Site> liste = data.get(nom);
        if (liste == null || position < 0 || position >= liste.size()) {
            return;
        }
        liste.remove(position);
        sauver(context);
    }

    public static void deplacer(Context context, String nom, int position, int delta) {
        charger(context);
        List<Site> liste = data.get(nom);
        int cible = position + delta;
        if (liste == null || position < 0 || cible < 0
                || position >= liste.size() || cible >= liste.size()) {
            return;
        }
        Collections.swap(liste, position, cible);
        sauver(context);
    }
}