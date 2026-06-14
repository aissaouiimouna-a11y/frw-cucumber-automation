
Feature: je renseigne les champs vides du menu Register 
En tant que utilisateur je veux enregistrer mes coordonnees sur le site Mercury

@inscription

Scenario: je remplie le formulaire d'inscription 
Given je me connecte sur l application Mercury
When je clique sur le menu REGISTER
And je remplie le champs "First Name"
And je remplie le champs "Last Name"
And je remplie le champs "Phone"
And je remplie le champs "Email"
And je remplie le champs "Adresse"
And je remplie le champs "City"
And je remplie le champs "State/province"
And je remplie le champs "Postal Code"
And je remplie le champs "Country"
And je remplie le champs "User Name"
And je remplie le champs "Password
And je remplie le champs "Confirm Password"
And je clique sur le bouton Envoyer
Then je me redirige vers la page de connexion