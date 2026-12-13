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
│   ├── header/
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

- `pages/` contient les pages accessibles dans l’application : l’accueil, le détail d’un pays et la page affichée pour une URL inconnue.
- `components/` contient les éléments d’interface réutilisables :
  - `header/` affiche le titre d’une page et ses indicateurs. Il est utilisé sur l’accueil et la page pays.
  - `medal-chart/` affiche le graphique circulaire du tableau de bord et émet l’identifiant du pays sélectionné.
  - `country-chart/` affiche l’évolution des médailles d’un pays.
  - `country-card/` contient un composant de statistiques de pays, actuellement déclaré dans le module de l’application.
- `models/` décrit la forme des données d’un pays et de ses participations.
- `services/` contient `DataService`, le point d’accès aux données olympiques.
- `app-routing.module.ts` associe les URL aux pages. `app.module.ts` déclare les composants non standalone et importe le `HeaderComponent` standalone.

## Routes

| URL | Page | Comportement |
| --- | --- | --- |
| `/` | `HomeComponent` | Affiche les indicateurs globaux et le graphique des médailles par pays. |
| `/country/:id` | `CountryComponent` | Affiche les indicateurs et le graphique d’évolution du pays demandé. |
| `/not-found` | `NotFoundComponent` | Affiche la page introuvable. |
| Toute autre URL | `NotFoundComponent` | La route générique `**` affiche la page introuvable. |

## Données et gestion des erreurs

`DataService` contient actuellement les données olympiques sous forme de tableau statique typé. Il est disponible dans toute l’application grâce à `providedIn: 'root'` et retourne les données de façon synchrone.

`HomeComponent` prépare les indicateurs et les valeurs du graphique circulaire. `CountryComponent` lit l’identifiant dans l’URL, cherche le pays correspondant et prépare ses indicateurs et les données du graphique d’évolution. Les composants graphiques reçoivent ces valeurs en entrée; le graphique du tableau de bord émet l’identifiant sélectionné pour déclencher la navigation.

Les pages affichent des messages lorsque les données sont absentes, que le pays demandé n’existe pas ou qu’une erreur survient pendant le chargement. La route générique couvre les URL inconnues. Comme les données sont actuellement statiques et synchrones, il n’y a pas d’abonnement à un Observable du service à nettoyer.

## Évolution vers une API

Les pages utilisent `DataService` au lieu de contenir elles-mêmes la source des données. Le service pourra ensuite récupérer les données depuis une API et exposer un flux asynchrone. Les modèles continueront à décrire leur format, et les pages pourront continuer à s’appuyer sur le service.
