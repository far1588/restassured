package typesParameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class ParamParamTest {
	@Test
	public void sampleTest() {
		given()
		.param("teamSize", 10)
		.log().all()
		.when()
		.get("http://49.249.28.218:8091/project")
		
		//.post("http://49.249.28.218:8091/project")
		.then()
		.log().all();
		
	}
}

