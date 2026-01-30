package typesParameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class QueryParamTest2 {

	@Test
	public void sampleTest() {
		given()
		//.pathParam("projectId", "ty_project29090999")
		.queryParam("teamSize", 10)
		.log().all()
		.when()
		//.get("http://49.249.28.218:8091/project?projectId=ty_project29090999")
		//.get("http://49.249.28.218:8091/project?teamSize=10")
		.get("http://49.249.28.218:8091/project")
		.then()
		.log().all();
		
	}
}


