package testngassertion;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class T1 {
	/*assertion: technique where we will be comparing actual result with obtained result
	 * 
	 * hard asserts:
	 *       provided by Assert class
	 *       static in nature
	 *       if assertion fails, it wont proceed further
	 *       
	 * soft asserts
	 *     provided by SoftAssert builtin class
	 *     nonstatic in nature
	 *     even if assertion fails, it will proceed further
	 *     know the actual result -> invoke assertAll
	 * 
	 * assertEquals(actual, expected)
	 * assertNotEquals(actual, expected)
	 * assertTrue(condition)
	 * assertFalse(condition)* 
	 * */
	
	@Test
	
	public void hard()
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		//Assert.assertEquals(driver.getTitle(), "Google");
		//Assert.assertNotEquals(driver.getTitle(), "Google");
		WebElement ele = driver.findElementByLinkText("Gmail");
		Assert.assertTrue(ele.isDisplayed());
		Assert.assertFalse(ele.isSelected());
		driver.quit();
		
		
		
	}

}
