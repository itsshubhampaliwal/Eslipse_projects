package restassuredReference;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Post_request_demo {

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
		System.out.println(Name);
		System.out.println(Job);
		System.out.println(id);
		System.out.println(createdAt);
		
		
	}

}
