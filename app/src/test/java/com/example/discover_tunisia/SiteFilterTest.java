package com.example.discover_tunisia;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class SiteFilterTest {

    private List<Site> sample() {
        List<Site> l = new ArrayList<>();
        l.add(new Site("Medina de Tunis", "d", "Tunis", "culture", 0, 0));
        l.add(new Site("Site de Carthage", "d", "Tunis", "patrimoine", 0, 0));
        l.add(new Site("Plage de Hammamet", "d", "Nabeul", "plage", 0, 0));
        return l;
    }

    @Test
    public void rechercheParNom_ignoreLaCasse() {
        List<Site> r = SiteFilter.filter(sample(), "CARTHAGE", SiteFilter.TOUS, SiteFilter.TOUS);
        assertEquals(1, r.size());
        assertEquals("Site de Carthage", r.get(0).getNom());
    }

    @Test
    public void filtreParGouvernorat() {
        List<Site> r = SiteFilter.filter(sample(), "", "Tunis", SiteFilter.TOUS);
        assertEquals(2, r.size());
    }

    @Test
    public void filtresCombines() {
        List<Site> r = SiteFilter.filter(sample(), "", "Tunis", "culture");
        assertEquals(1, r.size());
        assertEquals("Medina de Tunis", r.get(0).getNom());
    }

    @Test
    public void listeVide_quandAucunResultat() {
        List<Site> r = SiteFilter.filter(sample(), "xyz", SiteFilter.TOUS, SiteFilter.TOUS);
        assertTrue(r.isEmpty());
    }

    @Test
    public void sansFiltre_retourneTout() {
        List<Site> r = SiteFilter.filter(sample(), "", SiteFilter.TOUS, SiteFilter.TOUS);
        assertEquals(3, r.size());
    }
}