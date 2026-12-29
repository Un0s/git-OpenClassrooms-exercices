# ChaTop

Application de gestion de locations immobilières. Le dépôt contient un front-end Angular et une API REST Java Spring Boot.

## Prérequis

- Java 25
- Node.js 22 et npm
- MySQL
- Git

## Structure du projet

- `src/` : application front-end Angular
- `src/backend/` : API Java Spring Boot
- `ressources/sql/script.sql` : création des tables MySQL
- `ressources/mockoon/rental-oc.json` : environnement Mockoon
- `ressources/definition-api.md` : contrat de l'API

## Installation

```bash
git clone https://github.com/Un0s/git-OpenClassrooms-exercices.git
cd git-OpenClassrooms-exercices
git switch projet_backend
```

### Préparer MySQL

1. Créez une base de données nommée `chatop`.
2. Exécutez `ressources/sql/script.sql` sur cette base.

Exemple de commande SQL :

```sql
CREATE DATABASE chatop
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

## Lancer le backend

Configurez les variables d'environnement avant de démarrer l'API. Exemple dans PowerShell :

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/chatop_db"
$env:DB_USERNAME = "chatop"
$env:DB_PASSWORD = "votre_mot_de_passe"
$bytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$rng.Dispose()
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
```

`JWT_SECRET` doit être une clé Base64 suffisamment longue. La commande ci-dessus génère une clé aléatoire valable pour la session PowerShell courante. Ne publiez pas cette clé et ne la commitez pas.

Depuis la racine du dépôt :

```powershell
cd .\src\backend
.\mvnw.cmd spring-boot:run
```

L'API est disponible sur `http://localhost:8080`. Le répertoire des images est `./uploads` par défaut. Il peut être configuré avec `UPLOADS_DIR`.

### Tests du backend

Depuis `src/backend` :

```powershell
.\mvnw.cmd test
```

## Documentation Swagger

Lorsque le backend est lancé :

- Interface Swagger : <http://localhost:8080/swagger-ui/index.html>
- Spécification OpenAPI JSON : <http://localhost:8080/v3/api-docs>

Les routes protégées utilisent un token JWT. Dans Swagger, cliquez sur **Authorize** et saisissez le token reçu lors de l'inscription ou de la connexion.

## Routes de l'API

| Méthode | Route | Description | Authentification |
|---|---|---|---|
| `POST` | `/api/auth/register` | Créer un compte et recevoir un token | Non |
| `POST` | `/api/auth/login` | Se connecter et recevoir un token | Non |
| `GET` | `/api/auth/me` | Consulter son profil | Oui |
| `GET` | `/api/rentals` | Lister les locations | Oui |
| `GET` | `/api/rentals/{id}` | Consulter une location | Oui |
| `POST` | `/api/rentals` | Créer une location (`multipart/form-data`) | Oui |
| `PUT` | `/api/rentals/{id}` | Modifier une location (`multipart/form-data`) | Oui |
| `POST` | `/api/messages` | Envoyer un message | Oui |
| `GET` | `/api/user/{id}` | Consulter le profil d'un utilisateur | Oui |

Pour envoyer un message, le `user_id` fourni doit correspondre à l'utilisateur du token. Pour modifier une location, l'utilisateur doit en être le propriétaire.

## Lancer le front-end

Depuis la racine du dépôt :

```powershell
npm install
npm run start
```

Le front-end est servi par Angular CLI. Par défaut, son URL d'API est configurée pour Mockoon (`localhost:3001/api/`). Pour l'utiliser avec l'API Spring Boot, vérifiez l'URL configurée dans `src/environments/environment.ts`.

### Tests et build du front-end

```powershell
npm run test
npm run build
```

## Mockoon

Pour tester avec l'API simulée :

1. Installez [Mockoon](https://mockoon.com/).
2. Ouvrez `ressources/mockoon/rental-oc.json`.
3. Démarrez l'environnement Mockoon.

## Configuration et sécurité

Le backend lit les paramètres de connexion depuis `DB_URL`, `DB_USERNAME` et `DB_PASSWORD`. La durée de validité du JWT peut être réglée avec `JWT_EXPIRATION_MS` ; sa valeur par défaut est d'une heure.

Ne commitez jamais de mot de passe, de clé JWT ou de fichier de configuration local contenant des secrets.