package com.example.discover_tunisia;

import android.graphics.Color;

public class CategorieStyle {

    public static String emoji(String categorie) {
        switch (categorie) {
            case "patrimoine": return "\uD83C\uDFFA";
            case "culture":    return "\uD83C\uDFAD";
            case "plage":      return "\uD83C\uDFD6";
            case "nature":     return "\uD83C\uDF3F";
            default:           return "\uD83D\uDCCD"; }
    }

    public static int color(String categorie) {
        switch (categorie) {
            case "patrimoine": return Color.parseColor("#D9622B");
            case "culture":    return Color.parseColor("#1E6FE8");
            case "plage":      return Color.parseColor("#2AA6A6");
            case "nature":     return Color.parseColor("#43A047");
            default:           return Color.parseColor("#7A8194");
        }
    }

    public static int colorClaire(String categorie) {
        switch (categorie) {
            case "patrimoine": return Color.parseColor("#F8E1D8");
            case "culture":    return Color.parseColor("#DCE9FB");
            case "plage":      return Color.parseColor("#D6EEEE");
            case "nature":     return Color.parseColor("#DDF0DD");
            default:           return Color.parseColor("#E8EAF0");
        }
    }

    public static int colorTexte(String categorie) {
        switch (categorie) {
            case "patrimoine": return Color.parseColor("#B4491F");
            case "culture":    return Color.parseColor("#1E5FC4");
            case "plage":      return Color.parseColor("#1F7F7F");
            case "nature":     return Color.parseColor("#2E7D32");
            default:           return Color.parseColor("#4A5063");
        }
    }

    public static String majuscule(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}