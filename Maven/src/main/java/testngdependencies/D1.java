package testngdependencies;

import org.testng.annotations.Test;

public class D1 {
	
	@Test(priority=0)
	public void Visiting() {
		System.out.println("visiting");
	}
	@Test(priority=1 , dependsOnMethods = "Visiting")
	public void login() {
		System.out.println("login");
	}

}
