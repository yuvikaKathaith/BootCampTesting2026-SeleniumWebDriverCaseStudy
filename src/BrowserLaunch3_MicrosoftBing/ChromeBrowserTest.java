package BrowserLaunch3_MicrosoftBing;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.bing.com\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
