package BrowserLaunch1_OrangeHM;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/\r\n");
		driver.manage().window().maximize();
		driver.quit();

	}

}
