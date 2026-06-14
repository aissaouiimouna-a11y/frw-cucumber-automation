package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class RegisterPage {

	/** @FindBy **/

	@FindBy(how = How.NAME, using = "firstName")
	public static WebElement firstName;

	@FindBy(how = How.NAME, using = "lastName")
	public static WebElement lastName;

	@FindBy(how = How.NAME, using = "phone")
	public static WebElement Phone;

	@FindBy(how = How.ID,using = "userName")
	public static WebElement email;

	@FindBy(how = How.NAME = "address1")
	public static WebElement Adresse;

}
