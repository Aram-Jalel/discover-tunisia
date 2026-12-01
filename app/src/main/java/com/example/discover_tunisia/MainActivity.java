package com.example.discover_tunisia;

import android.os.Bundle;
import android.view.Menu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.appliquer(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        BottomNavigationView bnv = findViewById(R.id.bnv);
        Menu menu = bnv.getMenu();
        int homePageId=menu.getItem(0).getItemId();
        int searchTabId = menu.getItem(1).getItemId();
        int favoriteTabId = menu.getItem(2).getItemId();
        int itineraryTabId = menu.getItem(3).getItemId();
        int mapTabId = menu.getItem(4).getItemId();


        bnv.setOnItemSelectedListener(item -> {
            if (item.getItemId() == homePageId) {
                showFragment(new HomePageFragment());
                return true;
            }

            if (item.getItemId() == searchTabId) {
                showFragment(new SiteListFragment());
                return true;
            }
            if (item.getItemId() == favoriteTabId) {
                showFragment(new FavorisFragment());
                return true;
            }
            if (item.getItemId() == itineraryTabId) {
                showFragment(new ItineraireFragment());
                return true;
            }
            if (item.getItemId() == mapTabId) {
                showFragment(new MapFragment());
                return true;
            }
            return false;
        });
        bnv.setSelectedItemId(homePageId);
    }

    private void showFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frame_layout, fragment)
                .commit();
    }
}