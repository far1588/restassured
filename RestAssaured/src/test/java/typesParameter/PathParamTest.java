package typesParameter;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PathParamTest {

	@Test
	public void sampleTest() {
		given()
	//	.contentType(ContentType.JSON)
		.pathParam("projectId", "ty_project29090999")
		.log().all()
		.when()
		.get("http://49.249.28.218:8091/{projectId}")
		.then()
		.log().all();
		
	}
}
