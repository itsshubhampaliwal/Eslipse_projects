package restassuredReference;

import io.restassured.RestAssured;

public class Put_request_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Define BaseURI
        RestAssured.baseURI="https://reqres.in/";
		
        //Extract Put Request Response	
		String responseBody=RestAssured.given().header("Content-Type","application/json").body("{\r\n"
				+ "    \"Name\": \"Shubham_Paliwal\",\r\n"
				+ "    \"Job\": \"Test_Eng\"\r\n"
				+ "}").when().put("api/users/2").then().extract().response().getBody().asString();	
		System.out.println(responseBody);
		
		
	}

}
