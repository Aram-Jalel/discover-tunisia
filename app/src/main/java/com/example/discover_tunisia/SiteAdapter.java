package com.example.discover_tunisia;

import android.graphics.Color;
import android.graphics.Typeface;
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
import java.util.Set;

public class SiteAdapter extends RecyclerView.Adapter<SiteAdapter.SiteViewHolder> {

    public interface OnSiteClickListener {
        void onSiteClick(Site site);
    }
    public interface OnFavoriChangeListener {
        void onFavoriChanged();
    }

    private OnFavoriChangeListener favoriChangeListener;

    public void setOnFavoriChangeListener(OnFavoriChangeListener listener) {
        this.favoriChangeListener = listener;
    }

    private final List<Site> sites = new ArrayList<>();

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
        Typeface mediumFont = Typeface.create("sans-serif-medium", Typeface.NORMAL);

        holder.textNom.setText(site.getNom());
        holder.textNom.setTypeface(mediumFont, Typeface.BOLD);

        holder.textGouvernorat.setText(site.getGouvernorat());
        holder.textGouvernorat.setTypeface(mediumFont);

        holder.textCategorie.setText(CategorieStyle.majuscule(site.getCategorie()));
        holder.textCategorie.setTypeface(mediumFont, Typeface.BOLD);

        GradientDrawable tagBg = new GradientDrawable();
        tagBg.setCornerRadius(24f);
        tagBg.setColor(Color.parseColor(CategorieStyle.bgHex(site.getCategorie())));
        holder.textCategorie.setBackground(tagBg);
        holder.textCategorie.setTextColor(Color.parseColor(CategorieStyle.textHex(site.getCategorie())));

        int imgResId = SiteImages.drawableId(holder.textIcon.getContext(), site);
        if (imgResId != 0) {
            holder.textIcon.setText("");
            holder.textIcon.setBackgroundResource(imgResId);
        } else {
            holder.textIcon.setText(CategorieStyle.emoji(site.getCategorie()));
            GradientDrawable iconBg = new GradientDrawable();
            iconBg.setShape(GradientDrawable.OVAL);
            iconBg.setColor(Color.parseColor(CategorieStyle.bgHex(site.getCategorie())));
            holder.textIcon.setBackground(iconBg);
        }

        boolean isFav = FavorisStore.isFavori(holder.itemView.getContext(), site);
        holder.textFavori.setText(isFav ? "\u2665" : "\u2661");
        holder.textFavori.setTextColor(holder.itemView.getContext().getColor(isFav ? R.color.fav_red : R.color.text_muted));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSiteClick(site);
            }
        });
        holder.textGouvernorat.setOnClickListener(v ->
                MapHelper.openSiteInMaps(v.getContext(), site));

        holder.textFavori.setOnClickListener(v -> {
            boolean nouveauEtat = FavorisStore.toggle(v.getContext(), site);
            holder.textFavori.setText(nouveauEtat ? "\u2665" : "\u2661");
            holder.textFavori.setTextColor(holder.itemView.getContext().getColor(nouveauEtat ? R.color.fav_red : R.color.text_muted));
            Toast.makeText(v.getContext(),
                    nouveauEtat ? "Ajouté aux favoris" : "Retiré des favoris",
                    Toast.LENGTH_SHORT).show();
            if (favoriChangeListener != null) {
                favoriChangeListener.onFavoriChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return sites.size();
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