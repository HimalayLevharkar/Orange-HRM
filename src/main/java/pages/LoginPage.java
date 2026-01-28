package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.google.common.annotations.VisibleForTesting;

import utility.SeleniumUtils;

public class LoginPage {

	private WebDriver driver;

	// Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);
	}

	// Locators

	@FindBy(xpath = "//input[@name='username']")
	private WebElement username;

	@FindBy(xpath = "//input[@name='password']")
	private WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginBtn;

	// Actions

	public void inputUserName(String name) {

		SeleniumUtils.sendKeys(driver, username, name);
	}

	public void inputUserPassword(String pass) {

		SeleniumUtils.sendKeys(driver, password, pass);
	}

	public void clickToLoginBtn() {

		SeleniumUtils.click(driver, loginBtn);
	}

	public boolean isUserNameFieldIsDisplayed() {
		return SeleniumUtils.seleniumIdDisplayed(driver, username);
	}

	public boolean isPasswordFieldIsDisplayed() {
		return SeleniumUtils.seleniumIdDisplayed(driver, password);
	}

	public boolean isLoginBtnIsDisplayed() {
		return SeleniumUtils.seleniumIdDisplayed(driver, loginBtn);
	}

	
	public String getLoginPageTitle() {
		return driver.getTitle();
	}



	public void Login(String name, String pass) throws InterruptedException {
		inputUserName(name);
		Thread.sleep(4000);
		inputUserPassword(pass);
		Thread.sleep(4000);
		clickToLoginBtn();
	}

	public void invalidLogin(String name, String pass) {
		inputUserName(name);

		inputUserPassword(pass);

		clickToLoginBtn();
	}

}
