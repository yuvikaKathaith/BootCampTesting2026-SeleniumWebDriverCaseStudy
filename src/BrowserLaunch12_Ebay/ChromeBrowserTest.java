package BrowserLaunch12_Ebay;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.half.ebay.com\r\n");
		driver.manage().window().maximize();
		driver.quit();

	}

}
