package testngdependencies;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Re {
	
	ChromeDriver driver;

	@Test (priority=0, description = "Visiting", groups = "l")
	public void vs() {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com/");
		
	}
	@Test(priority=1, description = "Maximizing", groups = "l")
	public void max()
	{
		driver.manage().window().maximize();
	}
	@Test(priority=3, description = "clicking", dependsOnGroups = "l")
	public void clicking()
	{
		driver.findElementByLinkText("Help").click();
	}
	@Test (priority=4, description = "Closing", dependsOnGroups = "l", timeOut = 3000)
	public void closing()
	{
		driver.quit();
	}
}

