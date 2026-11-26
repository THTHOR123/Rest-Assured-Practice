package basics;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class AuthenticateAndCaptureToken {

	@Test
	public void authenticateAndCaptureToken() {
		
		
		 String requestBody = """
			        {
			            "username": "admin",
			            "password": "password123"
			        }
			        """;
		 
		 
				String token =  RestAssured.given()
							 		.contentType(ContentType.JSON)
							 		.body(requestBody)
							 	.when()
							 		.post("https://restful-booker.herokuapp.com/auth")
							 	.then()
							 		.statusCode(200)
							 		.log().body()
							 		.body("token", Matchers.notNullValue())
							 		.extract().path("token");
				
				System.out.println("Token Generated : "+ token);
	}
}
