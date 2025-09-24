package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class fetchdatafrompropertyfile {

	public static void main(String[] args) throws IOException {
		// step 01 : convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/Data.properties");
		
		// step 02 : create an obj of properties
		Properties prop = new Properties();
		
		
		// step 03 : Load the data from java obj to prop obj
		prop.load(fis);
		
		// step 04 : Fetch the data from prop obj using key
		String data = prop.getProperty("url");
		
		System.out.println(data);

	}

}
