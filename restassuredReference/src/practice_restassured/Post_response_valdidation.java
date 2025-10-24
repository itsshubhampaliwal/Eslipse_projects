package practice_restassured;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Post_response_valdidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		  // Define BaseURI
			RestAssured.baseURI="https://reqres.in/";
			
	      //Extract Post Request Response	
			String responseBody=RestAssured.given().header("Content-Type","application/json").body("{\r\n"
					+ "    \"Name\": \"Shubham_Paliwal\",\r\n"
					+ "    \"Job\": \"Test_Eng\"\r\n"
					+ "}").when().post("api/users").then().extract().response().getBody().asString();	
			System.out.println(responseBody);
			
		  // Creating an object and saving response body in it
			JsonPath jsp = new JsonPath(responseBody);
		  // Parsing the response by calling it from object(jsp) and saving it in a variable
			String Name = jsp.getString("Name");
			String Job = jsp.getString("Job");
			String id = jsp.getString("id");
			String createdAt = jsp.getString("createdAt");
			String New_createdAt = createdAt.substring(0,10);
			System.out.println(Name);
			System.out.println(Job);
			System.out.println(id);
			System.out.println(New_createdAt);
			
		  // Saving the current date into a variable  
			DateTimeFormatter current_date = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
			LocalDateTime now = LocalDateTime.now();
			System.out.println(current_date.format (now));
			
		  // Validation of response		
			Assert.assertEquals(Name,"Shubham_Paliwal");
			Assert.assertEquals(Job,"Test_Eng");
			Assert.assertEquals(New_createdAt,current_date.format (now));
			Assert.assertNotEquals(id, null);
			
			

			
		

	}

}
