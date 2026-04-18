package com.orangehrm.actiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.LoggerManager;

public class ActionDriver {
	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger = LoggerManager.getLogger(ActionDriver.class);

	//method to initialize webDriver.
	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));

		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
		logger.info("WebDriver Instance is created");
	}

	// method to click an element
	public void click(By by) {
		try {
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
			logger.info("Clicked an element");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("Unable to click Element: " + e.getMessage());
		}
	}

	// Method to Enter text into an element
	public void enterText(By by, String value) {
		try {
			waitForElementToBeVisible(by);
			driver.findElement(by).clear();
			driver.findElement(by).sendKeys(value);
			logger.info("Entered text: "+ value);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("Unable to enter value: "+e.getMessage());
		}
	}

	// Method to get text from an input field
	public String getText(By by) {
		try {
			waitForElementToBeVisible(by);
			return driver.findElement(by).getText();
		} catch (Exception e) {
			logger.error("Unable to get text from an input field" + e.getMessage());
		}
		return "";
	}

	// Method to comapare values. --changed return type.

	public boolean compareText(By by, String expectedText) {
		try {
			waitForElementToBeVisible(by);
			String actualText = driver.findElement(by).getText();
			if (expectedText.equals(actualText)) {
				logger.info("Text are Matching:" + actualText + " equals " + expectedText);
				return true;
			} else {
				logger.info("Text are not Matching:" + actualText + " equals " + expectedText);
				return false;
			}
		} catch (Exception e) {
			logger.error("Unable to comapre text: " + e.getMessage());
		}
		return false;
	}

	// Method to check if an element is displayed
	public boolean isDisplayed(By by) {
		try {
			waitForElementToBeVisible(by);
			return driver.findElement(by).isDisplayed();
			
		} catch (Exception e) {
			logger.error("Element not displayed: " + e.getMessage());
			return false;
		}
	}

	// Scroll to an element
	public void scrollToElement(By by) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("argument[0],scrollIntoView(true)", element);
		} catch (Exception e) {
			logger.error("Unable to scroll/locate to the element: " + e.getMessage());
		}
	}

	// Wait for the page load
	public void waitForPageLoad(int timeOutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver)
					.executeScript("return document.readyState").equals("complete"));
			logger.info("page successfully loaded");
		} catch (Exception e) {
			logger.error("Page didnot load within: " + timeOutInSec + "seconds. Exception:" + e.getMessage());
		}

	}

	// wait for element to be clickable
	private void waitForElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			logger.error("Element is not clckable: " + e.getMessage());
		}
	}

	// Wait for element to be visible.
	private void waitForElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("Element is not visible: " + e.getMessage());
		}
	}
}
