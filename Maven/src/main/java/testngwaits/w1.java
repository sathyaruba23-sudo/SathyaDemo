package testngwaits;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class w1 {
	
	/*waits
		 * 
		 * conditional waits     : explicit wait
		 * unconditional waits   : implicit wait
		 * 
		 * implicit wait: once it is declared all the codw
		 *          which is present after it will take the time limit
		 *          
		 *code is correct: if the code is correct, if it executes withi time limit
		 *                 it will proceed further, it wont wait for the completion of time limit
		 *                 
		 *code is wrong: it will wait for the completion of time limit,'then
		 *                 it throws error
		 * 
		 * * */
	
	@Test
	public void impc() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		System.out.println(driver.getTitle());//5
		driver.navigate().refresh();//t
		driver.findElementByLinkText("Imahgecc");//5
		driver.quit();//5
	}

}
