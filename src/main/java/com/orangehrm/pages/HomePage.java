package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {
	private ActionDriver actionDriver;
	//define locator using class
	private By adminTab = By.xpath("//span[normalize-space()='Admin']");
	private By userIdButton = By.xpath("//p[@class='oxd-userdropdown-name']");
	private By logoutButton = By.xpath("//a[normalize-space()='Logout']");
	private By orangeHRMlogo = By.xpath("//img[@alt='client brand banner']");

	
	/*public HomePage(WebDriver driver) {
		this.actionDriver=new ActionDriver(driver);
	}*/
	
	public HomePage(WebDriver driver) {
		this.actionDriver =  BaseClass.getActionDriver();
	}
	
	//Method to verify if admin tab is visible.
	public boolean isAdminTabIsVisible() {
		return actionDriver.isDisplayed(adminTab);
	}
	
	//method to verify orangeHRMLogo
	public boolean verifyOrangeHRMLogo(){
		return actionDriver.isDisplayed(orangeHRMlogo);
	}
	
	public void logout() {
		actionDriver.click(userIdButton);
		actionDriver.click(logoutButton);
	}
}
