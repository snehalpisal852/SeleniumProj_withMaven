package datadriven;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class excelWritee {

	
	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

	FileInputStream f= new FileInputStream(new File("C:\\Snehal\\Book1.xlsx"));
		
	XSSFWorkbook w= new XSSFWorkbook(f);
	
	XSSFSheet sh=w.getSheetAt(0);
	
Cell c;

for(int i=1; i<=sh.getLastRowNum();i++)
{
Row r=sh.createRow(0);

if (r==null)
{
	r=sh.createRow(0);
}
	//Row 1


c = r.createCell(2);
c.setCellValue("Test Status");

FileOutputStream fo = new FileOutputStream("C:\\Snehal\\Book1.xlsx");

w.write(fo);



	
	}

	}
}
