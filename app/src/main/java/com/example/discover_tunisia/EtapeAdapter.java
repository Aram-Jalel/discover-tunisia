package com.example.discover_tunisia;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class EtapeAdapter extends RecyclerView.Adapter<EtapeAdapter.EtapeViewHolder> {

    public interface Listener {
        void onMonter(int position);

        void onDescendre(int position);

        void onRetirer(int position);
    }

    private final List<Site> etapes = new ArrayList<>();
    private final Listener listener;

    public EtapeAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setEtapes(List<Site> newEtapes) {
        etapes.clear();
        if (newEtapes != null) {
            etapes.addAll(newEtapes);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EtapeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_etape, parent, false);
        return new EtapeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EtapeViewHolder holder, int position) {
        Site site = etapes.get(position);
        Context context = holder.itemView.getContext();
        boolean premier = position == 0;
        boolean dernier = position == etapes.size() - 1;

        holder.textNumero.setText(String.valueOf(position + 1));
        holder.textNom.setText(site.getNom());
        holder.textGouvernorat.setText(site.getGouvernorat());

        GradientDrawable fond = new GradientDrawable();
        fond.setCornerRadius(12 * context.getResources().getDisplayMetrics().density);
        fond.setColor(Color.parseColor(CategorieStyle.bgHex(site.getCategorie())));
        holder.imageEtape.setBackground(fond);
        holder.imageEtape.setClipToOutline(true);

        int imgResId = SiteImages.drawableId(context, site);
        if (imgResId != 0) {
            holder.imageEtape.setImageResource(imgResId);
        } else {
            holder.imageEtape.setImageDrawable(null);
        }

        holder.textMonter.setEnabled(!premier);
        holder.textMonter.setAlpha(premier ? 0.3f : 1f);
        holder.textDescendre.setEnabled(!dernier);
        holder.textDescendre.setAlpha(dernier ? 0.3f : 1f);

        holder.textMonter.setOnClickListener(v ->
                listener.onMonter(holder.getAdapterPosition()));
        holder.textDescendre.setOnClickListener(v ->
                listener.onDescendre(holder.getAdapterPosition()));
        holder.textRetirer.setOnClickListener(v ->
                listener.onRetirer(holder.getAdapterPosition()));
    }

    @Override
    public int getItemCount() {
        return etapes.size();
    }

    static class EtapeViewHolder extends RecyclerView.ViewHolder {
        TextView textNumero;
        ImageView imageEtape;
        TextView textNom;
        TextView textGouvernorat;
        TextView textMonter;
        TextView textDescendre;
        TextView textRetirer;

        EtapeViewHolder(@NonNull View itemView) {
            super(itemView);
            textNumero = itemView.findViewById(R.id.textNumero);
            imageEtape = itemView.findViewById(R.id.imageEtape);
            textNom = itemView.findViewById(R.id.textNomEtape);
            textGouvernorat = itemView.findViewById(R.id.textGouvernoratEtape);
            textMonter = itemView.findViewById(R.id.textMonter);
            textDescendre = itemView.findViewById(R.id.textDescendre);
            textRetirer = itemView.findViewById(R.id.textRetirer);
        }
    }
}