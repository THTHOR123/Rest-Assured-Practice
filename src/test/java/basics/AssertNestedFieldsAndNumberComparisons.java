package basics;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class AssertNestedFieldsAndNumberComparisons {

	@Test
	public void execute() {
		
		RestAssured.baseURI = "https://restful-booker.herokuapp.com";
		
		RestAssured.given()
			.when()
				.get("/booking/1")
			.then()
				.statusCode(200)
				.log().body()
				.body("bookingdates.checkin", notNullValue())
				.body("totalprice", greaterThan(0))
				.body("depositpaid", anyOf(equalTo(true), equalTo(false)));
	}
}
