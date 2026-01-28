package driver;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import config.ConfigReader;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>(); // To handling multiple threads list < string >

	public static WebDriver initDriver() throws IOException {
		String browser = ConfigReader.get("browser");

		if (browser.equalsIgnoreCase("chrome"))// true
		{

			ChromeOptions options = new ChromeOptions();
			boolean isHeadless = Boolean.parseBoolean(ConfigReader.get("headless"));
			if (isHeadless)// true or false
			{
				options.addArguments("--headless=new");
			}
			driver.set(new ChromeDriver(options));

		} else if (browser.equalsIgnoreCase("edge")) {

		}
		return getDriver();
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

}
