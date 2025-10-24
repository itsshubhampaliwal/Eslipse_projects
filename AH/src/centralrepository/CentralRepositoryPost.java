package centralrepository;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import commonmethods.ExcelDataExtractor;

public class CentralRepositoryPost {
	
	public static String createUserReqBody() throws IOException
	{
		
		ArrayList requestbodyData=ExcelDataExtractor.getData("TC1CreateUser");
		
		for(int c=0;c<(requestbodyData.size());c++)
		{
			String arrayval=(String) requestbodyData.get(c);
			System.out.println("Data at array index" +c +"=" +arrayval);
			
		}
		
		String UserName=(String) requestbodyData.get(1);
		String UserJob=(String) requestbodyData.get(2);
		
		return "{\r\n"
				+ "    \"name\": \"" +UserName+ "\",\r\n"
				+ "    \"job\": \"" +UserJob+"\"" + "\r\n"
				+ "}";	
	}
	
	
	public static String ReqBodyWithName() throws IOException
	{
		
		ArrayList requestbodyData=ExcelDataExtractor.getData("TC3ReqBodyWithName");
		for(int c=0;c<(requestbodyData.size());c++)
		{
			String arrayval=(String) requestbodyData.get(c);
			System.out.println("Data at array index" +c +"=" +arrayval);
		}
		String UserName=(String) requestbodyData.get(1);
		return "{\r\n"
				+ "    \"name\": \"" +UserName+ "\""+ "\r\n"
				+ "}";	
	}
	
	
	public static String ReqBodyWithJob() throws IOException
	{
		
		ArrayList requestbodyData=ExcelDataExtractor.getData("TC3ReqBodyWithName");
		for(int c=0;c<(requestbodyData.size());c++)
		{
			String arrayval=(String) requestbodyData.get(c);
			System.out.println("Data at array index" +c +"=" +arrayval);
		}
		
		String UserName=(String) requestbodyData.get(1);
		String UserJob=(String) requestbodyData.get(2);
		
		return "{\r\n"
				+ "    \"job\": \"" +UserJob+ "\"" + "\r\n"
				+ "}";	
	}
	
	
	public static String ReqBodyWithNoInput() throws IOException
	{
		ArrayList requestbodyData=ExcelDataExtractor.getData("TC2EmptyReqBody");
		
		return "{\r\n"
				+ "    \r\n"
				+ "}";	
	}


}