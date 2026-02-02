package BrowserLaunch11_TestLogin;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {

		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/\r\n");
		driver.manage().window().maximize();
		driver.quit();

	}

}
