package basics;

import java.util.HashMap;
import java.util.Map;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PatchToPartiallyUpdateAResource {

	@Test
	public void patchRequest() {
		
		Map<String, Object> payload = new HashMap<String, Object>();
		
		payload.put("title", "Partial Update");
		
		
		RestAssured.given()
				.contentType(ContentType.JSON)
				.body(payload)
			.when()
				.patch("https://jsonplaceholder.typicode.com/posts/1")
			.then()
				.statusCode(200)
				.log().body()
				.body("title", Matchers.equalTo("Partial Update"));
	}
}
