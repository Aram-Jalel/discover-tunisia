package com.example.discover_tunisia;

import java.io.Serializable;

// TEMPORAIRE: ki Aram y7ot el catalogue/Site rasmi, nwafqouhom (nafs champs).
public class Site implements Serializable {
    private final String nom;
    private final String description;
    private final String gouvernorat;
    private final String categorie; // culture, nature, plage, patrimoine
    private final double latitude;
    private final double longitude;

    public Site(String nom, String description, String gouvernorat,
                String categorie, double latitude, double longitude) {
        this.nom = nom;
        this.description = description;
        this.gouvernorat = gouvernorat;
        this.categorie = categorie;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public String getGouvernorat() { return gouvernorat; }
    public String getCategorie() { return categorie; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
}