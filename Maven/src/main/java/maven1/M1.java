package maven1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M1 {
	public static void main(String[] args) {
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
