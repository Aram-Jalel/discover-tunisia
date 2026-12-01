package com.example.discover_tunisia;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;

import androidx.appcompat.app.AppCompatDelegate;

public final class ThemeHelper {

    private static final String PREFS_NAME = "discover_tunisia_theme";
    private static final String KEY_SOMBRE = "sombre";

    private ThemeHelper() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static void appliquer(Context context) {
        SharedPreferences prefs = prefs(context);
        if (prefs.contains(KEY_SOMBRE)) {
            AppCompatDelegate.setDefaultNightMode(prefs.getBoolean(KEY_SOMBRE, false)
                    ? AppCompatDelegate.MODE_NIGHT_YES
                    : AppCompatDelegate.MODE_NIGHT_NO);
        }
    }

    public static boolean estSombre(Context context) {
        int mode = context.getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;
        return mode == Configuration.UI_MODE_NIGHT_YES;
    }

    public static void basculer(Context context) {
        boolean sombre = !estSombre(context);
        prefs(context).edit().putBoolean(KEY_SOMBRE, sombre).apply();
        AppCompatDelegate.setDefaultNightMode(sombre
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO);
    }
}