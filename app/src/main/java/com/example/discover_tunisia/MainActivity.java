package com.example.discover_tunisia;

import android.os.Bundle;
import android.view.Menu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bnv = findViewById(R.id.bnv);
        Menu menu = bnv.getMenu();

        int searchTabId = menu.getItem(1).getItemId();

        bnv.setOnItemSelectedListener(item -> {
            if (item.getItemId() == searchTabId) {
                showFragment(new SiteListFragment()); // Membre 2
                return true;
            }
            // TODO: les autres tabs (Home: Aram, Favorite/Map: Membre 4, Itinerary: Membre 3)
            return false;
        });

        bnv.setSelectedItemId(searchTabId);
    }

    private void showFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frame_layout, fragment)
                .commit();
    }
}