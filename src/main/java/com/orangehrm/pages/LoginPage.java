package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {
	private ActionDriver actionDriver;
	
	//define locators using By Class
	private By userNamefield = By.name("username");
	private By passwordField = By.cssSelector("input[type='password']");
	private By loginButton = By.xpath("//button[normalize-space()='Login']");
	private By errorMessage = By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
	
	public LoginPage(WebDriver driver) {
		this.actionDriver =  BaseClass.getActionDriver();
	}
	
	//Method to perform Login
	public void login(String userName, String password) {
		actionDriver.enterText(userNamefield,userName);
		actionDriver.enterText(passwordField,password);
		actionDriver.click(loginButton);
	}
	
	//Method to check if error message is displayed.
	public boolean isErrorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}
	
	//Method to get ErrorMessage.
	public String getErrorMessageText() {
		return actionDriver.getText(errorMessage);
	}
	
	//Verify if error message is displayed correct or not.
	public boolean verifyErrorMessage(String expectedError) {
		return actionDriver.compareText(errorMessage, expectedError);
	}
}
