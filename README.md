# Gestion des notes

Application web de gestion et de calcul de notes développée avec **Spring Boot**, **Spring MVC**, **JSP** et **PostgreSQL**.

## Fonctionnalités

- affichage des notes finales des candidats ;
- gestion des matières ;
- gestion des opérateurs de comparaison (`<`, `>`, `<=`, `>=`, `=`) ;
- gestion des résolutions ;
- gestion des paramètres de calcul par matière ;
- calcul automatique de la note finale à partir des notes enregistrées.

## Lancer le projet

Créer une base PostgreSQL nommée `note`.
Adapter si nécessaire les informations de connexion dans :

```text
src/main/resources/application.properties
```

Avec Maven Wrapper :

```bash
./mvnw clean compile
./mvnw spring-boot:run
```

Sous Windows :

```bash
mvnw.cmd clean compile
mvnw.cmd spring-boot:run
```

L'application sera ensuite accessible sur :

```text
http://localhost:8080
```

### Fonctionnement général

1. récupérer toutes les notes d'un candidat pour une matière ;
2. si aucune note n'existe, retourner `0.0` ;
3. récupérer le paramètre associé à la matière ;
4. si aucun paramètre n'existe, retourner la moyenne ;
5. calculer l'écart entre la plus grande et la plus petite note ;
6. comparer cet écart au seuil selon l'opérateur ;
7. appliquer la résolution définie :
   - **plus petit** → retourne la note minimale ;
   - **plus grand** → retourne la note maximale ;
   - **moyenne** → retourne la moyenne.
