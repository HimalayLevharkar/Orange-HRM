package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.ConfigReader;
import driver.DriverFactory;
import utility.SeleniumUtils;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void setUP() throws IOException {
		ConfigReader.loadConfig();
		driver = DriverFactory.initDriver(); // WebDriver driver= new ChromeDriver();

		SeleniumUtils.deleteAllCookies(driver);
		driver.get(ConfigReader.get("baseUrl"));

		SeleniumUtils.maximizeWindow(driver);

		SeleniumUtils.pageLoadTimeout(driver);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
