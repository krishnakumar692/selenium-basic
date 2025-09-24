package ListenersUtilisation;

//import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;



@Listeners(ListenersUtility.Listeners.class)
public class ListnersTest extends BaseClass {
	@Test
	public void demo() {
		System.out.println("listners test");
		//Assert.fail();
	}
	@Test(dependsOnMethods= "demo")
	public void demo1() {
		System.out.println("demo 1");
	}

}
