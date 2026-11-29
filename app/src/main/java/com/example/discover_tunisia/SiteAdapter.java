package com.example.discover_tunisia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SiteAdapter extends RecyclerView.Adapter<SiteAdapter.SiteViewHolder> {

    public interface OnSiteClickListener {
        void onSiteClick(Site site);
    }

    private List<Site> sites = new ArrayList<>();
    private final OnSiteClickListener listener;

    public SiteAdapter(OnSiteClickListener listener) {
        this.listener = listener;
    }

    public void setSites(List<Site> newSites) {
        this.sites = newSites;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SiteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_site, parent, false);
        return new SiteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SiteViewHolder holder, int position) {
        Site site = sites.get(position);
        String cat = site.getCategorie();

        holder.textNom.setText(site.getNom());
        holder.textGouvernorat.setText(site.getGouvernorat());

        holder.textIcon.setText(CategorieStyle.emoji(cat));
        holder.textIcon.getBackground().mutate().setTint(CategorieStyle.color(cat));

        holder.textCategorie.setText(
                CategorieStyle.emoji(cat) + " " + CategorieStyle.majuscule(cat));
        holder.textCategorie.setTextColor(CategorieStyle.colorTexte(cat));
        holder.textCategorie.getBackground().mutate().setTint(CategorieStyle.colorClaire(cat));

        holder.itemView.setOnClickListener(v -> listener.onSiteClick(site));
    }

    @Override
    public int getItemCount() {
        return sites.size();
    }

    static class SiteViewHolder extends RecyclerView.ViewHolder {
        final TextView textIcon;
        final TextView textNom;
        final TextView textGouvernorat;
        final TextView textCategorie;

        SiteViewHolder(@NonNull View itemView) {
            super(itemView);
            textIcon = itemView.findViewById(R.id.textIcon);
            textNom = itemView.findViewById(R.id.textNom);
            textGouvernorat = itemView.findViewById(R.id.textGouvernorat);
            textCategorie = itemView.findViewById(R.id.textCategorie);
        }
    }
}