package com.example.discover_tunisia;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SiteFilter {

    public static final String TOUS = "Tous";

    public static List<Site> filter(List<Site> sites, String query,
                                    String gouvernorat, String categorie) {
        List<Site> filtered = new ArrayList<>();
        if (sites == null) {
            return filtered;
        }

        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        String gouv = gouvernorat == null ? "" : gouvernorat.trim();
        String cat = categorie == null ? "" : categorie.trim().toLowerCase(Locale.ROOT);

        for (Site site : sites) {
            if (site == null) continue;

            boolean matchNom = q.isEmpty()
                    || (site.getNom() != null && site.getNom().toLowerCase(Locale.ROOT).contains(q));

            boolean matchGouv = gouv.isEmpty()
                    || gouv.equalsIgnoreCase(TOUS)
                    || (site.getGouvernorat() != null && site.getGouvernorat().equalsIgnoreCase(gouv));

            boolean matchCat = cat.isEmpty()
                    || cat.equalsIgnoreCase(TOUS)
                    || (site.getCategorie() != null && site.getCategorie().toLowerCase(Locale.ROOT).equals(cat));

            if (matchNom && matchGouv && matchCat) {
                filtered.add(site);
            }
        }

        return filtered;
    }
}