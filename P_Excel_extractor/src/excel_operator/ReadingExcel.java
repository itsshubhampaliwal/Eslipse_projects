//package excel_operator;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.util.Iterator;
//
//
//
//public class ReadingExcel {
//
//	public static void main(String[] args) throws IOException {
//		// TODO Auto-generated method stub
//		System.out.println("Check");
//		String excelFilePath=".\\NewFolder\\Eclipe_data_driven.xlsx";
//		System.out.println("Check");
//		
//		FileInputStream inputstream=new  FileInputStream(excelFilePath);
//		
//		XSSFWorkbook ExcelFile = new XSSFWorkbook(inputstream);
//		
//		XSSFSheet Sheet=ExcelFile.getSheet("Post_request");
//		
//		
////		// Using For Loop
////		
////		int rows=Sheet.getLastRowNum();
////		int cols=Sheet.getRow(1).getLastCellNum();
////		
////		// Representing rows in Sheet
////		for(int r=0;r<=rows;r++	)
////		{
////			// Getting rows from sheet
////			XSSFRow row=Sheet.getRow(r);
////			
////			// Representing columns in Sheet
////			for(int c=0;c<=cols;c++)
////			{
////				XSSFCell cell=row.getCell(c);
////				switch(cell.getCellType())
////				{
////				case STRING: System.out.println(cell.getStringCellValue()); break;
////				case NUMERIC: System.out.println(cell.getStringCellValue()); break;
////				case BOOLEAN: System.out.println(cell.getStringCellValue()); break;
////				
////				}
////			}
////			System.out.println();
//		
//		
//		Iterator iterator=Sheet.iterator();
//
//		while(iterator.hasNext())
//
//		{
//
//		XSSFRow row=(XSSFRow) iterator.next();
//
//		Iterator cellIterator=row.cellIterator();
//
//		while(cellIterator.hasNext())
//
//		{
//
//		XSSFCell cell= (XSSFCell) cellIterator.next();
//
//		switch(cell.getCellType()) {
//
//		case STRING: System.out.print(cell.getStringCellValue()); break;
//
//		case NUMERIC: System.out.print(cell.getNumericCellValue()); break; case BOOLEAN: System.out.print(cell.getBooleanCellValue()); break;
//
//		}
//
//		System.out.print("  |  ");
//
//		}
//
//		System.out.println();
//
//		}
//		
//		
//		
//		
//		
//		
//		}
//	}
//
//
//  