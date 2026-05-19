package testng;

import org.testng.annotations.Test;

public class T1 {
	
	@Test (priority=0, description="first", groups="one", invocationCount = 10, enabled=false)
	public void a()
	{
		System.out.println("Test Case 1");
	}
	
	@Test(priority=1, groups ="two", timeOut = 3000)
	public void m()
	{
		System.out.println("Test Case 2");
		
	}
	
	@Test(priority=2, description="last", groups="two")
	public void b()
	{
		System.out.println("Test case 3");
	}

}
