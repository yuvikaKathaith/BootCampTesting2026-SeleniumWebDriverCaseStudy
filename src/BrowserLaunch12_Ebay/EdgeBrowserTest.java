package BrowserLaunch12_Ebay;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowserTest {

	public static void main(String[] args) {

		EdgeDriver driver = new EdgeDriver();
		driver.get("http://www.half.ebay.com\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
