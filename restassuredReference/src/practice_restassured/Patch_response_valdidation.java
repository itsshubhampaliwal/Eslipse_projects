package practice_restassured;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Patch_response_valdidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Define BaseURI
        RestAssured.baseURI="https://reqres.in/";
		
        //Extract Patch Request Response	
		   String responseBody=RestAssured.given().header("Content-Type","application/json").body("{\r\n"
				+ "    \"Name\": \"Shubham_Paliwal\",\r\n"
				+ "    \"Job\": \"Test_Eng\"\r\n"
				+ "}").when().patch("api/users/2").then().extract().response().getBody().asString();	
		   System.out.println(responseBody);
		
       //Extract Status code
		  int Statuscode=RestAssured.given().header("Content-Type","application/json").when().patch("api/users/2").then().extract().response().getStatusCode();
		  System.out.println(Statuscode);

	   // Creating an object and saving response body in it
		  JsonPath jsp = new JsonPath(responseBody);
	   // Parsing the response by calling it from object(jsp) and saving it in a variable
			String Name = jsp.getString("Name");
			String Job = jsp.getString("Job");
			String updatedAt = jsp.getString("updatedAt");
			String New_updatedAt = updatedAt.substring(0,10);
			System.out.println("Name-"+Name+ "\nJob-"+Job+  "\nupdatedAt-"+New_updatedAt+ ".");
			
		// Saving the date into a variable be creating an object
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
			LocalDateTime now = LocalDateTime.now();
			System.out.println(dtf.format (now));
			
	   //Validation of status code
			Assert.assertEquals(Statuscode,200);
			
	   // Validation of response		
			Assert.assertEquals(Name,"Shubham_Paliwal");
			Assert.assertEquals(Job,"Test_Eng");
			Assert.assertEquals(New_updatedAt,dtf.format (now));
			


	}

}
