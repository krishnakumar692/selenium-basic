package BaseClassUtilisation;

import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

public class TestScript extends BaseClass{
	@Test
	public void create() {
		System.out.println("Test create");
	}
	@Test
	public void modify() {
		System.out.println("Test modify");
	}

}
