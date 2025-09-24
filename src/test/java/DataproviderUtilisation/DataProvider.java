package DataproviderUtilisation;

import org.testng.annotations.Test;

public class DataProvider {
	
	@Test(dataProvider = "data")
	public void logintest(String un, String pswd) {
		System.out.println(un +" "+pswd);
	}
	@org.testng.annotations.DataProvider
	public Object[][]  data() {
		Object[][] obj = new Object[2][2];
		
		obj[0][0] = "un1";
		obj[0][1] = "pswd1";
		
		obj[1][0] = "un2";
		obj[1][1] = "pswd2";
		
		return obj;
		
		
		
	}
}
