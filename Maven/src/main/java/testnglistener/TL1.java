package testnglistener;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TL1 implements ITestListener{

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Success");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Failure");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Skip");
	}
	
	
	
	

}
