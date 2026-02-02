package BrowserLaunch10_SauceLab;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://accounts.saucelabs.com/am/XUI/#login/\r\n");
        driver.manage().window().maximize();
        driver.quit();
	}

}
