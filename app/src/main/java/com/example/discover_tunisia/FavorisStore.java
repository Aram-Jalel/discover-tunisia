package com.example.discover_tunisia;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class FavorisStore {
    private static final String PREFS_NAME = "discover_tunisia_favoris";
    private static final String KEY_FAVORIS = "favoris";
    private static List<Site> cache;

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    private static void charger(Context context) {
        if (cache != null) {
            return;
        }
        cache = new ArrayList<>();
        String json = prefs(context).getString(KEY_FAVORIS, null);
        if (json == null) {
            return;
        }
        try {
            JSONArray tableau = new JSONArray(json);
            for (int i = 0; i < tableau.length(); i++) {
                JSONObject s = tableau.getJSONObject(i);
                cache.add(new Site(
                        s.getString("nom"),
                        s.optString("description"),
                        s.optString("gouvernorat"),
                        s.optString("categorie"),
                        s.optDouble("latitude"),
                        s.optDouble("longitude"),
                        s.optString("imageName")
                ));
            }
        } catch (JSONException e) {
            cache = new ArrayList<>();
        }
    }

    private static void sauver(Context context) {
        JSONArray tableau = new JSONArray();
        try {
            for (Site site : cache) {
                JSONObject s = new JSONObject();
                s.put("nom", site.getNom());
                s.put("description", site.getDescription());
                s.put("gouvernorat", site.getGouvernorat());
                s.put("categorie", site.getCategorie());
                s.put("latitude", site.getLatitude());
                s.put("longitude", site.getLongitude());
                s.put("imageName", site.getImageName());
                tableau.put(s);
            }
            prefs(context).edit().putString(KEY_FAVORIS, tableau.toString()).apply();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static List<Site> getAll(Context context) {
        charger(context);
        return new ArrayList<>(cache);
    }

    public static boolean isFavori(Context context, Site site) {
        if (context == null || site == null || site.getNom() == null) {
            return false;
        }
        charger(context);
        for (Site s : cache) {
            if (site.getNom().equals(s.getNom())) {
                return true;
            }
        }
        return false;
    }

    public static void ajouter(Context context, Site site) {
        if (context == null || site == null) {
            return;
        }
        charger(context);
        if (!isFavori(context, site)) {
            cache.add(site);
            sauver(context);
        }
    }

    public static void retirer(Context context, Site site) {
        if (context == null || site == null || site.getNom() == null) {
            return;
        }
        charger(context);
        for (int i = 0; i < cache.size(); i++) {
            if (site.getNom().equals(cache.get(i).getNom())) {
                cache.remove(i);
                sauver(context);
                break;
            }
        }
    }

    public static boolean toggle(Context context, Site site) {
        if (isFavori(context, site)) {
            retirer(context, site);
            return false;
        } else {
            ajouter(context, site);
            return true;
        }
    }

    public static void clear(Context context) {
        cache = new ArrayList<>();
        prefs(context).edit().remove(KEY_FAVORIS).apply();
    }
}