# Architecture

```mermaid
flowchart TD
    N["Navigateur<br/>(React, à venir)"] -->|"requête + cookie"| T["Tomcat<br/>reçoit les requêtes"]
    T --> V["Vigile<br/>SecuriteConfig"]
    V -->|"pas connecté : 401"| N
    V -->|"accepté"| C["Controllers<br/>reçoivent les données"]
    C --> S["Services<br/>appliquent les règles"]
    S --> R["Repositories<br/>parlent à la base"]
    R --> B[("PostgreSQL")]
    V -.->|"lit la fiche"| SE[("Sessions<br/>en mémoire")]
    C -.->|"range la fiche à la connexion"| SE
    S -.->|"règle non respectée"| G["GestionErreurs<br/>choisit le code d'erreur"]
    G -->|"400, 401 ou 409"| N
```

- **Flèches pleines** : le chemin d'une requête.
- **Flèches pointillées** : l'utilisation de la session, et les erreurs.