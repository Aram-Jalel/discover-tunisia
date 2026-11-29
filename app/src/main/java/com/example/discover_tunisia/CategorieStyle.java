package com.example.discover_tunisia;

import java.util.Locale;

public class CategorieStyle {

    public static String majuscule(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }
        return value.substring(0, 1).toUpperCase(Locale.ROOT) + value.substring(1);
    }

    public static String emoji(String categorie) {
        String cat = categorie == null ? "" : categorie.toLowerCase(Locale.ROOT);
        switch (cat) {
            case "culture":
                return "🏛️";
            case "nature":
                return "🌿";
            case "plage":
                return "🏖️";
            default:
                return "🏺";
        }
    }

    public static String bgHex(String categorie) {
        String cat = categorie == null ? "" : categorie.toLowerCase(Locale.ROOT);
        switch (cat) {
            case "culture":
                return "#DBEAFE";
            case "nature":
                return "#DCFCE7";
            case "plage":
                return "#CFFAFE";
            default:
                return "#FEF3C7";
        }
    }

    public static String textHex(String categorie) {
        String cat = categorie == null ? "" : categorie.toLowerCase(Locale.ROOT);
        switch (cat) {
            case "culture":
                return "#1D4ED8";
            case "nature":
                return "#15803D";
            case "plage":
                return "#0E7490";
            default:
                return "#B45309";
        }
    }
}