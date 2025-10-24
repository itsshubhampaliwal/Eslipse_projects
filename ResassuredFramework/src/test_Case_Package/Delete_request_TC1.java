package test_Case_Package;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import request_Repository_Package.Request_repository;

//Test Case Class Created
public class Delete_request_TC1 {
	
// Runner Method to Trigger the request until get Status code 201,
	public static String Runner()
	{
		for (int i=0;i<3;i++)
		{
			int resp_statuscode = Delete_request_TC1.fetch_status_code();
			if(resp_statuscode == 204)
			{
				String resp_body = Delete_request_TC1.fetch_response_body();
				break;
			}
			else 
			{
				System.out.println("Current Status code not found hence retring ");
			}
		}
		return Delete_request_TC1.fetch_response_body();
	}
	
//Method for check the Status code 
	
	public static int fetch_status_code()
	{
		RestAssured.baseURI="https://reqres.in/";
		
		int Status_code = RestAssured.given().header("Content-Type","application/json").body("{\r\n"
				+ "    \"Name\": \"Shubham_Paliwal\",\r\n"
				+ "    \"Job\": \"Test_Eng\"\r\n"
				+ "}").when().delete("api/users/2").then().extract().response().getStatusCode();
		
		Assert.assertEquals(Status_code, 204);
		
		
		return Status_code;
	}
	
//Method for capture the response body,  and validate the response body 
	
	public static String fetch_response_body()
		{
			RestAssured.baseURI="https://reqres.in/";
			
		String Response_body = RestAssured.given().header("Content-Type","application/json").body("{\r\n"
				+ "    \"Name\": \"Shubham_Paliwal\",\r\n"
				+ "    \"Job\": \"Test_Eng\"\r\n"
				+ "}").when().delete("api/users/2").then().extract().
		response().getBody().asString();
	
		
		return Response_body;
		}

}