package basics;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class AuthenticateAndVerifyDelete {

	@Test
	public void execute() {
		
		
		RestAssured.baseURI= "https://restful-booker.herokuapp.com";
		
		
		//create a booking 
		
		String bookingBody = """
				{
					  "firstname": "Tushar",
					  "lastname": "Jadhav",
					  "totalprice": 1500,
					  "depositpaid": true,
					  "bookingdates": {
					    "checkin": "2026-12-01",
					    "checkout": "2026-12-05"
					  },
					  "additionalneeds": "Breakfast"
				}
				""";
		
		int bookingId = RestAssured.given()
			.contentType(ContentType.JSON)
			.body(bookingBody)
		.when()
			.post("/booking")
		.then()
			.statusCode(200)
			.log().body()
			.extract().path("bookingid");
		
		System.out.println("Booking Created");
		
		//Get the Token
		
		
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
						 		.post("/auth")
						 	.then()
						 		.statusCode(200)
						 		.log().body()
						 		.body("token", Matchers.notNullValue())
						 		.extract().path("token");
			
			System.out.println("Token Generated : "+ token);
			
			//Delete the Booking
			
			RestAssured.given()
				.pathParam("bookingId", bookingId)
				.cookie("token", token)
			.when()
				.delete("/booking/{bookingId}")
			.then()
				.statusCode(201);
			
			System.out.println("Deleted the created booking");
			
			//Verify Delete
			
			RestAssured.given()
				.pathParam("bookingId", bookingId)
			.when()
				.get("/booking/{bookingId}")
			.then()
				.statusCode(404);
			
			System.out.println("Verified the Deleted Resource");
	}
}
