package basics;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class AssertJsonArray {

	@Test
	public void execute() {
		
		
		RestAssured.given()
			.when()
				.get("https://jsonplaceholder.typicode.com/users")
			.then()
				.statusCode(200)
				.body("$", Matchers.hasSize(10))
				.body("name", Matchers.hasItem("Leanne Graham"))
				.log().body();
		
		
	}
}
