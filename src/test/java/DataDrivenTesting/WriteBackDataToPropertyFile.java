package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteBackDataToPropertyFile {

	public static void main(String[] args) throws IOException {
		// convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/Data.properties");
		//create an obj of properties
		Properties p = new Properties();
		//load properties obj
		p.load(fis);
		//enter the data to property obj
		p.put("subject", "selenium");
		//convert property obj to java obj 
		FileOutputStream fos = new FileOutputStream("./src/test/resources/Data.properties");
		//save the property file
		p.store(fos, "updated");

	}

}
