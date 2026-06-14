package com.e2etests.automation.stepdefinitions;

import org.openqa.selenium.WebDriver;

import com.e2etests.automation.page_objects.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.assertEquals; 

public class LoginStepDefinitions {

	public WebDriver driver;

	private LoginPage loginPage ;

	public LoginStepDefinitions() {
		this.loginPage = new LoginPage();
		
		
	}

	@Given("je me connecte sur l application Mercury")

	public void jeMeConnecteSurLApplicationMercury() {
		loginPage.goToUrl();
	}

	@When("je saisie le username {string}")
	public void jeSaisieLeUsername(String name) {
		loginPage.fillUserName(name);
	}

	@When("je saisie le mot de passe{string}")
	public void jeSaisieLeMotDePasseTest(String passwordtxt) {
		loginPage.fillPassword(passwordtxt);

	}

	@When("je clique sur le bouton submit")
	public void jeCliqueSurLeBoutonSubmit() {
		loginPage.clicKBtnSubmit();

	}

	@Then("je me redirige vers la page Home {string}")
	public void jeMeRedirigeVersLaPageHome(String text) {
		String message = LoginPage.WelcomeMsg.getText();
		assertEquals(message, text);	
		

	}

}
