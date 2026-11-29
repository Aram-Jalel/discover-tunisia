package com.example.discover_tunisia;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SiteFilterTest {

    private List<Site> sites;

    @Before
    public void setUp() {
        sites = new ArrayList<>();
        sites.add(new Site("Amphitheatre d'El Jem",
                "Un des plus grands amphitheatres romains conserves.",
                "Mahdia", "patrimoine", 35.2964, 10.7068, "el_jem"));
        sites.add(new Site("Medina de Tunis",
                "Vieille ville classee a l'UNESCO.",
                "Tunis", "culture", 36.7986, 10.1706, "medina_tunis"));
        sites.add(new Site("Site de Carthage",
                "Vestiges de la cite antique de Carthage.",
                "Tunis", "patrimoine", 36.8528, 10.3233, "carthage"));
        sites.add(new Site("Plage de Hammamet",
                "Plage de sable fin sur le golfe de Hammamet.",
                "Nabeul", "plage", 36.4000, 10.6167, "hammamet"));
        sites.add(new Site("Parc national de l'Ichkeul",
                "Lac et zone humide classes.",
                "Bizerte", "nature", 37.1500, 9.6700, "ichkeul"));
    }

    @Test
    public void testSansFiltre_retourneTousLesSites() {
        List<Site> result = SiteFilter.filter(sites, "", SiteFilter.TOUS, SiteFilter.TOUS);
        assertEquals(5, result.size());
    }

    @Test
    public void testFiltreParNom_insensibleALaCasse() {
        List<Site> result = SiteFilter.filter(sites, "jem", SiteFilter.TOUS, SiteFilter.TOUS);
        assertEquals(1, result.size());
        assertEquals("Amphitheatre d'El Jem", result.get(0).getNom());
    }

    @Test
    public void testFiltreParGouvernorat() {
        List<Site> result = SiteFilter.filter(sites, "", "Tunis", SiteFilter.TOUS);
        assertEquals(2, result.size());
    }

    @Test
    public void testFiltreParCategorie() {
        List<Site> result = SiteFilter.filter(sites, "", SiteFilter.TOUS, "patrimoine");
        assertEquals(2, result.size());
    }

    @Test
    public void testFiltreCombine_gouvernoratEtCategorie() {
        List<Site> result = SiteFilter.filter(sites, "", "Tunis", "culture");
        assertEquals(1, result.size());
        assertEquals("Medina de Tunis", result.get(0).getNom());
    }

    @Test
    public void testFiltreSansResultat_retourneListeVide() {
        List<Site> result = SiteFilter.filter(sites, "xyz_inexistant", "Tunis", "plage");
        assertTrue(result.isEmpty());
    }
}