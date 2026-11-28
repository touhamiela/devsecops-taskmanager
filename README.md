# TaskManager - DevSecOps

Application REST de gestion des tâches avec Spring Boot 3.5.7 et Java 21.

## Technologies
- Java 21
- Spring Boot
- Maven
- H2 Database
- JUnit 5 et Mockito

## Fonctionnalités
- Ajouter une tâche
- Afficher les tâches
- Consulter une tâche par ID
- Modifier une tâche
- Supprimer une tâche
- Validation et gestion des exceptions

## Lancer les tests
```powershell
.\mvnw.cmd clean test
```

## Lancer l'application
```powershell
.\mvnw.cmd spring-boot:run
```

## API
Base URL : http://localhost:8088/api/tasks

## H2
Console : http://localhost:8088/h2-console
JDBC URL : jdbc:h2:mem:taskdb
Utilisateur : sa
