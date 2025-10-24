import java.io.IOException;

import common_Methods.Excel_data_extracter_utility;
import test_Case_Package.Delete_request_TC1;
import test_Case_Package.Get_request_TC1;
import test_Case_Package.Patch_request_TC1;
import test_Case_Package.Post_request_TC1;
import test_Case_Package.Put_request_TC1;

public class Driver_class {

	public static void main(String[] args) throws IOException {
		

		String Response_Post_TC1 = Post_request_TC1.Runner();
		System.out.println(" Post Request" +Response_Post_TC1);
		
		String Response_Put_TC1 = Put_request_TC1.Runner();
		System.out.println(" Put Request" +Response_Put_TC1);
		
		String Response_Patch_TC1 = Patch_request_TC1.Runner();
		System.out.println(" Patch Request" +Response_Patch_TC1);
	
		String Response_Get_TC1 = Get_request_TC1.Runner();
		System.out.println(Response_Get_TC1);
		
		String Response_Delete_TC1 = Delete_request_TC1.Runner();
		System.out.println(Response_Delete_TC1);
		
//		Excel_data_extracter_utility Excldata = new Excel_data_extracter_utility();
//		Excldata.getData("abc");
		
	
	} 

}
