package basics;

import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SearchEndpointWithQueryParameter {

	@Test
	public void execute() {
		
		Response response = RestAssured.given()
			.queryParam("q", "phone")
		.when()
			.get("https://dummyjson.com/products/search")
		.then()
			.statusCode(200)
			.body("products", hasSize(greaterThan(0)))
			.body("total", greaterThanOrEqualTo(0))
			.log().body()
			.extract().response();
		
		
		int total = response.jsonPath().getInt("total");
		int productSize = response.jsonPath().getList("products").size();
		
		Assert.assertTrue(productSize<=total, "Returned product count should not exceed total count");
	}
}
