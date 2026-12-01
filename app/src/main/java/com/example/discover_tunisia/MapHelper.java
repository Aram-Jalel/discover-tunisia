package com.example.discover_tunisia;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import java.util.Locale;

public final class MapHelper {
    private MapHelper() {
    }

    public static boolean areCoordinatesValid(Site site) {
        if (site == null) {
            return false;
        }
        double lat = site.getLatitude();
        double lng = site.getLongitude();
        if (Double.isNaN(lat) || Double.isNaN(lng)
                || Double.isInfinite(lat) || Double.isInfinite(lng)) {
            return false;
        }
        if (lat < -90.0 || lat > 90.0 || lng < -180.0 || lng > 180.0) {
            return false;
        }
        return !(lat == 0.0 && lng == 0.0);
    }

    public static String formatCoordinates(Site site) {
        if (!areCoordinatesValid(site)) {
            return "Coordonnées indisponibles";
        }
        double lat = site.getLatitude();
        double lng = site.getLongitude();
        String latDir = lat >= 0 ? "N" : "S";
        String lngDir = lng >= 0 ? "E" : "O";
        return String.format(Locale.US, "%.4f° %s, %.4f° %s",
                Math.abs(lat), latDir, Math.abs(lng), lngDir);
    }

    public static void openSiteInMaps(Context context, Site site) {
        if (context == null || !areCoordinatesValid(site)) {
            if (context != null) {
                Toast.makeText(context, "Coordonnées GPS invalides", Toast.LENGTH_SHORT).show();
            }
            return;
        }

        String coords = String.format(Locale.US, "%.6f,%.6f",
                site.getLatitude(), site.getLongitude());
        String label = site.getNom() == null ? "" : Uri.encode(site.getNom());
        Uri geoUri = Uri.parse("geo:" + coords + "?q=" + coords + "(" + label + ")");

        try {
            context.startActivity(new Intent(Intent.ACTION_VIEW, geoUri));
        } catch (ActivityNotFoundException e) {
            Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + coords);
            try {
                context.startActivity(new Intent(Intent.ACTION_VIEW, webUri));
            } catch (Exception ex) {
                Toast.makeText(context,
                        "Aucune application cartographique disponible",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}