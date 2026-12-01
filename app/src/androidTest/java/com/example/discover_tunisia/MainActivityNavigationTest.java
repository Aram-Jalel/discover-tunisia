package com.example.discover_tunisia;

import android.content.Context;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

@RunWith(AndroidJUnit4.class)
public class MainActivityNavigationTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void resetFavoris() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        FavorisStore.clear(context);
    }

    @Test
    public void testNavigationOngletsPrincipaux() {
        onView(withId(R.id.recyclerSites)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_favorite)).perform(click());
        onView(withId(R.id.textVideFavoris)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_itinerary)).perform(click());
        onView(withId(R.id.btnNouveau)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_map)).perform(click());
        onView(withId(R.id.recyclerMapSites)).check(matches(isDisplayed()));
    }
}