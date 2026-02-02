package BrowserLaunch10_SauceLab;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://accounts.saucelabs.com/am/XUI/#login/\r\n");
		driver.manage().window().maximize();
		driver.quit();

	}

}
