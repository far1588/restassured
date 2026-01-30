package pratice.responseValidation;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class VerigyResponseHeaderTest {

	@Test
	public void verigyHeader() {
		given()
		.get("http://49.249.28.218:8091/projects")
		.then().log().all();
	}
}
