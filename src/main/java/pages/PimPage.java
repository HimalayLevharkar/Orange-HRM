package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.SeleniumUtils;

public class PimPage {

	private WebDriver driver;

	// Constructor

	public PimPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Locators

	@FindBy(xpath = "//span[text()='Configuration ']")
	private WebElement configurationMenu;

	@FindBy(xpath = "//a[normalize-space()='Employee List']")
	private WebElement employeeListTab;

	// Actions

	public boolean visibilityOfConfigurationMenu() {
		return SeleniumUtils.seleniumIdDisplayed(driver, configurationMenu);
	}

	public boolean visibilityOfEmployeeListTab() {
		return SeleniumUtils.seleniumIdDisplayed(driver, employeeListTab);
	}

}
