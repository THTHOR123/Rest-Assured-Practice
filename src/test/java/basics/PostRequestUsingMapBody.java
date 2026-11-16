package basics;

import java.util.HashMap;
import java.util.Map;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PostRequestUsingMapBody {

	@Test
	public void PostUsingMap() {
		
		Map<String, Object> requestBody = new HashMap<String, Object>();
		
		requestBody.put("title", "Learning rest Assured");
		requestBody.put("body", "My First Post Request");
		requestBody.put("userId", 1);
		
		given()
			.contentType(ContentType.JSON)
			.body(requestBody)
		.when()
			.post("https://jsonplaceholder.typicode.com/posts")
		.then()
			.statusCode(201)
			.log().body()
			.body("title", Matchers.equalTo("Learning rest Assured"))
			.body("id", Matchers.notNullValue());
		
	}
}
