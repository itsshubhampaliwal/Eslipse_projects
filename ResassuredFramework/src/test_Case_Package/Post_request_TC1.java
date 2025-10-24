package test_Case_Package;

import java.io.IOException;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import request_Repository_Package.Request_repository;
import request_Repository_Package.Excel_requestrepository;

//Test Case Class Created
public class Post_request_TC1 {
	
// Runner Method to Trigger the request until get Status code 201,
	public static String Runner() throws IOException
	{
		String resp_body = "";
		for (int i=0;i<3;i++)
		{
			int resp_statuscode = Post_request_TC1.fetch_status_code();
			if(resp_statuscode == 201)
			{
				resp_body = Post_request_TC1.fetch_response_body();
				break;
			}
			else 
			{
				System.out.println("Current Status code not found hence retring ");
			}
		}
		return resp_body;
	}
	
//Method for check the Status code 
	
	public static int fetch_status_code() throws IOException
	{
		RestAssured.baseURI="https://reqres.in/";
		
		int Status_code = RestAssured.given().header("Content-Type","application/json").
		body(Excel_requestrepository.Post_request_TC1()).when().post("api/users").then().extract().response().getStatusCode();
		
		return Status_code;
	}
	
//Method for capture the response body,  and validate the response body 
	
	public static String fetch_response_body() throws IOException
		{
			RestAssured.baseURI="https://reqres.in/";
			
		String Response_body = RestAssured.given().header("Content-Type","application/json").
		body(Excel_requestrepository.Post_request_TC1()).when().post("api/users").then().extract().
		response().getBody().asString();
		
		JsonPath jsp = new JsonPath(Response_body);
		String Name = jsp.getString("Name");
		String Job = jsp.getString("Job");
		
		Assert.assertEquals(Name,"Shubham_Paliwal");
		Assert.assertEquals(Job, "Test_Eng");
		
		return Response_body;
		}

}
