package selenium_demo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel {

	public static void main(String[] args) throws IOException  {
		
		FileInputStream a=new FileInputStream("F:\\DSS Infotech Oct Batch\\Practice\\Test.xlsx");
		Sheet s=WorkbookFactory.create(a).getSheet("Sheet1");
		
		int rowno=s.getPhysicalNumberOfRows();
		
		for(int i=0;i<rowno;i++) {
			int cellno=s.getRow(i).getPhysicalNumberOfCells();
			
			for(int j=0;j<cellno;j++) {
				String cellvalue=s.getRow(i).getCell(j).getStringCellValue();
				System.out.print(cellvalue+"  ");
			}
			System.out.println();
		}
			
	}		
	}

