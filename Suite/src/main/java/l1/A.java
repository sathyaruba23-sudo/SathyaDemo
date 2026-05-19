package l1;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class A {
	static Logger log= LogManager.getLogger(A.class);
	@Test(groups="one")
	public void t1() throws InterruptedException
	{System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
		log.info("visiting website");
		driver.get("https://www.letskodeit.com/practice");
		WebElement e = driver.findElementById("multiple-select-example");
		log.info("finding dropdown");
		Select s= new Select(e);
		log.info("selecting option");
		s.selectByIndex(0);
		s.selectByValue("orange");
		s.selectByVisibleText("Peach");
		log.info("deselecting");
		Thread.sleep(3000);
		s.deselectByIndex(2);
		log.info("closing");
		driver.quit();
	}

}
