package com.example.discover_tunisia;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class FavorisStoreTest {
    private Context context;
    private Site elJem;
    private Site carthage;

    @Before
    public void setUp() {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        FavorisStore.clear(context);
        elJem = new Site("Amphitheatre d'El Jem", "Desc", "Mahdia",
                "patrimoine", 35.2964, 10.7068, "el_jem");
        carthage = new Site("Site de Carthage", "Desc", "Tunis",
                "patrimoine", 36.8528, 10.3233, "carthage");
    }

    @Test
    public void testAjouterEtEviterDoublons() {
        FavorisStore.ajouter(context, elJem);
        FavorisStore.ajouter(context, elJem);
        assertEquals(1, FavorisStore.getAll(context).size());
        assertTrue(FavorisStore.isFavori(context, elJem));
    }

    @Test
    public void testRetirerSupprimeLeSite() {
        FavorisStore.ajouter(context, elJem);
        FavorisStore.ajouter(context, carthage);
        FavorisStore.retirer(context, elJem);
        assertFalse(FavorisStore.isFavori(context, elJem));
        assertTrue(FavorisStore.isFavori(context, carthage));
        assertEquals(1, FavorisStore.getAll(context).size());
    }

    @Test
    public void testToggleInverseEtat() {
        boolean ajoute = FavorisStore.toggle(context, elJem);
        assertTrue(ajoute);
        assertTrue(FavorisStore.isFavori(context, elJem));

        boolean retire = FavorisStore.toggle(context, elJem);
        assertFalse(retire);
        assertFalse(FavorisStore.isFavori(context, elJem));
    }
}