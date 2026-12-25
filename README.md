# TP 31 — Microservices Spring Boot avec RabbitMQ

Deux mini-projets : JSON (8123 → exchange topic → 8223) et utilisateurs (8081 → exchange direct → consumer 8080 → MySQL).

Champs supplémentaires : sender, subject, priority pour les messages ; email, filiere, niveau pour les utilisateurs. messageId et messageDate sont générés côté serveur.

Java 17+, Maven, RabbitMQ et MySQL sont nécessaires.

## Captures

![](docs/screenshots/1.png)

![](docs/screenshots/2.png)

![](docs/screenshots/3.png)
