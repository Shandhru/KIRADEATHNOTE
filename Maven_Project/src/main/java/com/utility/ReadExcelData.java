package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Assert;

import net.bytebuddy.asm.Advice.Return;


public class ReadExcelData {
	
	public static String getParicularData(int rowValue, int clmnValue) {
		String data = null;
		try {
		File file = new File("D:\\JAVA EMC toturial\\IPT Java\\DataDriven_IPT.xlsx");
		Workbook book = new XSSFWorkbook(file);
		Sheet sheet=book.getSheet("Sheet1");
		Row row = sheet.getRow(rowValue);
		Cell cell=row.getCell(clmnValue);
		//		String data=cell.getStringCellValue();

//DATAFORMATTER-->It 's helps to convert the datatype
		DataFormatter dataFormat = new DataFormatter();
		 data=dataFormat.formatCellValue(cell);
		System.out.println(data);
		}catch (Exception e) {
			e.printStackTrace();
			Assert.fail("ERROR: OCCURED DURING READING EXCEL FILE");
		}
		return data;

	}
	
	public static void getAllData() {
		try {
			File file = new File("D:\\JAVA EMC toturial\\IPT Java\\DataDriven_IPT.xlsx");
			
//			Workbook book = new HSSFWorkbook(file);	(.xls)
//			old version
			
			Workbook book = new XSSFWorkbook(file);	
			//NEW VERSION WORKBOOK READER [XSSF]
			
			Sheet sheet = book.getSheet("Sheet1");
			
			int lastRowNum = sheet.getLastRowNum();
			System.out.println("No Of Rows: "+ lastRowNum);


			short lastCellNum = sheet.getRow(0).getLastCellNum();
			System.out.println("No Of columns: "+ lastCellNum);		
			
				
				for (int i = 0; i < lastRowNum; i++) {
					Row row = sheet.getRow(i);

					for (int j = 0; j < lastCellNum; j++) {
						Cell cell = row.getCell(j);
						//Dataformatter --> It's helps to convert the datatype 
						DataFormatter dataFormat = new DataFormatter();
						String data = dataFormat.formatCellValue(cell);
						System.out.println(data);
					}
				}
				
			} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		getAllData();
	}
//	public static void main(String[] args) {
//		getParicularData(1,0);
//		getParicularData(1, 1);
//		getParicularData(0, 0);
//		getParicularData(0, 1);
//	}
}
