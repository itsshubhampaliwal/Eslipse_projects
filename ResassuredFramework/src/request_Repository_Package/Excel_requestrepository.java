package request_Repository_Package;

import java.io.IOException;
import java.util.ArrayList;

import common_Methods.Excel_data_extracter_utility;

public class Excel_requestrepository {
	
	static Excel_data_extracter_utility Excldata = new Excel_data_extracter_utility();
	
	public static String Post_request_TC1() throws IOException
	{
		ArrayList inputdata=Excldata.getData("Post_request_TC1");
		String name=(String) inputdata.get(1);
		String job=(String) inputdata.get(2);
		
		
		return"{\r\n"
				+ "    \"Name\": \""+name+"\",\r\n"
				+ "    \"Job\": \""+job+"\"\r\n"
				+ "}";
	}
}