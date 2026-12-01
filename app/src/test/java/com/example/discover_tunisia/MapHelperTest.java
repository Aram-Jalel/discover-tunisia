package com.example.discover_tunisia;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MapHelperTest {

    @Test
    public void testCoordonneesValides_retourneTrue() {
        Site elJem = new Site("Amphitheatre d'El Jem", "Desc", "Mahdia",
                "patrimoine", 35.2964, 10.7068, "el_jem");
        assertTrue(MapHelper.areCoordinatesValid(elJem));
    }

    @Test
    public void testSiteNullOuZero_retourneFalse() {
        assertFalse(MapHelper.areCoordinatesValid(null));
        Site zero = new Site("Zero", "Desc", "Tunis", "culture", 0.0, 0.0, "x");
        assertFalse(MapHelper.areCoordinatesValid(zero));
    }

    @Test
    public void testCoordonneesHorsBornes_retourneFalse() {
        Site invalide = new Site("Test", "Desc", "Tunis", "culture", 95.0, 10.0, "x");
        assertFalse(MapHelper.areCoordinatesValid(invalide));
    }

    @Test
    public void testFormatCoordinates_afficheNordEst() {
        Site carthage = new Site("Site de Carthage", "Desc", "Tunis",
                "patrimoine", 36.8528, 10.3233, "carthage");
        assertEquals("36.8528° N, 10.3233° E", MapHelper.formatCoordinates(carthage));
    }
}