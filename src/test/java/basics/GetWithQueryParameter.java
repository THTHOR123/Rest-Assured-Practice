package basics;

import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class GetWithQueryParameter {

	@Test
	public void queryParameter() {
		
		given()
			.queryParam("postId",1)
		.when()
			.get("https://jsonplaceholder.typicode.com/comments")
		.then()
			.log().body()
			.statusCode(200)
			.body("$", hasSize(greaterThan(0)))
			.body("postId", everyItem(equalTo(1)));
		
	}
}
