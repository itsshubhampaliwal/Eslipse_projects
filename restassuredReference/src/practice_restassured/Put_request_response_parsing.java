package practice_restassured;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Put_request_response_parsing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Define BaseURI
		RestAssured.baseURI="https://reqres.in/";
		
		//Put request Triggered and Extract the response
		String responseBody=RestAssured.given().header("Content-Type","application/json").body("{\r\n"
				+ "		    \"name\": \"Shubham_Paliwal\",\r\n"
				+ "		    \"job\": \"Test_Eng\"\r\n"
				+ "		}").when().put("api/users/2").then().extract().response().getBody().asString();
		System.out.println(responseBody);
		
		// Creating an object and saving response body in it
				JsonPath jsp = new JsonPath(responseBody);
		// Parsing the response by calling it from object(jsp) and saving it in a variable
				String Name = jsp.getString("name");
				String Job = jsp.getString("job");
				String updatedAt = jsp.getString("updatedAt");
				System.out.println("Name-"+Name+ "\nJob-"+Job+  "\nupdatedAt-"+updatedAt+ ".");
				
		// Validation of response		
				Assert.assertEquals(Name,"Shubham_Paliwal");
				Assert.assertEquals(Job,"Test_Eng");
	

   }
}
