package com.example.discover_tunisia;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import java.util.Locale;

public final class MapHelper {

    private MapHelper() {
    }

    public static void openSiteInMaps(Context context, Site site) {
        if (context == null || site == null) {
            return;
        }
        String coords = String.format(Locale.US, "%.6f,%.6f",
                site.getLatitude(), site.getLongitude());
        Uri mapsUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + coords);

        Intent intent = new Intent(Intent.ACTION_VIEW, mapsUri);
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(context, "Impossible d'ouvrir Google Maps", Toast.LENGTH_SHORT).show();
        }
    }
}