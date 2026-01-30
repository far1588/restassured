package graphql;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class PostUpdateProject {

	@Test
	public void postUpdateProject() {
		String query="mutation { updateProject( projectId: \"NH_PROJ_9972\" projectName: \"Synchronisation\", teamSize: 0, createdBy: \"John Doe\", createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
		 given()
	       .body(query)
	       .when()
	       .post("http://49.249.28.218:8091/updateProject-graphql")
	       .then().log().all();
	}
}


