package com.example.discover_tunisia;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
        String cat = site.getCategorie();

        // Textes (titre fil police "serif" = style magazine)
        holder.textNom.setText(site.getNom());
        holder.textNom.setTypeface(Typeface.create("serif", Typeface.BOLD));
        holder.textGouvernorat.setText("\uD83D\uDCCD " + site.getGouvernorat());
        holder.textDescription.setText(site.getDescription());

        // Tag categorie (emoji + nom) b couleurs mte3 el categorie
        holder.textCategorie.setText(CategorieStyle.emoji(cat) + " " + CategorieStyle.majuscule(cat));
        holder.textCategorie.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
        GradientDrawable tagBg = new GradientDrawable();
        tagBg.setCornerRadius(40f);
        tagBg.setColor(Color.parseColor(CategorieStyle.bgHex(cat)));
        holder.textCategorie.setBackground(tagBg);
        holder.textCategorie.setTextColor(Color.parseColor(CategorieStyle.textHex(cat)));

        // Photo ken mawjouda, sinon fond colore + emoji
        int imgResId = SiteImages.drawableId(holder.imageSite.getContext(), site);
        if (imgResId != 0) {
            holder.imageSite.setImageResource(imgResId);
            holder.imageSite.setBackground(null);
            holder.textIcon.setVisibility(View.GONE);
        } else {
            holder.imageSite.setImageDrawable(null);
            holder.imageSite.setBackgroundColor(Color.parseColor(CategorieStyle.bgHex(cat)));
            holder.textIcon.setText(CategorieStyle.emoji(cat));
            holder.textIcon.setVisibility(View.VISIBLE);
        }

        // Coeur (favori)
        boolean isFav = favoriteNames.contains(site.getNom());
        holder.textFavori.setText(isFav ? "\u2665" : "\u2661");
        holder.textFavori.setTextColor(Color.parseColor(isFav ? "#DC2626" : "#78716C"));

        // Click sur la carte => ouvre la fiche detaillee
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSiteClick(site);
            }
        });

        // Click sur le coeur => favori
        holder.textFavori.setOnClickListener(v -> {
            if (favoriteNames.contains(site.getNom())) {
                favoriteNames.remove(site.getNom());
                holder.textFavori.setText("\u2661");
                holder.textFavori.setTextColor(Color.parseColor("#78716C"));
                Toast.makeText(v.getContext(), "Retiré des favoris", Toast.LENGTH_SHORT).show();
            } else {
                favoriteNames.add(site.getNom());
                holder.textFavori.setText("\u2665");
                holder.textFavori.setTextColor(Color.parseColor("#DC2626"));
                Toast.makeText(v.getContext(), "Ajouté aux favoris", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return sites.size();
    }

    static class SiteViewHolder extends RecyclerView.ViewHolder {
        ImageView imageSite;
        TextView textIcon;
        TextView textNom;
        TextView textGouvernorat;
        TextView textDescription;
        TextView textCategorie;
        TextView textFavori;

        SiteViewHolder(@NonNull View itemView) {
            super(itemView);
            imageSite = itemView.findViewById(R.id.imageSite);
            textIcon = itemView.findViewById(R.id.textIcon);
            textNom = itemView.findViewById(R.id.textNom);
            textGouvernorat = itemView.findViewById(R.id.textGouvernorat);
            textDescription = itemView.findViewById(R.id.textDescription);
            textCategorie = itemView.findViewById(R.id.textCategorie);
            textFavori = itemView.findViewById(R.id.textFavori);
        }
    }
}