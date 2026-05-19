package p2;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class C3 {

@Test(groups="two")
	
	public void t3() 
{
	System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.mycontactform.com/");
	WebElement ele = driver.findElementByClassName("btn_log");
	Actions ac = new Actions(driver);
	//ac.click(ele).build().perform();
	//ac.doubleClick(ele).build().perform();
	//ac.contextClick(ele).build().perform();
	//ac.moveToElement(ele).build().perform();
	//Thread.sleep(3000);
	//ac.release(ele).release().perform();
	ac.moveToElement(ele).click().build().perform();
	}
}
