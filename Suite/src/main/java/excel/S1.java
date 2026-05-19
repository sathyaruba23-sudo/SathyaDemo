package excel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class S1 {
	
	@Test
	public void t1() throws IOException
	{
		File f = new File("C:\\Users\\USER\\Desktop\\Testing.xlsx\"");
		FileInputStream fis = new FileInputStream(f);
		XSSFWorkbook x = new XSSFWorkbook(fis);
		XSSFSheet sheet = x.getSheetAt(0);
		System.out.println("Number of rows" + sheet.getLastRowNum());
		int col=sheet.getRow(2).getLastCellNum();
		System.out.println("Number of rows in second column " + col);
		System.out.println(sheet.getRow(0).getCell(2));
		sheet.getRow(4).createCell(5).setCellValue("Welcome");
		FileOutputStream fos = new FileOutputStream(f);
		x.write(fos);
		
		
	}

}
