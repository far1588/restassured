package graphql;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class PostGetAllProjects {

	@Test
	public void getAllProject() {
		String query="{ getAllProjects{ projectId projectName status } }";
		 given()
	       .body(query)
	       .when()
	       .post("http://49.249.28.218:8091/getAll")
	       .then().log().all();
	       
	       
	}

	}
	

