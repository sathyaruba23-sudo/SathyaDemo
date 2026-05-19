package testngannotations;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(testnglistener.TL1.class)

public class T1 {
	
	ChromeDriver driver;

	@BeforeTest
	public void bt()
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com/");
	}
	@AfterTest
	public void at()
	{
		driver.quit();
	}
	@BeforeClass
	public void bc()
	{
		driver.manage().window().maximize();
	}
	@AfterClass
	public void ac()
	{
		System.out.println(driver.getCurrentUrl());
	}
	@BeforeMethod
	public void bm()
	{
		driver.navigate().refresh();
	}
	@AfterMethod
	public void am()
	{
		driver.manage().deleteAllCookies();
	}
	@Test
	public void t1()
	{
		System.out.println(driver.getTitle());
	}
	
	@Test
	public void t2() throws IOException
	{
		driver.findElementByLinkText("Help").click();
		
		File f = driver.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(f, new File("First.png"));
	}
	
}
