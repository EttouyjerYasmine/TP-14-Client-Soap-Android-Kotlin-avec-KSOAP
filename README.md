# TP-14 : Client SOAP Android Kotlin avec KSOAP

Ce projet est un **client Android** développé en **Kotlin** qui consomme un service **SOAP** via la librairie **ksoap2-android**.  
Il s’inscrit dans le cadre du TP 14 de l’UE Architecture Microservices.

---

## 🚀 Fonctionnalités

- Récupération de la liste des comptes (`getComptes`)
- Création d’un nouveau compte (`createCompte`)
- Suppression d’un compte (`deleteCompte`)
- Affichage des comptes dans une **RecyclerView** avec un `CompteAdapter`
- Gestion des actions **Modifier** et **Supprimer** via des boutons

---

## 📂 Structure du projet

ma.projet.soapclient
├── beans
│    ├── Compte.kt
│    └── TypeCompte.kt
├── ws
│    └── Service.kt
├── adapter
│    └── CompteAdapter.kt
├── MainActivity.kt
└── res/layout
├── activity_main.xml
└── item.xml


---

## ⚙️ Dépendances

Dans `build.gradle.kts (Module: app)` :

```kotlin
dependencies {
    implementation("com.google.android.material:material:1.4.0")
    implementation("com.github.simpligility.ksoap2-android:ksoap2-android:3.6.4")
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
}
```

## ⚙️ Démonstration

<img width="134" height="238" alt="TP14 1" src="https://github.com/user-attachments/assets/ac6f0c56-0a47-4f3f-8ea4-9864eaced2d3" />

<img width="130" height="133" alt="TP14 2" src="https://github.com/user-attachments/assets/132488d4-1703-4aa8-a186-5ecf8909fd23" />


## ✨ Auteur

Réalisé par : Ettouyjer yasmine.

Encadré par : Pr.Mohamed Lechgar.
