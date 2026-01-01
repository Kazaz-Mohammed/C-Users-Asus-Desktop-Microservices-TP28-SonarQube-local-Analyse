# Instructions pour exécuter le TP SonarQube

## Étape 1 : Démarrer SonarQube avec Docker

### Sur Windows :
```batch
docker-setup.bat
```

### Sur Linux/Mac :
```bash
chmod +x docker-setup.sh
./docker-setup.sh
```

Attendez 30-60 secondes, puis ouvrez : **http://localhost:9999**

Identifiants par défaut : `admin` / `admin` (vous devrez changer le mot de passe au premier accès)

## Étape 2 : Créer le projet dans SonarQube

1. Connectez-vous à http://localhost:9999
2. Allez dans **Projects** (barre du haut)
3. Cliquez sur **Create Project**
4. Choisissez **Manually**
5. Renseignez :
   - **Project display name** : `Student_class`
   - **Project key** : `Student_class`
6. Choisissez **Locally** pour l'analyse

## Étape 3 : Générer un token

1. Dans la page de configuration, générez un **project token** :
   - **Token name** : `Analyze Student_class`
   - **Expiration** : `30 days`
2. **Copiez le token généré** (vous en aurez besoin pour l'analyse)

> **Note** : Le token fourni dans les scripts est déjà configuré, mais vous pouvez en générer un nouveau si nécessaire.

## Étape 4 : Lancer l'analyse

### Sur Windows :
```batch
analyze.bat
```

### Sur Linux/Mac :
```bash
chmod +x analyze.sh
./analyze.sh
```

### Ou manuellement :
```bash
mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
  -Dsonar.projectKey=Student_class \
  -Dsonar.projectName=Student_class \
  -Dsonar.host.url=http://127.0.0.1:9999 \
  -Dsonar.token=sqp_779ff4f7f9272c8b9ad42a7c37488ecf0475414b
```

## Étape 5 : Consulter les résultats

1. Retournez dans SonarQube : http://localhost:9999
2. Allez dans **Projects** → **Student_class**
3. Explorez les sections :
   - **Overview** : Quality Gate, métriques principales
   - **Issues** : Liste des bugs, code smells, vulnérabilités
   - **Security Hotspots** : Points à valider manuellement
   - **Measures** : Métriques détaillées (duplication, complexité, couverture...)
   - **Code** : Code annoté avec les problèmes identifiés
   - **Activity** : Historique des analyses

## Problèmes courants et solutions

### Erreur 401 / Unauthorized
- Régénérez le token dans SonarQube
- Vérifiez que le token est correct dans la commande

### Connection refused
- Vérifiez que SonarQube est démarré : `docker ps`
- Vérifiez l'URL (http://127.0.0.1:9999)

### Projet introuvable
- Vérifiez que `sonar.projectKey` correspond exactement à la clé créée dans SonarQube

### SonarQube lent au démarrage
- Attendez 30-60 secondes après le démarrage
- Vérifiez les logs : `docker logs sonarqube`

## Arrêter SonarQube

```bash
docker stop sonarqube
```

## Redémarrer SonarQube (avec données préservées)

```bash
docker start sonarqube
```

## Supprimer complètement SonarQube

```bash
docker stop sonarqube
docker rm sonarqube
# Les volumes sont préservés, donc vous pouvez relancer avec docker-setup.bat/sh
```

