package testngwaits;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/*create an object for webdriver wait class
 * pass driver instance and time limit as input
 * call condition
 * 
 * */

public class W2 {
	
@Test

public void impc() {
	
	System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.google.com");
	
	WebDriverWait w = new WebDriverWait(driver,5);
	//w.until(ExpectedConditions.titleIs("Google"));
	//w.until(ExpectedConditions.titleContains("oo"));
	//w.until(ExpectedConditions.alertIsPresent());
	//w.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Images")));
	//w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.tagName("img")));
	
	w.until(ExpectedConditions.elementToBeClickable(By.linkText("Gmail")));
	
	
	driver.quit();
	
	
	
	
	
}

}
