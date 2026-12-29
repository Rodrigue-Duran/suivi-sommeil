# Journal d'apprentissage

## Erreurs rencontrées

### PostgreSQL refuse le mot de passe
- **Problème :** `password authentication failed` au démarrage.
- **Cause :** le mot de passe de `.env` avait changé, mais la base gardait l'ancien.
- **Solution :** remettre l'ancien mot de passe dans `.env`.

### Le test de connexion reçoit 202 au lieu de 200
- **Cause :** `HttpStatus.ACCEPTED` veut dire « reçu, traité plus tard ».
- **Solution :** renvoyer 200, le code par défaut.

### Un mot de passe de 40 « é » est refusé par BCrypt
- **Cause :** BCrypt compte des octets (72 au maximum), pas des caractères.
- **Solution :** une règle `@AssertTrue` dans `DonneesInscription`.

## Notions à retenir

### 401, 403 ou 404 ?
- **401 :** je ne sais pas qui tu es.
- **403 :** je sais qui tu es, mais tu n'as pas le droit.
- **404 :** cette adresse n'existe pas.

### Le chemin d'une requête
Filtres de sécurité → controller → service → repository → base.

### Un test qui s'appelle lui-même
- **Problème :** `contextLoads()` appelait `contextLoads()`, sans fin (`StackOverflowError`).
- **Solution :** laisser la méthode vide, `@SpringBootTest` vérifie déjà que l'appli démarre.

### La durée calculée trop tôt dans le constructeur de `Nuit`
- **Problème :** les champs `coucher` et `lever` étaient encore vides (`null`).
- **Solution :** faire le calcul avec les paramètres du constructeur.

### Un `catch` vide dans le controller
- **Problème :** l'erreur était cachée et la méthode ne renvoyait rien, donc le code ne compilait pas.
- **Solution :** laisser sortir l'exception, `GestionErreurs` s'en occupe.

### Un test avec plusieurs données fausses
- **Problème :** la date et le mot de passe étaient faux, donc on recevait deux messages.
- **Solution :** une seule chose fausse par test.

### Une date « future » qui ne le restera pas
- **Problème :** `2027-01-01` sera bientôt dans le passé, et le test échouerait tout seul.
- **Solution :** une date très lointaine, `2999-01-01`.

### Deux méthodes sur la même route
- **Problème :** `Ambiguous mapping` au démarrage.
- **Cause :** l'ancienne et la nouvelle méthode `seConnecter` avaient la même route.
- **Solution :** supprimer l'ancienne.

### Comment marche la session
1. Le mot de passe est vérifié.
2. Le serveur crée une session, ou reprend celle qui existe, et change son numéro.
3. On écrit sur une fiche qui est l'utilisateur.
4. On range la fiche dans la session.
5. Le navigateur reçoit le numéro dans un cookie et le renvoie à chaque requête.

Un cookie seul ne suffit pas : si la session est vide, la réponse est 401.