package p1;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class C2 {
	
@Test(groups="one")
	
	public void t2() 
{
	
	System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.google.com");
	
	Set<Cookie> c = driver.manage().getCookies();
	System.out.println("Number of cookies before deletion " + c.size());
	
	driver.manage().deleteAllCookies();
	
	Set<Cookie> c1 = driver.manage().getCookies();
	System.out.println("Number of cookies after deletion " + c1.size());
	
	driver.quit();

}

}
