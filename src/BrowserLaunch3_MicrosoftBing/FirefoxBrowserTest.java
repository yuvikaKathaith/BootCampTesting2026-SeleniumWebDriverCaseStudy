package BrowserLaunch3_MicrosoftBing;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
        driver.get("http://www.bing.com\\r\\n");
        driver.manage().window().maximize();
        driver.quit();
	}

}
