package testngdependencies;

import org.testng.annotations.Test;

public class T2 {
	
	@Test(priority=0, groups = "o")
	public void a()
	{
		System.out.println("Test Case 1");
	}
	@Test(priority=1, groups = "o")
	public void b() {
		System.out.println("Test case 2");
	}
	@Test(priority=2, dependsOnGroups = "o")
	public void c()
	{
		System.out.println("Test case 3");
	}
	}


