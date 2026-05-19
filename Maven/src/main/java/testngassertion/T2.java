package testngassertion;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class T2 {
	
	@Test
	
	public void Soft()
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		SoftAssert s = new SoftAssert();
		s.assertEquals(driver.getTitle(), "gooooooogle");
		s.assertNotEquals(driver.getTitle(), "Google");
		WebElement ele = driver.findElementByLinkText("Gmail");
		s.assertTrue(ele.isDisplayed());
		s.assertFalse(ele.isSelected());
		driver.quit();
		s.assertAll();
	}

}
