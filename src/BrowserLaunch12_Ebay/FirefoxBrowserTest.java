package BrowserLaunch12_Ebay;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {

		FirefoxDriver driver = new FirefoxDriver();
		driver.get("http://www.half.ebay.com\r\n");
		driver.manage().window().maximize();
		driver.quit();

	}

}
