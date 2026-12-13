# Architecture du projet

## Organisation des fichiers

```text
src/app/
├── app.component.ts
├── app.module.ts
├── app-routing.module.ts
├── components/
│   ├── country-card/
│   ├── country-chart/
│   └── medal-chart/
├── models/
│   ├── olympic-country.ts
│   └── participation.ts
├── pages/
│   ├── country/
│   ├── home/
│   └── not-found/
└── services/
    └── data.service.ts
```

## Rôle des dossiers

- `pages/` contient les pages accessibles dans l’application : l’accueil, le détail d’un pays et la page introuvable.
- `components/` contient les éléments d’affichage utilisés par les pages : la carte de statistiques d’un pays et les graphiques.
- `models/` décrit la forme des données d’un pays et de ses participations.
- `services/` contient `DataService`, qui fournit les données olympiques.
- `app-routing.module.ts` associe les adresses aux pages. `app.module.ts` déclare les composants de l’application.

## Utilisation des données

`DataService` contient le tableau statique des données olympiques. Il est disponible dans toute l’application grâce à `providedIn: 'root'`.

Les pages d’accueil et de pays récupèrent les données depuis ce service. Elles calculent les informations nécessaires et les transmettent aux composants d’affichage. Par exemple, la page d’accueil transmet les pays et leurs médailles au graphique, tandis que la page d’un pays transmet ses statistiques à la carte.

## Évolution vers une API

Les pages utilisent `DataService` au lieu de contenir elles-mêmes la source des données. Plus tard, le service pourra récupérer ces données depuis une API. Les modèles continueront à décrire leur format, et les pages pourront continuer à s’appuyer sur le service.
