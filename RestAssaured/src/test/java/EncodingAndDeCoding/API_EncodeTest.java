package EncodingAndDeCoding;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class API_EncodeTest {

	@Test
	public void sampleTest() {
		given()
		.auth().preemptive().basic("rmgyantra", "rmgy@9999")
		.log().all()
		.when()
		.get()
		.then().log().all();
	}
}
