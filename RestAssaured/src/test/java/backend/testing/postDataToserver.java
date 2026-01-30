package backend.testing;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import practice.PostRequestTypes.ProjectPojo;

import static io.restassured.RestAssured.*;

public class postDataToserver {

	@Test
	public void postDataToServer() {
		Random random=new Random();
		int ranNum= random.nextInt(5000);
		//api add a project inside server
		ProjectPojo Pobj=new ProjectPojo("Airtel_"+ranNum,"created","Mas",10);
		Response resp=
		given()
		.contentType(ContentType.JSON)
		.body(Pobj)
		.when()
		.post("http://49.249.28.218:8091/addProject");
		resp.then()
		.assertThat().statusCode(201)
		.log().all();
		
//		//capture project name from the response
//		 Object projectID = resp.jsonPath().get(ProjectID);
//		 System.out.println(ProjectID);
		//API to delete Project
//		 given()
//		 .delete("http://49.249.28.218:8091/Project/"+ProjectID)
//		 .then
	}
}
