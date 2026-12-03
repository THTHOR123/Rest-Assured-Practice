package basics;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class ExtractListOfValuesWithJsonpath {

	@Test
	public void execute() {
		
		
		List<String> products = RestAssured.given()
			.queryParam("limit", 5)
		.when()
			.get("https://dummyjson.com/products")
		.then()
			.statusCode(200)
			.log().body()
			.extract().jsonPath().getList("products.title", String.class);
		
		System.out.println("##########################################3");
		
		System.out.println(products);
	}
}
