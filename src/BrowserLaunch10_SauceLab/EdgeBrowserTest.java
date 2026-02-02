package BrowserLaunch10_SauceLab;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeDriver driver = new EdgeDriver();
        driver.get("https://accounts.saucelabs.com/am/XUI/#login/\\r\\n");
        driver.manage().window().maximize();
        driver.quit();
	}

}
