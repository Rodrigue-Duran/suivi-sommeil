\# Modèle de données



```mermaid

erDiagram

&#x20;   UTILISATEUR ||--o{ NUIT : enregistre

&#x20;   UTILISATEUR {

&#x20;       bigint id PK

&#x20;       string pseudo

&#x20;       date date\_naissance

&#x20;       string mot\_de\_passe\_hache

&#x20;   }

&#x20;   NUIT {

&#x20;       bigint id PK

&#x20;       bigint id\_user FK

&#x20;       timestamp coucher

&#x20;       timestamp lever

&#x20;   }

```

