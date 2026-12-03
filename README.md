# discover-tunisia  🧭


Application mobile Android native (Java) de guide touristique permettant de découvrir les sites emblématiques, plages et circuits de Tunisie.

## 👥 Équipe & Répartition des modules

* **Jalel Aram (`Aram-Jalel`) — Team Leader :** Architecture commune, configuration GitHub, écran de démarrage (`SplashActivity`), navigation principale (`MainActivity` + `BottomNavigationView`), page d'accueil (`HomePageFragment`), intégration continue et gestion des Pull Requests.
  
* **Esghaier Montaha (`sghaiermontaha-glitch`) :** Catalogue et recherche des sites (`SiteListFragment`, `SiteAdapter`, `SiteFilter`), filtres multi-critères (recherche temps réel, gouvernorat, catégories), fiches détaillées (`SiteDetailActivity`) et navigation vers Google Maps.
  
* **Ela (`Ela`) :** Gestion des itinéraires touristiques (`ItineraireFragment`), adaptateurs, structure des données (`LinkedHashMap`), bascule thème clair/sombre (`DayNight`) et stockage local.
  
* **Mouadh (`Mouadh1311`) :** Gestion des favoris (`FavorisFragment`, `FavorisStore`), carte/géolocalisation (`MapFragment`, `MapHelper`), tests unitaires (`MapHelperTest`) et tests instrumentés / Espresso (`FavorisStoreTest`, `MainActivityNavigationTest`).

  

## 🏗️ Architecture & Navigation

L'application suit une architecture modulaire basée sur une activité principale et des fragments :

1. **`SplashActivity`** : Écran de lancement animé (Lottie) qui redirige automatiquement vers l'écran principal.
2. **`MainActivity`** : Conteneur principal intégrant un `FrameLayout` et une `BottomNavigationView` à 4 onglets :
   * **Accueil (`HomePageFragment`)** : Présentation et bouton d'accès rapide vers le catalogue.
   * **Explore (`SiteListFragment`)** : Liste filtrable et recherche multi-critères des sites touristiques.
   * **Favoris (`FavorisFragment`)** : Sites sauvegardés localement par l'utilisateur.
   * **Itinéraires (`ItineraireFragment`)** : Parcours, circuits enregistrés et bascule thème clair/sombre.



## 📚 Sources & Ressources externes

1) Team Leader — Jalel Aram (`Aram-Jalel`)
- **Splash Screen animé (Lottie) :** [How to create Animated Splash Screen using LottieFiles in Android Studio | Java (YouTube)](https://youtu.be/_YxeyUaY_7w?si=1tJ5rUPW4MTL41YU)
- **Bibliothèque & Studio Lottie :** [dotlottie-android (GitHub)](https://github.com/LottieFiles/dotlottie-android) — [Lottie Studio](https://lottie.ai/studio?c=dfaa7712-8849-4bc5-a8a4-6826162d73ca)
- **Bottom Navigation Bar :** [Bottom Navigation Bar in Android Studio (YouTube)](https://youtu.be/BSgMmzQZze0?si=lHmsbsX6DijRuWu0)

2) Esghaier Montaha (`sghaiermontaha-glitch`) — Catalogue, Recherche & Maps
- **Catalogue dynamique (`RecyclerView`) :** [Android Developers — Créer des listes dynamiques avec RecyclerView](https://developer.android.com/develop/ui/views/layout/recyclerview)
- **Filtrage temps réel (`TextWatcher` & `Spinner`) :** [Android Developers — Interface TextWatcher](https://developer.android.com/reference/android/text/TextWatcher) & [Composant Spinner](https://developer.android.com/develop/ui/views/components/spinner)
- **Navigation & Google Maps (`Intent` & URI `geo:`) :** [Google Maps Platform — Intents Google Maps pour Android](https://developers.google.com/maps/documentation/urls/android-intents)

3) Ela (`Ela`) — Itinéraires, Structures de données & Thème
- **Collections Java (`LinkedHashMap`) :** [Oracle Java 8 API — LinkedHashMap](https://docs.oracle.com/javase/8/docs/api/java/util/LinkedHashMap.html)
- **Affichage des listes (`RecyclerView`) :** [DEV Community — Implementing a RecyclerView in Android with Java](https://dev.to/theplebdev/implementing-a-recyclerview-in-android-with-java-1jf5)
- **Thème Clair / Sombre (`DayNight`) :** [Android Developers — Implémenter le thème sombre (Dark theme)](https://developer.android.com/develop/ui/views/theming/darktheme)

4) Mouadh (`Mouadh1311`) — Favoris, Géolocalisation & Tests
- **Persistance locale (`SharedPreferences` & `JSONArray`) :** [Android Developers — Save key-value data (`SharedPreferences`)](https://developer.android.com/training/data-storage/shared-preferences)
- **Géolocalisation (`Intent.ACTION_VIEW` & Maps) :** [Android Developers — Common Intents: Maps](https://developer.android.com/guide/components/intents-common#Maps)
- **Tests Unitaires, Instrumentés & Espresso :** [Android Developers — Local unit tests (JUnit 4)](https://developer.android.com/training/testing/local-tests) & [Espresso UI tests](https://developer.android.com/training/testing/espresso)
