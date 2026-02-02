package BrowserLaunch6_OnlyTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
