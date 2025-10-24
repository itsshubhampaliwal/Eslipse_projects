package test_Case_Package;

import java.io.IOException;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

//Test Case Class Created
public class Get_request_TC1 {
	
// Runner Method to Trigger the request until get Status code 200,
	public static String Runner() throws IOException
	{
		for (int i=0;i<3;i++)
		{
			int resp_statuscode = Patch_request_TC1.fetch_status_code();
			if(resp_statuscode == 200)
			{
				String resp_body = Patch_request_TC1.fetch_response_body();
				break;
			}
			else 
			{
				System.out.println("Current Status code not found hence retring ");
			}
		}
		return Get_request_TC1.fetch_response_body();
	}
	
//Method for check the Status code 
	
	public static int fetch_status_code()
	{
		RestAssured.baseURI="https://reqres.in/";
		
		int Status_code = RestAssured.given().when().get("api/users?page=2").then().
		extract().response().getStatusCode();
		
		return Status_code;
	}
	
//Method for capture the response body,  and validate the response body 
	
	public static String fetch_response_body()
		{
			RestAssured.baseURI="https://reqres.in/";
			
		String Response_body = RestAssured.given().when().get("api/users?page=2").then().
		extract().response().getBody().asString();
		
		JsonPath jsp = new JsonPath(Response_body);
		String Page = jsp.getString("page");
		String Per_page = jsp.getString("per_page");
		
		Assert.assertEquals(Page, "2");
		Assert.assertEquals(Per_page, "6");
		
		return Response_body;
		}
	
}