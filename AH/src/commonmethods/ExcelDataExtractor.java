package commonmethods;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
//import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import testCasePost.TC1CreateUser;

public class ExcelDataExtractor {
	
	// Excel data read method

	public static ArrayList<String> getData(String TestCaseName) throws IOException {


		ArrayList<String> dataArray = new ArrayList<String>();
		
		//Step 1 : Create FileInputStream object with (data excel file name + location as argument) to access the data excel file
		FileInputStream fis = new FileInputStream("C:\\Users\\User\\OneDrive\\Desktop\\postExcelExtractor.xlsx");
		
		
		//Step 2 : Create XSSFWorkbook object pass FileInputStream object (fis) as argument
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		//Step 3 : Fetch count of sheets available in the excel file
		int sheetcount = wb.getNumberOfSheets();
		System.out.println("Number of sheet present:" +sheetcount);
		
		
		
/*		//Step4 :  Get access of the sheet
		
				for(int i=0; i<sheetcount;i++) 
				{												
					if(wb.getSheetName(i).equalsIgnoreCase("PostRequest"))
					{	
						String sheetname = wb.getSheetName(i);
						System.out.println(sheetname);
					}
					
				}
				
		// Step 5: Get access of the row
		
				for(int i=0; i<sheetcount;i++) 
				{												
					if(wb.getSheetName(i).equalsIgnoreCase("PostRequest"))
					{	
						XSSFSheet sheet=wb.getSheetAt(i);
						Iterator<Row> RowsOfSheet=sheet.iterator();
						Row FetchedRow=RowsOfSheet.next();
						int getrowno=FetchedRow.getRowNum();
						System.out.println(getrowno);
					}
					
				}
				
		// Step 6: Get access of the row from where data is supposed to be fetch
				for(int i=0; i<sheetcount;i++) 
				{												
					if(wb.getSheetName(i).equalsIgnoreCase("PostRequest"))
					{	
						XSSFSheet sheet=wb.getSheetAt(i);
						Iterator<Row> RowsOfSheet=sheet.iterator();
						Row FetchedRow0=RowsOfSheet.next();
						Row FetchedRow=RowsOfSheet.next();
						Iterator<Cell> CellsOfRow = FetchedRow.cellIterator();
						
						int a=0;
						int column=0;
						while(CellsOfRow.hasNext())
						{
							Cell CellValue=CellsOfRow.next();
							if(CellValue.getStringCellValue().equalsIgnoreCase("TC1CreateUser"))
							{
								column=a;
								System.out.println("The desired test case found under column:" +column);
							} 
							a++;	
						}
					}
					
				}*/
				
			// Step 7: Final Method
				
				for(int i=0; i<sheetcount;i++) 
				{												
					if(wb.getSheetName(i).equalsIgnoreCase("PostRequest"))
					{	
						XSSFSheet sheet=wb.getSheetAt(i);
						Iterator<Row> RowsOfSheet=sheet.iterator();
						Row FetchedRow=RowsOfSheet.next();
						
						Iterator<Cell> CellsOfRow = FetchedRow.cellIterator();
						
						int a=0;
						int column=0;
						while(CellsOfRow.hasNext())
						{
							Cell CellValue=CellsOfRow.next();
							if(CellValue.getStringCellValue().equalsIgnoreCase(TestCaseName))
							{
								column=a;
								System.out.println("The desired test case found under column:" +column);
							} 
							a++;	
						}
						
						
						while(RowsOfSheet.hasNext())
						{
							Row R=RowsOfSheet.next();
							if(R.getCell(column).getStringCellValue().equalsIgnoreCase(TestCaseName))
							{
								Iterator<Cell> cv=R.cellIterator();
								while(cv.hasNext())
								{
									String data= cv.next().getStringCellValue();
//									System.out.println(data);
									dataArray.add(data);
									
								}
						/*		for(int c=0;c<(dataArray.size());c++)
								{
									String arrayval=dataArray.get(c);
									System.out.println("Data at array index" +c +"=" +arrayval);
								}*/
							}	
							
						}
						
						
					}
					
				}
				
				return dataArray;
	}}
	

	
	
	// Excel data write Method