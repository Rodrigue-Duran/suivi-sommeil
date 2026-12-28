# Choix techniques

## Session plutôt que JWT pour la connexion (28 décembre 2026)

**Besoin :** reconnaître l'utilisateur connecté d'une requête à l'autre.

**Choix :** une session côté serveur, avec un cookie.

**Pourquoi :**
- L'application est un site web avec un seul serveur.
- La déconnexion est immédiate : le serveur supprime la session.
- Spring Security gère les sessions.

**Inconvénient accepté :** les sessions sont gardées en mémoire, donc il faut se reconnecter après un redémarrage du serveur.

**Autre solution étudiée :** le JWT, utile avec plusieurs serveurs, mais difficile à annuler avant sa date de fin.