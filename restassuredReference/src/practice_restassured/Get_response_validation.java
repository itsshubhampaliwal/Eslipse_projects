package practice_restassured;

import io.restassured.RestAssured;

public class Get_response_validation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Define BaseURI
		  RestAssured.baseURI="https://reqres.in/";
		  
		// Get request Triggered and extract the response
		  String ResponseBody=RestAssured.given().when().get("api/users?page=2").then().extract().response().getBody().asString();
		  System.out.println(ResponseBody);
		  
		//Extract Status Code
		  

	}

}
