# API

| Demande | Méthode | Adresse |
|---|---|---|
| Créer un compte | POST | `/api/utilisateurs` |
| Se connecter | POST | `/api/connexion` |
| Se déconnecter | DELETE | `DELETE /api/connexion` |
| Enregistrer une nuit | POST | `/api/nuits` |
| Voir ses nuits sur une période | GET | `/api/nuits?debut=...&fin=...` |
| Corriger une nuit | PUT | `/api/nuits/{id}` |
| Supprimer une nuit | DELETE | `/api/nuits/{id}` |
| Voir ses statistiques | GET | `/api/statistiques?debut=...&fin=...` |

Cette liste est le plan de l'API, encore en cours de développement.
