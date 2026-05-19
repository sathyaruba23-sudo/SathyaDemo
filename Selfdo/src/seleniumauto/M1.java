package seleniumauto;

import org.openqa.selenium.chrome.ChromeDriver;

public class M1 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		
		driver.findElementByCssSelector("input[placeholder='First Name']").sendKeys("sathya");
		driver.findElementByCssSelector("input[placeholder='Last Name']").sendKeys("Ruba");
		driver.findElementByXPath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea").sendKeys("Muthoot finance back side, erode");
		//driver.findElementByCssSelector("input[ng-model='Adress']").sendKeys("erode");
		driver.findElementByCssSelector("#eid > input").sendKeys("sathyarub");
		//driver.findElementByCssSelector("input[type='tel']").sendKeys("900");
		driver.findElementByXPath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input").sendKeys("900");
		
		driver.findElementByCssSelector("input[value='FeMale']").click();
		//driver.findElementById("checkbox1").click();
		/*
		WebElement e = driver.findElementById("Skills");
		Select s = new Select(e);
		//s.selectByValue("APIs");
		s.selectByVisibleText("C");
		*/
		driver.findElementById("firstpassword").sendKeys("kjgo");
		driver.findElementByCssSelector("input#second[assword").sendKeys("kjgo");
		
		
		
		
		
	}

}
