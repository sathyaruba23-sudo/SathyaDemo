package seleniumlocators;

import org.openqa.selenium.chrome.ChromeDriver;

public class L1 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(5000);
	driver.findElementByCssSelector("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div:nth-child(2) > div > div:nth-child(2) > input").sendKeys("Admin");
	//driver.findElementByCssSelector("#type").sendKeys("admin123");
	driver.findElementByCssSelector("input[type='password']").sendKeys("Sathya");
	
}
}
