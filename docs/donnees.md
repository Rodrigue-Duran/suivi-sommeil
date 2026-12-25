# Modèle de données

```mermaid
erDiagram
    UTILISATEUR ||--o{ NUIT : enregistre
    UTILISATEUR {
        bigint id PK
        string pseudo
        date date_naissance
        string mot_de_passe_hache
    }
    NUIT {
        bigint id PK
        bigint id_user FK
        timestamp coucher
        timestamp lever
    }
```
