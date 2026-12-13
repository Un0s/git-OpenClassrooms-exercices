# Olympic Games Dashboard

Application Angular qui affiche des statistiques olympiques par pays.

## Démarrer l’application

Installe les dépendances, puis lance le serveur de développement :

```bash
npm install
npm start
```

Ouvre ensuite [http://localhost:4200](http://localhost:4200). L’application affiche le tableau de bord. Sélectionne un pays dans le graphique pour ouvrir sa page de détail.

## Organisation du code

- `src/app/pages/` contient les pages d’accueil, de détail d’un pays et de page introuvable.
- `src/app/components/` contient les éléments d’affichage : la carte de statistiques d’un pays et les graphiques.
- `src/app/models/` contient les types `OlympicCountry` et `Participation`.
- `src/app/services/data.service.ts` contient les données olympiques et les fournit aux pages.
- `src/app/app-routing.module.ts` définit les routes de l’application.

Le détail de l’architecture est décrit dans [ARCHITECTURE.md](./ARCHITECTURE.md).

## Données

`DataService` fournit actuellement un tableau statique typé avec `OlympicCountry[]`. Les pages utilisent le service pour obtenir les données, puis transmettent les valeurs d’affichage aux composants graphiques et à la carte.

À terme, le service pourra être adapté pour charger les données depuis une API.

## Commandes utiles

```bash
npm run build
npm test
```

La commande de build génère les fichiers dans `dist/`. La commande de test lance les tests Angular.
