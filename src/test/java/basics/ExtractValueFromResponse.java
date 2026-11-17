package basics;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ExtractValueFromResponse {

	@Test
	public void extractResponse() {
		
		String payload = """
				{
					"title" : "Extract Data",
					"userId" : 3
				}
				""";
		
		
		int id = RestAssured.given()
					.contentType(ContentType.JSON)
					.body(payload)
				.when()
					.get("https://jsonplaceholder.typicode.com/posts/1")
				.then()
					.statusCode(200)
					.log().body()
					.extract()
						.path("id");
			
			System.out.println("Extracted Data : "+id);
	}
}
