package basics;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ExtractSingleValueInVariable {

	@Test
	public void execute() {
		
		RestAssured.baseURI =  "https://dummyjson.com";
		
		Response resp = RestAssured.given()
			.when()
				.get("/products/1")
			.then()
				.statusCode(200)
				.extract().response();
		
		
		String title = resp.jsonPath().get("title");
		
		float price = resp.jsonPath().get("price");
		
		System.out.println("Price : "+ price);
		System.out.println("Title : "+title);
	}
}
