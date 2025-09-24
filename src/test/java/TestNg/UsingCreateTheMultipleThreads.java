package TestNg;

import org.testng.annotations.Test;

public class UsingCreateTheMultipleThreads {
	@Test(priority=2)
	public void login() {
		System.out.println("login");
	}
	
	@Test(priority=1)
	public void register() {
		System.out.println("register");
	}
	
	@Test(dependsOnMethods = "login",invocationCount=3,threadPoolSize =3)
	public void create() {
		System.out.println("create");
	}

}
