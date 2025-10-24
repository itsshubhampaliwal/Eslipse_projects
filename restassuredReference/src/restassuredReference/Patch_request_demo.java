package restassuredReference;

import io.restassured.RestAssured;

public class Patch_request_demo {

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
		 int Statuscode=RestAssured.given().header("Content-Type","application/json")
		 .when().patch("api/users/2").then().extract().response().getStatusCode();
		 System.out.println(Statuscode);
		 
		//Extract Header
		 String Header=RestAssured.given().header("Content-Type","application/json")
		 .when().patch("api/users/2").then().extract().response().headers().toString();
		 System.out.println(Header);
		 			
	}

}
