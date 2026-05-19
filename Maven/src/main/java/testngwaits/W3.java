package testngwaits;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

import okio.Timeout;

public class W3 {
	
@Test

public void impc() {
	
	System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.google.com");
	
	FluentWait w = new FluentWait(driver);
	w.withTimeout(6000, TimeUnit.MILLISECONDS);
	w.pollingEvery(3000, TimeUnit.MILLISECONDS);
	
	w.until(ExpectedConditions.alertIsPresent());
	
	driver.quit();
	
	
}



}
