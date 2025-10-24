package testCasePost;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import centralrepository.CentralRepositoryPost;
import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;

import java.io.IOException;

public class TC1CreateUser 
{
	
	
	// Test Case 1 Post Runner Class
	
	public static String TC1PostRunnerClass() throws IOException 
	{
		
		String TC1responsebody="";
		for(int i=0;i<3;i++) 
		{		
			int TC1statuscode=TC1CreateUser.CreateUserheader();
			System.out.println(TC1statuscode);
			
			if(TC1statuscode!=201) 
					{
				
						System.out.println("Status code 201 not returned hence retrying");
						
					}
			else 
					{	
					    System.out.println("TC1 status code return 201");	
					    TC1responsebody=TC1CreateUser.CreateUserresponseBody();
					    System.out.println(TC1responsebody);
					    break;			    
					}	
		}
		return TC1responsebody;
		
	}
	
	
	
	// Test Case 1 Post header or status code class
	
		public static int CreateUserheader() throws IOException 
		{
					// Define Configuration
					
					 RestAssured.baseURI= "https://reqres.in/";
					 
					 int poststatuscode=given().header("Content-Type","application/json")
					.body(CentralRepositoryPost.createUserReqBody()).when()
					.post("api/users").then().extract().response().statusCode();
					 
					 return poststatuscode;
		
					 
		}
	
	
	
	// Test case 1 Post response body class	
	
	public static String CreateUserresponseBody() throws IOException 
	{
				// Define Configuration
				
				 RestAssured.baseURI= "https://reqres.in/";
				 
				 String responseBody=given().header("Content-Type","application/json")
				.body(CentralRepositoryPost.createUserReqBody()).when().post("api/users")
				.then().assertThat().statusCode(201).extract().response().asString();
				
				 //Fetch response parameters
				 
				 System.out.println("response body is:" +responseBody);
				 //Create an object of Json path to fetch the response body parameters	
				 JsonPath jsp = new JsonPath(responseBody);
				 String responseBodyName=jsp.getString("name"); 
				 String responseBodyJob=jsp.getString("job");
				 
				 // Validate body parameters
				 
				 Assert.assertEquals(responseBodyName, "Akshay");
				 System.out.println("TC1 Response body name successfully validated and current value is: "+responseBodyName);
				 Assert.assertEquals(responseBodyJob, "QA");
				 System.out.println("TC1 Response body job successfully validated and current value is: "+responseBodyJob);
				 
				 return responseBody;
	
				 
	}

}