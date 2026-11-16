package basics;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PostRequest {

	
	@Test
	public void postToCreateRequest() {
		
		String requestBody = """
				{
					"title":"Learning Rest Assured",
					"body" : "My first post request",
					"userId" : 1
				}
				""";
		
		
		given()
			.contentType(ContentType.JSON)
			.body(requestBody)
		.when()
			.post("https://jsonplaceholder.typicode.com/posts")
		.then()
			.statusCode(201)
			.log().body()
			.body("title", Matchers.equalTo("Learning Rest Assured"))
			.body("body", Matchers.equalTo("My first post request"));
	}
}

