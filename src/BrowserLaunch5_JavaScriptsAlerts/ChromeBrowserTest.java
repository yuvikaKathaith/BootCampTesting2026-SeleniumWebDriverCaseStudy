package BrowserLaunch5_JavaScriptsAlerts;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
