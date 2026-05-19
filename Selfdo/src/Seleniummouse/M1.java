package Seleniummouse;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M1 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		
		driver.switchTo().frame(0);
		Actions ac = new Actions(driver);
		WebElement e = driver.findElementByClassName("datepicker");
		ac.dragAndDropBy(e, 40, 0).build().perform();
		
		//driver.findElementByClassName("ui-datepicker-next ui-corner-all ui-state-hover ui-datepicker-next-hover");
		//driver.findElementByCssSelector("input[title^='next']");
		driver.findElementByCssSelector("#ui-datepicker-div > div > a.ui-datepicker-next.ui-corner-all > span").click();
		
		
	}

}
