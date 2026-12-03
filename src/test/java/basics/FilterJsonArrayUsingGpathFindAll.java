package basics;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class FilterJsonArrayUsingGpathFindAll {

	@Test
	public void execute() {
		
		
		List<String> cheapProducts = RestAssured.given()
			.when()
				.get("https://dummyjson.com/products?limit=10")
			.then()
				.statusCode(200)
				.log().body()
				.extract().jsonPath().getList("products.findAll{it.price<15}.title");
		
		System.out.println("##########################################");
		
		System.out.println(cheapProducts);
	}
}
