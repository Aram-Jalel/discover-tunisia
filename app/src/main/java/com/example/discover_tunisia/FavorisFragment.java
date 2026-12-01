package com.example.discover_tunisia;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FavorisFragment extends Fragment {
    private SiteAdapter adapter;
    private TextView textCount;
    private TextView textVide;
    private RecyclerView recycler;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favoris, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        textCount = view.findViewById(R.id.textCountFavoris);
        textVide = view.findViewById(R.id.textVideFavoris);
        recycler = view.findViewById(R.id.recyclerFavoris);

        adapter = new SiteAdapter(site -> {
            Intent intent = new Intent(requireContext(), SiteDetailActivity.class);
            intent.putExtra(SiteDetailActivity.EXTRA_SITE, site);
            startActivity(intent);
        });
        adapter.setOnFavoriChangeListener(this::chargerFavoris);

        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(adapter);
        chargerFavoris();
    }

    @Override
    public void onResume() {
        super.onResume();
        chargerFavoris();
    }

    private void chargerFavoris() {
        if (getContext() == null) {
            return;
        }
        List<Site> favoris = FavorisStore.getAll(requireContext());
        adapter.setSites(favoris);
        int nb = favoris.size();
        textCount.setText(nb + (nb <= 1 ? " favori" : " favoris"));
        boolean vide = favoris.isEmpty();
        textVide.setVisibility(vide ? View.VISIBLE : View.GONE);
        recycler.setVisibility(vide ? View.GONE : View.VISIBLE);
    }
}