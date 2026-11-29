# TP 5 – Activité 5-1 : Service de conversion de devise (Java RMI)

**Matière :** Développement d'applications réparties – LSI 3 – FSS (2026-2027)
**Auteur :** Ghlissi Samar

## Architecture
- `RMIConversion_Server`
  - `rmiService.IConversion` : interface distante (`double convertirMontant(double mt) throws RemoteException`)
  - `rmiService.ConversionImpl` : implémentation (taux fixe 1 EUR = 3,4 TND), hérite de `UnicastRemoteObject`
  - `rmiServer.ConversionServer` : active le RMIRegistry (port 1099), crée l'objet et le publie sous le nom `ConversionService`
- `RMIConversion_Client`
  - `conversionClient.jar` (contient uniquement `IConversion`) ajouté au Classpath
  - `rmiClient.ConversionClient` : recherche l'objet dans l'annuaire et invoque `convertirMontant(500)`

## Exécution
1. Lancer `ConversionServer` (Run As > Java Application).
2. Lancer `ConversionClient`.

Résultat attendu : `500 EUR = 1700.0 TND`

## Captures d'écran

– Exécution : serveur puis client**
![Serveur lancé](images/capture_serveur_run.png)
![Client](images/capture_client_run.png)

## Synthèse
- RMI permet d'invoquer une méthode sur un objet situé dans une autre JVM comme s'il était local.
- Cycle de vie du service : **définition** de l'interface distante (`extends Remote`, méthodes avec `RemoteException`), **implémentation** (`UnicastRemoteObject`), **enregistrement** dans le RMIRegistry (`rebind`), **invocation** côté client via `lookup`, qui renvoie un stub (proxy).
- Le client n'a besoin que de l'interface (d'où le jar) : il ne connaît pas l'implémentation.
- Le serveur doit être lancé avant le client, et le port 1099 doit être libre.
