package com.example.discover_tunisia;

import android.content.Context;

public class SiteImages {

    public static int drawableId(Context context, Site site) {
        if (context == null || site == null) {
            return 0;
        }
        String name = site.getImageName();
        if (name == null || name.isEmpty()) {
            return 0;
        }
        return context.getResources().getIdentifier(
                name, "drawable", context.getPackageName());
    }
}