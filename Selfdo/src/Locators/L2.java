package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class L2 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/?zx=1776996536955");
		
		driver.findElementByName("q").sendKeys("hi");
	}

}
