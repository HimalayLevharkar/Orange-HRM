package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.SeleniumUtils;

public class LeavePage {
	private WebDriver driver;

	// Constructor

	public LeavePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// Locators

		@FindBy(xpath = "//a[normalize-space()='Apply']']")
		private WebElement applyTab;

		@FindBy(xpath = "//a[normalize-space()='My Leave']")
		private WebElement myLeaveTab;

		
		
		// Actions

		public boolean visibilityOfApplyTab() {
			return SeleniumUtils.seleniumIdDisplayed(driver, applyTab);
		}

		public boolean visibilityOfMyLeaveTab() {
			return SeleniumUtils.seleniumIdDisplayed(driver, myLeaveTab);
		}

}
