package BaseClassUtility;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	@BeforeSuite
	public void bs() {
		System.out.println("bs-conn with the db");
	}
	@AfterSuite
	public void as() {
		System.out.println("as-disco with the db");
	}
	@BeforeTest
	public void bt() {
		System.out.println("bt-parallel execution");
		
	}
	@AfterTest
	public void at() {
		System.out.println("at-close parallel execution");
	}
	@BeforeClass
	public void bc() {
		System.out.println("bc-launching the browser");
	}
	@BeforeMethod
	public void bm() {
		System.out.println("login");
	}
	@AfterMethod
	public void am() {
		System.out.println("logout");
	}
	
	

}
