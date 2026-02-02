package BrowserLaunch11_TestLogin;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/\r\n");
		driver.manage().window().maximize();
		driver.quit();

	}

}
