package basics;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class DeleteAResource {

	@Test
	public void deleteResource() {
		
		RestAssured.given()
				.when()
					.delete("https://jsonplaceholder.typicode.com/posts/1")
				.then()
					.statusCode(200);
		
		
		System.out.println("Delete Executed Successfully");
	}
}
