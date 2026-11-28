package com.example.discover_tunisia;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
public class SiteFilter {

    public static final String TOUS = "Tous";


    public static List<Site> filter(List<Site> all, String query,
                                    String gouvernorat, String categorie) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<Site> result = new ArrayList<>();
        for (Site s : all) {
            boolean okNom = s.getNom().toLowerCase(Locale.ROOT).contains(q);
            boolean okGouv = gouvernorat == null || TOUS.equals(gouvernorat)
                    || s.getGouvernorat().equals(gouvernorat);
            boolean okCat = categorie == null || TOUS.equals(categorie)
                    || s.getCategorie().equals(categorie);
            if (okNom && okGouv && okCat) {
                result.add(s);
            }
        }
        return result;
    }
}