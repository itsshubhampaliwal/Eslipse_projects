package testCases;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Post_request {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	   //Defining baseURI
		RestAssured.baseURI="https://reqres.in/";
		
		// Extracting the response 
		String resposneBody = RestAssured.given().header("Content-Type","application/json").body("{\r\n"
				+ "    \"Name\": \"Shubham_Paliwal\",\r\n"
				+ "    \"Job\": \"Test_Eng\"\r\n"
				+ "}").when().post("api/users").then().extract().response().getBody().asString();
		System.out.println(resposneBody);
		
		// Creating json Object to parse the response
		JsonPath jsp = new JsonPath(resposneBody);
		String Name = jsp.getString("Name");
		String Job = jsp.getString("Job");
		System.out.println(Name);
		System.out.println(Job);
		
	// Response validation
		Assert.assertEquals(Name, "Shubham_Paliwal");
		Assert.assertEquals(Job, "Test_Eng");
			
		
	}

}
