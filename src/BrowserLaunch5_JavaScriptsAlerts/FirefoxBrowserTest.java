package BrowserLaunch5_JavaScriptsAlerts;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
