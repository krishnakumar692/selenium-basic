package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// // convert physical file to java file
		FileInputStream fis = new FileInputStream("C:\\Users\\hp\\Desktop\\Testdata.xlsx");
		//fetch the workbook
		Workbook wb = WorkbookFactory.create(fis);
		//fetch the sheet
		Sheet sh = wb.getSheet("Sheet1");
		//fetch the row
		Row r = sh.getRow(1);
		//create a cell
		Cell c = r.createCell(2);
		c.setCellValue("selenium");
		
		FileOutputStream fos = new  FileOutputStream("C:\\\\Users\\\\hp\\\\Desktop\\\\Testdata.xlsx");
		wb.write(fos);
		
		wb.close();
	}

}
