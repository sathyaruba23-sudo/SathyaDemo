package p1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class C1 {
	
	@Test(groups="one")
	
	public void t1() {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.letskodeit.com/practice");
		
		WebElement e = driver.findElementById("carselect");
		Select s = new Select(e);
		
		//s.selectByIndex(1);
		//s.selectByValue("benz");
		s.selectByVisibleText("Benz");
	}
	

}
