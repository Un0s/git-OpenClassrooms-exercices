# Définition d'API — Rental

Base URL Mockoon : `http://localhost:3001`. Les exemples et statuts sont relevés dans `ressources/mockoon/rental-oc.json`; les champs de requête sont complétés à partir du front-end et du schéma `ressources/sql/script.sql`.

Les routes protégées attendent `Authorization: Bearer <token>` (le jeton de test Mockoon est `jwt`). Les créations et modifications de location utilisent `multipart/form-data`, conformément au front-end.

| **URL** | **Méthode** | **Description** | **Params (path/query)** | **Body (JSON)** | **Status** | **Exemple de réponse** |
|---|---|---|---|---|---|---|
| `/api/auth/register` | POST | Créer un compte utilisateur | - | `{"name":"Test TEST","email":"test@test.com","password":"test!31"}` | 200, 400 | 200 : `{"token":"jwt"}`<br>400 (champ obligatoire absent) : `{}` |
| `/api/auth/login` | POST | Authentifier un utilisateur | - | `{"email":"test@test.com","password":"test!31"}` | 200, 401 | 200 : `{"token":"jwt"}`<br>401 : `{"message":"error"}` |
| `/api/messages` | POST | Envoyer un message à propos d'une location (authentification requise) | - | `{"user_id":1,"rental_id":1,"message":"Bonjour, cette location est-elle disponible ?"}` | 200, 400, 401 | 200 : `{"message":"Message send with success"}`<br>400 (champ obligatoire absent) : `{}`<br>401 : corps vide |
| `/api/auth/me` | GET | Consulter le profil de l'utilisateur connecté (authentification requise) | - | Aucun | 200, 401 | 200 : `{"id":1,"name":"Test TEST","email":"test@test.com","created_at":"2022/02/02","updated_at":"2022/08/02"}`<br>401 : `{}` |
| `/api/rentals` | GET | Lister les locations (authentification requise) | - | Aucun | 200, 401 | 200 : `{"rentals":[{"id":1,"name":"test house 1","surface":432,"price":300,"picture":"https://example.com/house.jpg","description":"Description de la location","owner_id":1,"created_at":"2012/12/02","updated_at":"2014/12/02"}]}`<br>401 : corps vide |
| `/api/rentals/{id}` | GET | Consulter le détail d'une location (authentification requise) | `id` (path, entier) : identifiant de la location | Aucun | 200, 401 | 200 : `{"id":1,"name":"dream house","surface":24,"price":30,"picture":["https://example.com/house.jpg"],"description":"Description de la location","owner_id":1,"created_at":"2012/12/02","updated_at":"2014/12/02"}`<br>401 : corps vide |
| `/api/rentals` | POST | Créer une location (authentification requise) | - | `multipart/form-data` : `name` (texte), `surface` (nombre), `price` (nombre), `picture` (fichier), `description` (texte) | 200, 401 | 200 : `{"message":"Rental created !"}`<br>401 : corps vide |
| `/api/rentals/{id}` | PUT | Modifier une location (authentification requise) | `id` (path) : identifiant de la location | `multipart/form-data` : `name` (texte), `surface` (nombre), `price` (nombre), `description` (texte). Le front-end ne renvoie pas `picture` à la modification. | 200, 401 | 200 : `{"message":"Rental updated !"}`<br>401 : corps vide |
| `/api/user/{id}` | GET | Consulter le profil d'un utilisateur (authentification requise dans Mockoon) | `id` (path, entier) : identifiant de l'utilisateur | Aucun | 200, 401 | 200 : `{"id":2,"name":"Owner Name","email":"test@test.com","created_at":"2022/02/02","updated_at":"2022/08/02"}`<br>401 : corps vide |

## Entités métier et relations

Le schéma SQL définit trois entités :

- **User** (`USERS`) : `id`, `email` (unique), `name`, `password`, `created_at`, `updated_at`.
- **Rental** (`RENTALS`) : `id`, `name`, `surface`, `price`, `picture`, `description`, `owner_id`, `created_at`, `updated_at`. Une location appartient à un utilisateur.
- **Message** (`MESSAGES`) : `id`, `rental_id`, `user_id`, `message`, `created_at`, `updated_at`. Un message est lié à un utilisateur et à une location.

Les mots de passe doivent être stockés sous forme de hash et ne jamais être renvoyés dans les réponses API.

## Dépendances Spring Boot suggérées

- `spring-boot-starter-web` : contrôleurs REST et réception de `multipart/form-data`.
- `spring-boot-starter-data-jpa` : persistance des entités et relations.
- `mysql-connector-j` : connexion à la base MySQL du projet.
- `spring-boot-starter-validation` : validation des DTO (champs requis, formats, valeurs).
- `spring-boot-starter-security` et une bibliothèque JWT : hash des mots de passe et protection des routes par jeton.
- `spring-boot-starter-test` : tests des contrôleurs et services.

Le choix précis de la bibliothèque JWT et du stockage des images reste à valider avec le mentor. Le schéma SQL stocke `picture` comme une chaîne/URL, pas comme un fichier binaire.

## Points à valider avant l'implémentation

1. **Connexion :** le front-end envoie `email`, mais la règle Mockoon de la réponse `401` teste `login`. Corriger ou confirmer cette règle pour que l'erreur d'identifiants invalides corresponde au contrat.
2. **Photo :** la liste renvoie `picture` comme une chaîne, tandis que le détail Mockoon le renvoie comme un tableau. Le schéma SQL et l'interface front-end utilisent une chaîne.
3. **Erreurs :** Mockoon ne configure aucune réponse `500`. Les corps `401` varient selon les routes (`{}`, corps vide ou message JSON); conserver les réponses validées avec le mentor.
4. **Location introuvable :** Mockoon ne définit pas de réponse `404` spécifique pour `GET /api/rentals/{id}`. Faire valider le comportement cible.
5. **Messages :** la requête du front-end fournit `user_id`; le back-end devrait vérifier qu'il correspond à l'utilisateur du jeton au lieu de lui faire confiance.
