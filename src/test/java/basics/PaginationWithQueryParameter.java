package basics;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PaginationWithQueryParameter {

	@Test
	public void execute() {
		
		RestAssured.given()
				.queryParam("limit", 5)
				.queryParam("skip", 0)
				.queryParam("select", "title,price,category")
			.when()
				.get("https://dummyjson.com/products")
			.then()
				.statusCode(200)
				.body("limit", Matchers.equalTo(5))
				.body("skip", Matchers.equalTo(0))
				.body("products", Matchers.hasSize(5))
				.log().body();
	}
}
