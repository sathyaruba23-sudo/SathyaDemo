package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class L1 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/?_rdr");
		
		driver.findElementByName("email").sendKeys("sathya");
		driver.findElementByName("pass").sendKeys("097");
		
		
	}

}
