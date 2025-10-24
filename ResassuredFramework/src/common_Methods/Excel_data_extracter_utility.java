
package common_Methods;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;

public class Excel_data_extracter_utility {
	
	public ArrayList<String> getData(String TestCaseName) throws IOException
	{
		ArrayList<String> dataArray = new ArrayList<String>();
		
		//Step 1 : Create FileInputStream object with (data excel file name + location as argument) to access the data excel file
		FileInputStream fis = new FileInputStream("D://Class//New folder//Notes//Automation//Data_utility//Eclipe_data_driven.xlsx");
		//System.out.println("Step 1");
		//System.out.println(fis);
		
		//Step 2 : Create XSSFWorkbook object pass FileInputStream object (fis) as argument
		XSSFWorkbook ExcelFile = new XSSFWorkbook(fis);
		//System.out.println("Step 2");
		//System.out.println(ExcelFile);
		
		//Step 3 : Fetch count and name of sheets available in the excel file.( file khuli ya nahi )
		int count = ExcelFile.getNumberOfSheets();
		//System.out.println("Step 3");
//		System.out.println("Number of Sheets available in Excel File : " +count);
		
//		for (int i=0; i<count; i++)
//		{
//			XSSFSheet Sheet = ExcelFile.getSheetAt(i);
//			String Sheet_n = Sheet.getSheetName();
//
//			
//			if (Sheet_n.equals("Post_request")) {
//				System.out.println("Sheet_Name :" +Sheet_n);
//			}
//		}
		
		// Step 4 : Get access to the row from which we need to fetch the data
				for (int i=0; i<count; i++)
				{
					if(ExcelFile.getSheetName(i).equals("Post_request"))
					{
//						System.out.println("requested sheet found");
						XSSFSheet Sheet = ExcelFile.getSheetAt(i);
						// Reading each row walking through each row
						Iterator<Row> rowsofsheet=Sheet.iterator();
						Row Firstrow=rowsofsheet.next();
						// Reading each cell walking through each cell
						Iterator<Cell> Cellofrow=Firstrow.cellIterator();
						
						int a=0 ;
						int column=0;
						
						while(Cellofrow.hasNext())
						{
//							System.out.println("inside while loop");
							Cell Cellvalue=Cellofrow.next();
//							System.out.println(Cellvalue.getStringCellValue());
							if(Cellvalue.getStringCellValue().equals("TC_Names"))
							{
								column=a;
//								System.out.println("column from which the test case is fetched is :" +column);
							}
							a++;
						}
						while(rowsofsheet.hasNext())
						{
							Row r=rowsofsheet.next();
							if(r.getCell(column).getStringCellValue().equals(TestCaseName))
							{
								Iterator<Cell> cv=r.cellIterator();
								while(cv.hasNext())
								{
									String data=cv.next().getStringCellValue();
//									System.out.println(data);
									dataArray.add(data);
								}
								
							}
						}
					}
				}
				
	
		return dataArray;

	}

}
