package restassuredReference;

import io.restassured.RestAssured;

public class Get_request_demo {

	public static void main(String[] args) {
		    // TODO Auto-generated method stub
		
		    // Define BaseURI
             RestAssured.baseURI="https://reqres.in/";
		
            //Extract Get Request Response	
		     String responseBody=RestAssured.given().when().get("api/users?page=2").then().extract().
		     response().getBody().asString();	
		     System.out.println(responseBody);
		
	       //Extract Status code
			  int Statuscode=RestAssured.given().when().patch("api/users?page=2").then().extract().
			  response().getStatusCode();
			  System.out.println(Statuscode);
				 
		   //Extract Header
			 String Header=RestAssured.given().when().patch("api/users?page=2").then().extract().
			 response().headers().toString();
			 System.out.println(Header);
			 
			 


	}

}
