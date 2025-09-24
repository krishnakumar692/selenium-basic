package ListenersUtility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener , ISuiteListener{

	@Override
	public void onStart(ISuite suite) {
		System.out.println("report configuration -suite execution started");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("backup report - suite execution finished");
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("test execution started");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(" test success");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("screenshot-test failed");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		System.out.println("suite execution skipped");
	}
	
	
	

}
