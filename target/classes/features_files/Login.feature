
Feature: je verifie la page de connexion
En tant que utilisateur je souhaite m authentifier au site Mercury
@connexion
Scenario: je verifie la page de connexion
Given je me connecte sur l application Mercury
When je saisie le username "Test"
And je saisie le mot de passe"Test"
And je clique sur le bouton submit
Then  je me redirige vers la page Home "Login Successfully"

 