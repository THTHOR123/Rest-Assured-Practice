package basics;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class AuthenticatePartialUpdate {

	
	@Test
	public void authenticatePartialRequest() {
		
		
		String tokenBody = """
		        {
		            "username": "admin",
		            "password": "password123"
		        }
		        """;
	 
	 
			String token =  RestAssured.given()
						 		.contentType(ContentType.JSON)
						 		.body(tokenBody)
						 	.when()
						 		.post("https://restful-booker.herokuapp.com/auth")
						 	.then()
						 		.statusCode(200)
						 		.log().body()
						 		.body("token", Matchers.notNullValue())
						 		.extract().path("token");
			
			System.out.println("Token Generated : "+ token);
			
			
			String updateBody = """
					{
						"firstname": "UpdatedFirstName",
					       "totalprice": 1500
					}
					""";
			
			RestAssured.given()
					.contentType(ContentType.JSON)
					.cookie("token",token)
					.body(updateBody)
					.pathParam("bookingId", 2)
				.when()
					.patch("https://restful-booker.herokuapp.com/booking/{bookingId}")
				.then()
					.statusCode(200)
					.log().body();
			
			
			
				
	}
}
