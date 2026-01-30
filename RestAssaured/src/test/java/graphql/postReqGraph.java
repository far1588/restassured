package graphql;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class postReqGraph {
@Test

public void addProject() {
	String query="mutation { addProject( projectName: \"MobilePhone_02\", teamSize: 0, createdBy: \"Far\", createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
       given()
       .body(query)
       .when()
       .post("http://49.249.28.218:8091/addProject-graphql")
       .then().log().all();
       
       
}

}
