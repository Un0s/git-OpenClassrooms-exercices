# Olympic Games Dashboard

Application Angular affichant des statistiques olympiques par pays. Depuis le tableau de bord, sélectionnez un pays dans le graphique pour consulter ses participations et ses performances.

## Sommaire

- [Fonctionnalités](#fonctionnalités)
- [Prérequis](#prérequis)
- [Installation et lancement](#installation-et-lancement)
- [Organisation du projet](#organisation-du-projet)
- [Données et gestion des erreurs](#données-et-gestion-des-erreurs)
- [Tests et build](#tests-et-build)

## Fonctionnalités

- Tableau de bord avec le nombre de pays et de Jeux olympiques, ainsi qu’un graphique circulaire des médailles par pays.
- Navigation du graphique vers la page de détail `/country/:id`.
- Page pays avec le nombre de participations, le total des médailles et des athlètes, et un graphique d’évolution.
- Messages destinés à l’utilisateur pour les pays introuvables, les données absentes et les URL inconnues.

## Prérequis

- Node.js 22 LTS et npm.
- Le projet utilise Angular 18 et son Angular CLI local. Il n’est pas nécessaire d’installer le CLI globalement.

## Installation et lancement

À la racine du projet, installez les dépendances puis démarrez le serveur de développement :

```bash
npm install
npm start
```

Ouvrez ensuite [http://localhost:4200](http://localhost:4200).

## Organisation du projet

```text
src/app/
├── components/
│   ├── country-card/
│   ├── country-chart/
│   ├── header/
│   └── medal-chart/
├── models/
│   ├── olympic-country.ts
│   └── participation.ts
├── pages/
│   ├── country/
│   ├── home/
│   └── not-found/
├── services/
│   └── data.service.ts
├── app-routing.module.ts
└── app.module.ts
```

- `pages/` contient les pages d’accueil, de détail d’un pays et d’URL inconnue.
- `components/` regroupe le titre et les indicateurs partagés, les graphiques et la carte de statistiques.
- `models/` définit les types des pays et de leurs participations.
- `services/` fournit les données aux pages.
- `app-routing.module.ts` associe les URL aux pages.

La description des responsabilités et des routes est dans [ARCHITECTURE.md](./ARCHITECTURE.md).

## Données et gestion des erreurs

`DataService` fournit actuellement un tableau statique typé avec `OlympicCountry[]`. Les pages récupèrent les données depuis ce service et préparent les valeurs à afficher. Elles présentent aussi des états pour les données absentes ou les erreurs de chargement. La route générique affiche une page dédiée lorsqu’une URL ne correspond à aucune route.

Les données pourront être chargées depuis une API ultérieurement, en conservant le service comme point d’accès.

## Tests et build

```bash
npm test
npm run build
```

`npm test` lance les tests Angular avec Jasmine et Karma. `npm run build` compile l’application et génère les fichiers dans `dist/`.
