package basics;

import java.util.HashMap;
import java.util.Map;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PutToFullyUpdateAResource {

	@Test
	public void putRequest() {
	
		Map<String, Object> payload = new HashMap<String, Object>();
		
		
		payload.put("title", "Updated Title");
		payload.put("body", "Updated Body");
		payload.put("userId", 1);
		
		
		RestAssured.given()
				.contentType(ContentType.JSON)
				.body(payload)
			.when()
				.put("https://jsonplaceholder.typicode.com/posts/1")
			.then()
				.statusCode(200)
				.log().body()
				.body("body", Matchers.equalTo("Updated Body"));
				
				
					
			
		
	}
}
