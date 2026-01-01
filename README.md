# TP 28 - SonarQube (local) — Analyse d'un projet Java Maven

## Objectif de l'activité
Mettre en place SonarQube en local (Docker), créer un projet, générer un token, lancer l'analyse d'un projet Java Maven, puis interpréter les résultats (Quality Gate, bugs, odeurs de code, vulnérabilités, couverture…).

## Prérequis
- Docker Desktop (ou Docker Engine)
- Navigateur Web
- JDK 11+ installé
- Maven installé (ou Maven Wrapper mvnw)

## Structure du projet
```
.
├── pom.xml                          # Configuration Maven
├── src/
│   ├── main/java/com/example/
│   │   ├── Student.java             # Classe avec bugs et code smells intentionnels
│   │   └── StudentManager.java      # Gestionnaire avec exemples de problèmes
│   └── test/java/com/example/
│       ├── StudentTest.java         # Tests unitaires
│       └── StudentManagerTest.java  # Tests unitaires
├── docker-setup.bat                 # Script Windows pour démarrer SonarQube
├── docker-setup.sh                  # Script Linux/Mac pour démarrer SonarQube
├── analyze.bat                      # Script Windows pour lancer l'analyse
├── analyze.sh                       # Script Linux/Mac pour lancer l'analyse
└── images/                          # Captures d'écran du TP
    ├── cap1.png                     # Écran de connexion SonarQube
    └── cap2.png                     # Overview et Quality Gate
```

## Étape 1 — Démarrer SonarQube en local (Docker)

### Windows
```batch
docker-setup.bat
```

### Linux/Mac
```bash
chmod +x docker-setup.sh
./docker-setup.sh
```

### Manuellement
```bash
# Créer les volumes Docker (persistance)
docker volume create sonarqube_data
docker volume create sonarqube_logs
docker volume create sonarqube_extensions

# Lancer SonarQube sur le port 9999
docker run -d --name sonarqube -p 9999:9000 \
  -v sonarqube_data:/opt/sonarqube/data \
  -v sonarqube_logs:/opt/sonarqube/logs \
  -v sonarqube_extensions:/opt/sonarqube/extensions \
  sonarqube:lts-community
```

### Vérifier l'accès web
Ouvrir : http://localhost:9999

**Identifiants par défaut** : `admin` / `admin` (SonarQube demande ensuite de changer le mot de passe)

**Note** : Attendez 30-60 secondes après le démarrage pour que SonarQube soit prêt.

![SonarQube Login](images/cap1.png)

## Étape 2 — Créer un projet SonarQube (mode manuel)

1. Ouvrir "Projects" dans la barre du haut
2. Cliquer sur "Create Project"
3. Choisir "Manually" (projet local)
4. Renseigner :
   - **Project display name** : `Student_class`
   - **Project key** : `Student_class`

## Étape 3 — Générer un token

1. Après création, choisir "Analyser localement"
2. Générer un "project token" :
   - **Token name** : `Analyze Student_class`
   - **Expiration** : `30 days`
   - Cliquer sur "Generate"
3. **Copier et sauvegarder le token**

> **⚠️ Remarque importante** : Le token fourni dans les commandes est : `sqp_779ff4f7f9272c8b9ad42a7c37488ecf0475414b`

## Étape 4 — Lancer l'analyse

### Windows
```batch
analyze.bat
```

### Linux/Mac
```bash
chmod +x analyze.sh
./analyze.sh
```

### Manuellement
```bash
mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
  -Dsonar.projectKey=Student_class \
  -Dsonar.projectName=Student_class \
  -Dsonar.host.url=http://127.0.0.1:9999 \
  -Dsonar.token=sqp_779ff4f7f9272c8b9ad42a7c37488ecf0475414b
```

### Résultat attendu
- Maven télécharge des dépendances (si nécessaire)
- Lance les tests
- Envoie l'analyse vers SonarQube
- Message final : "ANALYSIS SUCCESSFUL"

## Étape 5 — Consulter les résultats dans SonarQube

1. Ouvrir le projet : **Projects → Student_class**
2. Lire les sections principales :
   - **Overview** : résumé + Quality Gate
   - **Issues** : liste détaillée (Bugs, Code Smells, Vulnerabilities)
   - **Security Hotspots** : points à valider (revue sécurité)
   - **Measures** : métriques (duplication, complexité…)
   - **Code** : code annoté + explications règle par règle
   - **Activity** : historique des analyses

### Exemple d'écran Overview et Quality Gate

L'écran Overview affiche le Quality Gate qui indique si le projet respecte les critères minimaux (bugs, vulnérabilités, coverage, duplications… selon la configuration).

![Quality Gate Overview](images/cap2.png)

> **Note** : Un Quality Gate peut échouer ("Failed") s'il y a trop de bugs ou une couverture trop faible. Quand toutes les conditions sont satisfaites, le projet est "Passed".

### Ordre conseillé pour corriger
1. **Bugs** (priorité haute)
2. **Vulnerabilities / Hotspots** (sécurité)
3. **Code Smells** (maintenabilité)
4. **Coverage** (ajout de tests)

## Exemples de problèmes dans le code

### Bugs intentionnels
- Division par zéro non gérée dans `calculateAverage()`
- Comparaison de strings avec `==` au lieu de `equals()`
- Validation manquante dans `setAge()`

### Code Smells
- Méthode trop longue/complexe : `generateReport()`, `processStudents()`
- Code dupliqué : `printInfo()` et `printDetails()`, `displayStudentInfo()`
- Méthode non utilisée : `unusedMethod()`
- Retour de référence directe : `getCourses()`

### Vulnérabilités potentielles
- Comparaison de strings incorrecte
- NullPointerException possible

## Dépannage (problèmes fréquents)

### Erreur 401 / Unauthorized
- **Cause** : Token invalide
- **Solution** : Régénérer le token dans SonarQube et relancer

### Connection refused
- **Cause** : SonarQube non démarré ou mauvaise URL
- **Solution** : Vérifier que le conteneur Docker est en cours d'exécution : `docker ps`

### Projet introuvable
- **Cause** : `sonar.projectKey` différent de celui créé dans SonarQube
- **Solution** : Vérifier que la clé correspond exactement (sensible à la casse)

### Analyse très lente
- **Cause** : Machine chargée / SonarQube pas encore "Ready"
- **Solution** : Attendre que SonarQube soit complètement démarré (vérifier dans les logs : `docker logs sonarqube`)

### Arrêter SonarQube
```bash
docker stop sonarqube
docker rm sonarqube
```

### Redémarrer SonarQube (avec données préservées)
```bash
docker start sonarqube
```

## Commandes utiles

### Vérifier l'état de SonarQube
```bash
docker ps
docker logs sonarqube
```

### Nettoyer et redémarrer
```bash
docker stop sonarqube
docker rm sonarqube
# Puis relancer avec docker-setup.bat ou docker-setup.sh
```

## Notes importantes

- Les volumes Docker préservent les données entre les redémarrages
- Le token est un secret : ne pas le publier ou le commiter
- Le projet contient intentionnellement des bugs et code smells pour illustrer l'analyse SonarQube

