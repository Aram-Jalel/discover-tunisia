package com.example.discover_tunisia;

import java.util.ArrayList;
import java.util.List;

public final class SiteCatalog {
    private SiteCatalog() {
    }

    public static List<Site> getAll() {
        List<Site> sites = new ArrayList<>();
        sites.add(new Site("Amphitheatre d'El Jem",
                "Un des plus grands amphitheatres romains conserves.",
                "Mahdia", "patrimoine", 35.2964, 10.7068, "el_jem"));
        sites.add(new Site("Medina de Tunis",
                "Vieille ville classee a l'UNESCO.",
                "Tunis", "culture", 36.7986, 10.1706, "medina_tunis"));
        sites.add(new Site("Plage de Hammamet",
                "Plage de sable fin sur le golfe de Hammamet.",
                "Nabeul", "plage", 36.4000, 10.6167, "hammamet"));
        sites.add(new Site("Parc national de l'Ichkeul",
                "Lac et zone humide classes.",
                "Bizerte", "nature", 37.1500, 9.6700, "ichkeul"));
        sites.add(new Site("Site de Carthage",
                "Vestiges de la cite antique de Carthage.",
                "Tunis", "patrimoine", 36.8528, 10.3233, "carthage"));
        sites.add(new Site("Sidi Bou Said",
                "Village blanc et bleu face a la mer.",
                "Tunis", "culture", 36.8700, 10.3414, "sidi_bou_said"));
        sites.add(new Site("Dougga",
                "Ville romaine anciennement Thugga, classee UNESCO.",
                "Beja", "patrimoine", 36.4233, 9.2203, "dougga"));
        sites.add(new Site("Grande Mosquee de Kairouan",
                "Un des plus anciens lieux de culte musulman du Maghreb.",
                "Kairouan", "culture", 35.6821, 10.0998, "kairouan"));
        sites.add(new Site("Medina de Sousse",
                "Medina fortifiee au bord de la mer.",
                "Sousse", "patrimoine", 35.8256, 10.6369, "sousse"));
        sites.add(new Site("Oasis de Chebika",
                "Oasis de montagne avec cascades pres de Tozeur.",
                "Tozeur", "nature", 34.3167, 7.9500, "chebika"));
        sites.add(new Site("Plage de Sidi Mahrez",
                "Longue plage de sable de l'ile de Djerba.",
                "Medenine", "plage", 33.8089, 11.0036, "sidi_mahrez"));
        sites.add(new Site("Tabarka",
                "Station balneaire et site de plongee.",
                "Jendouba", "plage", 36.9544, 8.7580, "tabarka"));
        sites.add(new Site("Matmata",
                "Villages troglodytes berberes.",
                "Gabes", "culture", 33.5447, 9.9675, "matmata"));
        sites.add(new Site("Bulla Regia",
                "Site romain connu pour ses maisons souterraines.",
                "Jendouba", "patrimoine", 36.5578, 8.7550, "bulla_regia"));
        return sites;
    }
}