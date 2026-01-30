package graphql;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class PostGetProjByProjID {

	@Test
	public void postGetProjByProjID() {
		String query="{ findProject(projectId:\"NH_PROJ_9972\"){ projectId projectName status createdBy teamSize } }";
		 given()
	       .body(query)
	       .when()
	       .post("http://49.249.28.218:8091/getProjectByProjectId")
	       .then().log().all();
	}
}
