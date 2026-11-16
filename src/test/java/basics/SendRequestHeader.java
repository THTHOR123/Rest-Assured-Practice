package basics;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class SendRequestHeader {

	@Test
	public void sendRequestHeader() {
		
		baseURI = "https://httpbin.org";
		
		given()
			.header("X-Request-Source", "sdet-kit")
		.when()
			.get("/headers")
		.then()
			.log().body()
			.statusCode(200)
			.body("headers.'X-Request-Source'",equalTo("sdet-kit"));
		
	}
}
