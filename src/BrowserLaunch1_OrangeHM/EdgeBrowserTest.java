package BrowserLaunch1_OrangeHM;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowserTest {

	public static void main(String[] args) {
		
		EdgeDriver driver = new EdgeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/\r\n");
        driver.manage().window().maximize();
        driver.quit();
	}

}
