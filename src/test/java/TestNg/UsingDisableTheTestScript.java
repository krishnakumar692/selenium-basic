package TestNg;

import org.testng.annotations.Test;

public class UsingDisableTheTestScript {
	@Test(priority=2,enabled =false)
	public void login() {
		System.out.println("login");
	}
	
	@Test(priority=1)
	public void register() {
		System.out.println("register");
	}
	
	@Test(priority=3)
	public void create() {
		System.out.println("create");
	}

}
