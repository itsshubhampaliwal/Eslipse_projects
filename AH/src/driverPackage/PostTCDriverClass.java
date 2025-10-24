package driverPackage;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import commonmethods.ExcelDataExtractor;
import testCasePost.TC1CreateUser;


public class PostTCDriverClass {

	public static void main(String[] args) throws IOException {
		
		
			// TC1: Validating response for all input parameters
				
				String TC1responsebody=TC1CreateUser.TC1PostRunnerClass();
//				System.out.println("Test case 1 response is:" +TC1responsebody);
//				String TC1exceldataresponse=excelwriteclass.writeData("TC1CreateUser");
//				textdocumentclass.textdoc("TC1CreateUser");
//				System.out.println("Test case 1 excel response: " +TC1exceldataresponse);
				
		
		
		
/*		// TC2: Validating response for empty request body
			
				String TC2responsebody=TC2EmptyReqBody.TC2PostRunnerClass();
				System.out.println("Test case 2 response is:" +TC2responsebody);
				
			
			// TC3: Validating response for request body having one parameter
			
				
				String TC3responsebody=TC3OneParameter.TC3PostRunnerClass();
				System.out.println("Test case 3 response is:" +TC3responsebody);
				ExcelDataExtractor.writeData("TC3ReqBodyWithName");
	
				
		// TC4: Validating response by entering incorrect expected value
		
				String TC4responsebody=TC4IncorrectExpValue.TC4PostRunnerClass();
				System.out.println("Test case 2 response is:" +TC4responsebody);
*/

	}

}