package basics;

import static org.hamcrest.Matchers.*;

import java.util.concurrent.TimeUnit;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class AssertResponseStatusHeaderTime {

	@Test
	public void execute() {
		
		
		RestAssured.given()
			.queryParam("name", "Tushar")
			.queryParam("role", "sdet")
		.when()
			.get("https://httpbin.org/get")
		.then()
			.statusCode(200)
			.time(lessThan(5000L),TimeUnit.MILLISECONDS)
			.contentType(ContentType.JSON)
			.log().body();
	}
}
