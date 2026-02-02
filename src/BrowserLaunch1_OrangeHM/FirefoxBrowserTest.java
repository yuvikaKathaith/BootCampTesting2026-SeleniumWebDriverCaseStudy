package BrowserLaunch1_OrangeHM;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {
		
		FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/\r\n");
        driver.manage().window().maximize();
        driver.quit();

	}

}
