package BrowserLaunch6_OnlyTesting;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html\r\n");
		driver.manage().window().maximize();
		driver.quit();
	}

}
