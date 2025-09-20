package com.Utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider {

	XSSFWorkbook wb;
	
	public ExcelDataProvider() throws Exception  {
		String excelpath="C:\\Users\\Yogesh\\eclipse-workspace\\MavenProject\\TestData\\Data.xlsx";
		File src=new File(excelpath);
		FileInputStream file= new FileInputStream(src);
		wb=new XSSFWorkbook(file);		
	}
	
	public String getstringdata(String sheetname, int row, int cell) {
		return wb.getSheet(sheetname).getRow(row).getCell(cell).getStringCellValue();
	}
	
	public String getnumericdata(String sheetname, int row, int cell) {
		double data=wb.getSheet(sheetname).getRow(row).getCell(cell).getNumericCellValue();
		String datastring=String.format("%.0f", data);
		return datastring;
	}
}
