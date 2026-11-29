package com.example.discover_tunisia;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class SiteAdapter extends RecyclerView.Adapter<SiteAdapter.SiteViewHolder> {

    public interface OnSiteClickListener {
        void onSiteClick(Site site);
    }

    private final List<Site> sites = new ArrayList<>();
    private final Set<String> favoriteNames = new HashSet<>();
    private final OnSiteClickListener listener;

    public SiteAdapter(OnSiteClickListener listener) {
        this.listener = listener;
    }

    public void setSites(List<Site> newSites) {
        sites.clear();
        if (newSites != null) {
            sites.addAll(newSites);
        }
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
        holder.textNom.setText(site.getNom());
        holder.textGouvernorat.setText(site.getGouvernorat());
        holder.textCategorie.setText(site.getCategorie());

        applyCategoryStyle(holder.textIcon, holder.textCategorie, site.getCategorie());

        boolean isFav = favoriteNames.contains(site.getNom());
        holder.textFavori.setText(isFav ? "\u2665" : "\u2661");
        holder.textFavori.setTextColor(Color.parseColor(isFav ? "#EF4444" : "#6B7280"));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSiteClick(site);
            }
        });

        holder.textFavori.setOnClickListener(v -> {
            if (favoriteNames.contains(site.getNom())) {
                favoriteNames.remove(site.getNom());
                holder.textFavori.setText("\u2661");
                holder.textFavori.setTextColor(Color.parseColor("#6B7280"));
                Toast.makeText(v.getContext(), "Retiré des favoris", Toast.LENGTH_SHORT).show();
            } else {
                favoriteNames.add(site.getNom());
                holder.textFavori.setText("\u2665");
                holder.textFavori.setTextColor(Color.parseColor("#EF4444"));
                Toast.makeText(v.getContext(), "Ajouté aux favoris", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return sites.size();
    }

    private void applyCategoryStyle(TextView iconView, TextView badgeView, String categorie) {
        String cat = categorie == null ? "" : categorie.toLowerCase(Locale.ROOT);
        String emoji;
        String bgHex;
        String textHex;

        switch (cat) {
            case "culture":
                emoji = "🏛️";
                bgHex = "#DBEAFE";
                textHex = "#1D4ED8";
                break;
            case "nature":
                emoji = "🌿";
                bgHex = "#DCFCE7";
                textHex = "#15803D";
                break;
            case "plage":
                emoji = "🏖️";
                bgHex = "#CFFAFE";
                textHex = "#0E7490";
                break;
            default:
                emoji = "🏺";
                bgHex = "#FEF3C7";
                textHex = "#B45309";
                break;
        }

        iconView.setText(emoji);

        GradientDrawable iconBg = new GradientDrawable();
        iconBg.setShape(GradientDrawable.OVAL);
        iconBg.setColor(Color.parseColor(bgHex));
        iconView.setBackground(iconBg);

        GradientDrawable tagBg = new GradientDrawable();
        tagBg.setCornerRadius(24f);
        tagBg.setColor(Color.parseColor(bgHex));
        badgeView.setBackground(tagBg);
        badgeView.setTextColor(Color.parseColor(textHex));
    }

    static class SiteViewHolder extends RecyclerView.ViewHolder {
        TextView textIcon;
        TextView textNom;
        TextView textGouvernorat;
        TextView textCategorie;
        TextView textFavori;

        SiteViewHolder(@NonNull View itemView) {
            super(itemView);
            textIcon = itemView.findViewById(R.id.textIcon);
            textNom = itemView.findViewById(R.id.textNom);
            textGouvernorat = itemView.findViewById(R.id.textGouvernorat);
            textCategorie = itemView.findViewById(R.id.textCategorie);
            textFavori = itemView.findViewById(R.id.textFavori);
        }
    }
}