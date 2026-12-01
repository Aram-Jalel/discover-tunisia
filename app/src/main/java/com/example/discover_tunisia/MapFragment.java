package com.example.discover_tunisia;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MapFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_map, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recycler = view.findViewById(R.id.recyclerMapSites);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(new MapSiteAdapter(SiteCatalog.getAll()));
    }

    private static class MapSiteAdapter extends RecyclerView.Adapter<MapSiteAdapter.VH> {
        private final List<Site> sites;

        MapSiteAdapter(List<Site> sites) {
            this.sites = sites;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_map_site, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Site site = sites.get(position);
            holder.textNom.setText(site.getNom());
            holder.textGouv.setText(site.getGouvernorat());
            holder.textCoords.setText(MapHelper.formatCoordinates(site));

            holder.btnLocaliser.setOnClickListener(v ->
                    MapHelper.openSiteInMaps(v.getContext(), site));

            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(v.getContext(), SiteDetailActivity.class);
                intent.putExtra(SiteDetailActivity.EXTRA_SITE, site);
                v.getContext().startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return sites.size();
        }

        static class VH extends RecyclerView.ViewHolder {
            TextView textNom;
            TextView textGouv;
            TextView textCoords;
            Button btnLocaliser;

            VH(@NonNull View itemView) {
                super(itemView);
                textNom = itemView.findViewById(R.id.textMapNom);
                textGouv = itemView.findViewById(R.id.textMapGouv);
                textCoords = itemView.findViewById(R.id.textMapCoords);
                btnLocaliser = itemView.findViewById(R.id.btnLocaliser);
            }
        }
    }
}