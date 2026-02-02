package BrowserLaunch7_ProductStore;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
