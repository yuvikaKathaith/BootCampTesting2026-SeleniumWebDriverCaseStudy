package BrowserLaunch5_JavaScriptsAlerts;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
