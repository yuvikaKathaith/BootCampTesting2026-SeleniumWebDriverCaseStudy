package BrowserLaunch11_TestLogin;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowserTest {

	public static void main(String[] args) {

		EdgeDriver driver = new EdgeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
