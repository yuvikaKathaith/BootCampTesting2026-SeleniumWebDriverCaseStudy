package BrowserLaunch7_ProductStore;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.demoblaze.com/index.html\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
