# Pronostics Foot — projet Android

## Ce que fait l'app
- Au premier lancement : un écran "18 ans et plus" à confirmer (bouton Continuer / Quitter).
  Le choix est mémorisé, donc l'écran ne revient pas aux lancements suivants.
- Ensuite, affiche une liste de pronostics foot (match, date, pronostic, cote estimée)
- Une bannière de pub AdMob en bas de l'écran (revenu publicitaire)
- Un message légal obligatoire dans la page (18+, aucune garantie de gain)

## Comment compiler le .apk

### Option A — Sur PC avec Android Studio
1. Installe **Android Studio** (gratuit) : https://developer.android.com/studio
2. Ouvre ce dossier `PronosticsFoot` avec "Open an existing project"
3. Laisse Gradle synchroniser (ça télécharge les dépendances, connexion internet nécessaire)
4. Build > Build Bundle(s) / APK(s) > Build APK(s)
5. Pour publier sur le Play Store, utilise plutôt "Generate Signed App Bundle"

### Option B — Depuis ton téléphone, sans PC (GitHub Actions)
Ce projet contient déjà le fichier `.github/workflows/build.yml` qui compile l'APK
gratuitement dans le cloud de GitHub.

1. Crée un compte gratuit sur https://github.com
2. Crée un nouveau dépôt (repository), public ou privé, peu importe
3. Dézippe `PronosticsFoot.zip` sur ton téléphone
4. Sur la page du dépôt GitHub, clique "Add file" > "Upload files", puis dépose
   tout le contenu du dossier dézippé (glisser-déposer marche aussi depuis
   certains gestionnaires de fichiers mobiles)
5. Valide ("Commit changes")
6. Va dans l'onglet **Actions** du dépôt : la compilation démarre automatiquement
   (ou clique "Run workflow" si elle ne démarre pas)
7. Attends la coche verte ✅, puis ouvre ce run et télécharge l'artefact
   `app-debug-apk` dans la section "Artifacts" en bas de page
8. C'est un .zip contenant `app-debug.apk` : dézippe-le, puis installe-le sur
   ton téléphone (autorise "sources inconnues" si demandé)

⚠️ Ce build est un **APK de debug**, utile pour tester. Pour publier sur le
Play Store, il faut un APK/Bundle **signé** — dis-moi si tu veux que j'ajoute
cette étape au workflow.

## ⚠️ Avant de publier, remplace OBLIGATOIREMENT :
- `AndroidManifest.xml` → ton vrai **App ID AdMob** (actuellement l'ID de test Google)
- `activity_main.xml` → ton vrai **ID d'unité publicitaire** (actuellement l'ID de test Google)

Si tu publies avec les ID de test, Google Ads ne te paiera jamais : ce sont des IDs de
démonstration qui ne génèrent aucun revenu réel. Crée un compte sur https://admob.google.com
pour obtenir tes propres IDs.

## Mettre à jour les pronostics
Édite simplement `app/src/main/assets/predictions.json`. Pas besoin de recompiler le code Kotlin,
juste ce fichier JSON (il faut quand même recompiler l'APK pour que les changements partent
avec une nouvelle version, sauf si tu passes à un chargement depuis un serveur — voir plus bas).

## Pour aller plus loin
- Héberger `predictions.json` sur un serveur web et le charger par URL (au lieu du fichier local)
  permet de mettre à jour les pronostics sans republier l'app sur le Play Store.
- Ajoute un écran "Conditions d'utilisation" et une case à cocher "J'ai 18 ans et plus" à la
  première ouverture : Google Play et AdMob l'exigent pour les contenus liés aux paris sportifs.

## ⚠️ Important — politique Google Play
Google Play restreint fortement les apps liées aux pronostics et paris sportifs selon les pays :
pas de promesses de gains, mention claire qu'il s'agit d'une app informative (et non un service de
paris), et souvent un classement d'âge 18+. Lis la politique "Contenu interdit : jeux d'argent"
de Google Play avant de soumettre l'app, pour éviter un rejet ou une suspension de compte développeur.
