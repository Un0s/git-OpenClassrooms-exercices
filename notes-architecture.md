# Mes premières observations sur le projet

J’ai parcouru les composants, les pages et les fichiers de configuration. Voici les points qui me semblent importants avant de faire évoluer l’application. Je n’ai pas modifié le code.

## 1. Les composants font beaucoup de choses

Les pages d’accueil et de pays chargent les données, font des calculs et créent les graphiques. Cela rend leur rôle moins clair et complique les tests.

À mon avis, les chargements de données gagneraient à être regroupés dans un service. Les calculs pourraient aussi être séparés de l’affichage.

## 2. Les données ne sont pas assez bien décrites

Les composants utilisent `any` pour les données. TypeScript ne peut donc pas bien vérifier leur contenu, même si le projet est configuré en mode strict.

Il manque des modèles pour décrire un pays et ses participations. Cela aiderait à repérer les erreurs et à comprendre les données.

## 3. Le chargement des données est répété

Les deux pages chargent le même fichier JSON directement avec `HttpClient`. Pour l’instant, les données viennent d’un fichier local, mais elles pourraient venir d’une API dans un vrai projet.

Un service commun permettrait de centraliser ce chargement et de faciliter un futur changement de source.

## 4. Quelques situations ne sont pas prévues

- Si l’URL contient un pays qui n’existe pas, le composant essaie quand même d’utiliser ses données.
- Les erreurs de chargement sont enregistrées, mais elles ne sont pas affichées à l’écran.
- Il n’y a pas de message prévu pendant le chargement ou si les données sont absentes.

Ces cas me semblent importants à traiter pour rendre l’application plus fiable.

## 5. Les graphiques et le code peuvent être nettoyés

Les graphiques sont créés par les composants, mais je ne vois pas de nettoyage explicite lorsqu’on quitte une page. Il faudra vérifier leur cycle de vie.

J’ai aussi remarqué du code de débogage (`console.log`), du code qui ne semble pas utile et quelques noms de variables peu explicites.

## 6. Les tests et la documentation semblent en retard

Certains tests du composant principal vérifient encore un titre qui n’apparaît plus dans le composant. Les tests des pages ne semblent pas configurer toutes leurs dépendances.

Le README décrit aussi des services et des modèles qui ne sont pas présents dans le code actuel.

## 7. Organisation générale

Les pages sont rangées dans `pages`, ce qui est facile à comprendre. Je n’ai pas trouvé de service mal placé : il n’y a pas encore de service dans le projet.



## Organisation proposée

Je propose de garder une structure simple, adaptée aux pages et aux données de cette application :

src/app/
├── app.module.ts
├── app-routing.module.ts
├── models/
│   └── olympic.model.ts
├── services/
│   └── olympic.service.ts
└─ components/
    └─ stat-card/
        ├── stat-card.component.ts
        ├── stat-card.component.html
        └── stat-card.component.scss
└── pages/
    ├── home/
    ├── country/
    └── not-found/

### Rôle des dossiers

- `pages/` contient les composants associés aux routes : l’accueil, le détail d’un pays et la page introuvable.
- `services/` contient le service chargé d’accéder aux données. Les pages ne feront pas elles-mêmes les requêtes HTTP.
- `models/` décrit la forme des données, par exemple un pays et ses participations.
- `components/` accueillera les éléments d’interface réutilisés par plusieurs pages. Il est actuellement vide ; je ne le remplirais que lorsqu’un besoin de réutilisation se présente.
- Les fichiers de routage et le module Angular restent à la racine de `app/`.

### Principes retenus

Le service sera fourni au niveau de l’application (`providedIn: 'root'`). Cela suit le modèle Singleton d’Angular : les pages utilisent le même service injecté pour charger les données, plutôt que de dupliquer les appels HTTP.

Cette séparation clarifiera les responsabilités : le service s’occupe de l’accès aux données, les modèles les décrivent et les pages préparent leur affichage. Cette structure devrait aussi faciliter le remplacement du fichier JSON par une API plus tard.

Cette arborescence est une proposition uniquement. À cette étape, aucun fichier n’est déplacé et aucun code n’est modifié.