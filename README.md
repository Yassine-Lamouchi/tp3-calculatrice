# Calculatrice REST — TP 3

**Étudiant :** Yassine Lamouchi  
**Groupe :** LSI3 2.1  
**Matière :** Architecture SOA et services web  
**Faculté des Sciences de Sfax — année universitaire 2026–2027**

## Présentation

Cette application Java expose une calculatrice sous forme d'API REST. Elle propose quatre opérations : addition, soustraction, multiplication et division. Les requêtes utilisent la méthode HTTP `GET` et les réponses sont au format JSON.

Le projet utilise Jakarta REST (JAX-RS), Jersey et Maven. Il est distribué sous la forme d'une application Web `.war` déployable sur Tomcat. Aucune base de données n'est nécessaire.

## Prérequis

- JDK 11 ou 17 ;
- IntelliJ IDEA (Community ou Ultimate) ;
- Apache Tomcat 10.1 ;
- Maven 3.9 ou une version compatible, ou le Maven intégré à IntelliJ ;
- Postman ou un navigateur pour tester l'API ;
- une connexion Internet pour le premier téléchargement des dépendances Maven.

Tomcat 9 n'est pas compatible avec les espaces de noms Jakarta utilisés dans ce projet.

## Structure

```text
tp3-calculatrice/
├── pom.xml
├── README.md
├── Calculatrice.postman_collection.json
├── livrables/
│   ├── calculatrice-rest.war
│   └── Rapport_TP3_Yassine_Lamouchi.pdf
└── src/
    ├── main/
    │   ├── java/tn/fss/calculatrice/
    │   │   ├── Calculatrice.java      # Logique métier
    │   │   ├── Operation.java         # Modèle de réponse JSON
    │   │   ├── CalculRest.java        # Ressource REST
    │   │   └── RestApplication.java   # Configuration JAX-RS
    │   └── webapp/WEB-INF/web.xml
    └── test/java/tn/fss/calculatrice/
        └── CalculatriceTest.java      # Tests unitaires
```

## Ouverture et compilation dans IntelliJ IDEA

1. Sélectionner **File → Open**, puis le dossier `tp3-calculatrice` contenant `pom.xml`.
2. Accepter l'importation Maven et attendre la synchronisation des dépendances. Si nécessaire, faire un clic droit sur `pom.xml` et sélectionner **Add as Maven Project**.
3. Dans **File → Project Structure → Project**, sélectionner un SDK JDK 11 ou 17. Ajouter le dossier du JDK s'il n'apparaît pas.
4. Dans la fenêtre **Maven**, ouvrir **Lifecycle** et exécuter `clean`, puis `package`.
5. Vérifier le message `BUILD SUCCESS`. Les tests unitaires sont exécutés et le fichier `target/calculatrice-rest.war` est généré.

Le Maven intégré à IntelliJ suffit. Pour utiliser un Maven installé séparément, sélectionner son dossier racine dans **Settings → Build, Execution, Deployment → Build Tools → Maven → Maven home path**. Les intitulés peuvent varier selon la version d'IntelliJ.

En alternative, depuis un terminal où Maven est disponible :

```bash
mvn clean package
```

## Déploiement sur Tomcat sous Windows

1. Copier `target/calculatrice-rest.war` dans le dossier `webapps` de Tomcat. Le fichier `livrables/calculatrice-rest.war` fourni peut aussi être utilisé.
2. Démarrer le serveur avec `bin\startup.bat`. Pour afficher les erreurs de démarrage, exécuter `bin\catalina.bat run` dans une invite de commandes.
3. Attendre le déploiement, puis ouvrir :

   ```text
   http://localhost:8080/calculatrice-rest/api/calcul/addition?a=5&b=3
   ```

4. Arrêter le serveur avec `bin\shutdown.bat` ou avec `Ctrl+C` si `catalina.bat run` est utilisé.

Après une modification du code, reconstruire le WAR, arrêter Tomcat, remplacer le WAR dans `webapps`, puis redémarrer le serveur.

## API REST

URL de base : `http://localhost:8080/calculatrice-rest/api/calcul`.

| Méthode | Chemin et exemple         | Résultat |
| ------- | ------------------------- | -------: |
| GET     | `/addition?a=5&b=3`       |        8 |
| GET     | `/soustraction?a=5&b=3`   |        2 |
| GET     | `/multiplication?a=5&b=3` |       15 |
| GET     | `/division?a=5&b=2`       |      2.5 |

Exemple de réponse pour l'addition :

```json
{
  "operation": "addition",
  "operande1": 5.0,
  "operande2": 3.0,
  "resultat": 8.0
}
```

Les paramètres `a` et `b` sont obligatoires et doivent être des nombres finis. Une valeur absente ou invalide, un résultat non fini ou une division par zéro renvoie **HTTP 400** avec un message JSON dans le champ `erreur`. Les décimales utilisent un point.

## Tests avec Postman

Dans une requête HTTP, choisir `GET`, saisir une URL du tableau et cliquer sur **Send**. Une réponse valide retourne **200 OK** et le résultat en JSON. Les quatre opérations utilisent chacune une requête GET distincte.

La collection `Calculatrice.postman_collection.json` est fournie au format Postman v2.1. Selon le mode et la version de Postman, elle peut être importée ou nécessiter une conversion ; les URL peuvent toujours être testées manuellement.

## Dépannage

- **Échec de compilation ou SDK introuvable :** vérifier le JDK dans la configuration du projet IntelliJ et recharger Maven.
- **Dépendances manquantes :** vérifier la connexion Internet et recharger le projet Maven.
- **Tomcat ne démarre pas :** exécuter `catalina.bat run` pour lire l'erreur ; vérifier le JDK et `JAVA_HOME`.
- **Port 8080 occupé :** libérer le port ou modifier le connecteur HTTP dans `conf/server.xml`, puis adapter les URL.
- **HTTP 404 :** vérifier le nom du WAR, son emplacement dans `webapps`, la fin du déploiement et les journaux Tomcat dans `logs`.
