package BrowserLaunch2_OpenCart;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
