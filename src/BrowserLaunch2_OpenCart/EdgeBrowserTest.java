package BrowserLaunch2_OpenCart;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeDriver driver = new EdgeDriver();
        driver.get("https://demo.opencart.com/\r\n");
        driver.manage().window().maximize();
        driver.quit();
	}

}
