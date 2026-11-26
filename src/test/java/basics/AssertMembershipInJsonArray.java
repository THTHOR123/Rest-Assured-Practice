package basics;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class AssertMembershipInJsonArray {

	@Test
	public void execute() {
		
		
		RestAssured.given()
			.when()
				.get("https://dummyjson.com/products/categories")
			.then()
				.statusCode(200)
				.log().body()
				.body("slug", hasItems("beauty","fragrances"))
				.body("$", hasSize(greaterThan(2)));
				
	}
}
