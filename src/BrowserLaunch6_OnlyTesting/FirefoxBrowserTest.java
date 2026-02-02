package BrowserLaunch6_OnlyTesting;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
