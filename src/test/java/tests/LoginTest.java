package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import config.ConfigReader;
import pages.LoginPage;
import utility.ExcelUtils;

@Listeners(listener.TestListener.class)

public class LoginTest extends BaseTest {

	LoginPage loginPage; // Reference

	SoftAssert soft;

	String dataFilePath = System.getProperty("user.dir") + "/src/test/testData/dataFile.xlsx";

	@Test(priority = 1, enabled = false)

	public void checkLoginPageTitle() {
		ExcelUtils.loadExcel(dataFilePath);

		loginPage = new LoginPage(driver); // object of login page

		String expectedTitle = ExcelUtils.getData("LoginCred", 1, 2);

		System.out.println("Expected Title : " + expectedTitle);

		String actualTitle = loginPage.getLoginPageTitle();
		System.out.println("Actual Title : " + actualTitle);

		Assert.assertEquals(actualTitle, expectedTitle);

	}

	@Test(priority = 2, enabled = false)
	public void checkValidLogin() throws InterruptedException, IOException {
		loginPage = new LoginPage(driver);

		boolean actualUserNameField = loginPage.isUserNameFieldIsDisplayed();

		System.out.println(actualUserNameField);

		Assert.assertTrue(actualUserNameField);

		boolean actualPasswordField = loginPage.isPasswordFieldIsDisplayed();

		Assert.assertTrue(actualPasswordField);

		boolean actualLoginBtnField = loginPage.isPasswordFieldIsDisplayed();

		Assert.assertTrue(actualLoginBtnField);
		loginPage.Login(ConfigReader.get("userId"), ConfigReader.get("password"));

	}

	@Test(priority = 3, enabled = true)
	public void checkValidLoginWithSoftAssert() throws InterruptedException, IOException {
		soft = new SoftAssert();
		loginPage = new LoginPage(driver);
		boolean actualUsernameField = loginPage.isUserNameFieldIsDisplayed();
		soft.assertTrue(actualUsernameField);
		System.out.println("actualUsernameField " + actualUsernameField);

		boolean actualPasswordField = loginPage.isPasswordFieldIsDisplayed();
		soft.assertFalse(actualPasswordField);
		System.out.println("actualPasswordField " + actualPasswordField);

		boolean actualloginBtnField = loginPage.isLoginBtnIsDisplayed();
		soft.assertTrue(actualloginBtnField);
		System.out.println("actualloginBtnField " + actualloginBtnField);

		loginPage.Login(ConfigReader.get("userId"), ConfigReader.get("password"));

		soft.assertAll("Assertion execute");

	}

	@DataProvider
	public Object[][] getDataForInvalidLogin() {
		ExcelUtils.loadExcel(dataFilePath);
		return ExcelUtils.getSheetData("DataDriven");
	}

	@Test(priority = 4, enabled = false, dataProvider = "getDataForInvalidLogin")
	public void checkInvalidLoginWithMultiSets(String username, String pass) throws InterruptedException {

		ExcelUtils.loadExcel(dataFilePath);
		loginPage = new LoginPage(driver);
		loginPage.Login(username, pass);

	}

}
