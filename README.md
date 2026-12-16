# Atelier Git · TeamTasks

Le code de l’application finale est sur `main`. L’atelier suit le support *TeamTasks – Introduction à Micronaut*. Gradle, la configuration, les packages, les fichiers et les imports nécessaires sont déjà fournis. Complète les `TODO` dans les fichiers Java sous `src/main/java/com/teamtasks`.

## Commencer

Avec Java 25, ouvre une branche de travail sur le premier exercice.

```bash
git switch -c travail/00-hello atelier/00-hello
git grep -n 'TODO:' -- src/main/java
```

Une fois les `TODO` complétés, lance `./gradlew run` (Windows PowerShell : `.\gradlew.bat run`). Les vérifications se font dans [Swagger UI](http://localhost:8080/swagger-ui/index.html), sur le serveur local. Arrête le serveur avec Ctrl+C avant de changer d’étape.

Enregistre tes changements sur ta branche, puis ouvre le prochain exercice sur une nouvelle branche.

```bash
git add src/main/java
git commit -m "Terminer l’exercice hello"
git switch -c travail/01-endpoint atelier/01-endpoint
```

Chaque point de départ utilise le corrigé de l’étape précédente. Tes commits restent dans tes branches `travail/*`, que tu peux rouvrir avec `git switch travail/01-endpoint`.

## Étapes

| Point de départ | Pages | À compléter | À vérifier |
| --- | --- | --- | --- |
| `atelier/00-hello` | 1–4 | Route et réponse de `TeamTasksController` | `GET /hello` renvoie 200 et le texte de bienvenue. Swagger UI s’ouvre. |
| `atelier/01-endpoint` | 5 | Route `GET /tasks` et liste de titres dans `TaskController` | 200 et trois chaînes JSON. |
| `atelier/02a-record` | 6 | Composants du record `Task` et données de démonstration dans le contrôleur | Observer la réponse de `GET /tasks` avec le record sans annotation de sérialisation. Le cours prévoit une erreur 500. |
| `atelier/02b-serialisation` | 7–8 | `@Serdeable`, enum `TaskStatus` et mise à jour du modèle et des données | 200 et deux objets JSON, avec des statuts `TODO` et `IN_PROGRESS`. |
| `atelier/03-repository` | 9–10 | Bean `TaskRepository`, stockage en mémoire et injection dans le contrôleur | 200 et les mêmes deux tâches. |
| `atelier/04-service` | 11–12 | Bean `TaskService`, tri par id et injection dans le contrôleur | 200 et les tâches dans l’ordre 1, 2. |
| `atelier/05-crud` | 13–18 | DTO, compteur d’identifiants, opérations dans les trois couches et annotations HTTP | POST → 201 et statut TODO. GET par id → 200. PUT → 200 et statut DONE. DELETE → 204. GET après suppression → 404. |
| `atelier/06-filtre` | 19 | Défi facultatif. Recevoir le statut dans le contrôleur et filtrer dans le service. | `GET /tasks?status=TODO` renvoie uniquement les tâches TODO. `GET /tasks` renvoie toute la liste. |

## Comparer avec un corrigé

Pour voir les ajouts attendus ou comparer ton code actuel au corrigé, remplace `01-endpoint` par le nom de ton étape.

```bash
git diff atelier/01-endpoint corrige/01-endpoint -- src/main/java
git diff corrige/01-endpoint -- src/main/java
```
