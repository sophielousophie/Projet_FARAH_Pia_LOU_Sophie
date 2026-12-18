# Projet_FARAH_Pia_LOU_Sophie

Fonctionnalités:

Enregistrer un nouveau client.
Consulter un client et afficher la liste des clients.
Modifier les informations d'un client.
Créer un compte courant ou un compte épargne.
Consulter un compte et afficher les comptes d'un client.
Vérifier un virement avant de l'effectuer.
Effectuer un virement entre deux comptes en mettant à jour leurs soldes.


Difficultés rencontrées:

Nous avons rencontré des difficultés avec la configuration de Maven et MapStruct, notamment pour la conversion automatique entre les entités et les DTO. Nous avons également dû gérer les validations des données, les erreurs lorsqu'un client ou un compte n'existe pas, ainsi que la vérification du solde disponible lors d'un virement.

Notre expérience:
C'était très dense, nous n'avons pas réussi à tout finir, les actions sur les clients ont presque étaient tout fini, juste la suppression que nous n'avons pas faite.
On a généré surtout lorsque nous avions rencontré des erreurs, pour l'audit, que nous n'avons pas fini. Dans le service, nous nous sommes aidé de l'IA pour générer la logique dans service.

Tester l'API avec cURL:

L'application doit être démarrée sur http://localhost:8080.

Clients:

GET /api/clients : lister les clients.

GET /api/clients/1 : consulter un client.

POST /api/clients : enregistrer un client.

PUT /api/clients/1 : modifier un client.

Comptes:

POST /api/comptes/courant : créer un compte courant.

POST /api/comptes/epargne : créer un compte épargne.

GET /api/comptes/{numero} : consulter un compte.

GET /api/clients/1/comptes : consulter les comptes d'un client.

Virements:

POST /api/virements/verifier : vérifier si un virement est autorisé.

POST /api/virements : effectuer un virement.
