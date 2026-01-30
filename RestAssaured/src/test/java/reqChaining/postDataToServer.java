package reqChaining;

import java.util.Random;



import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import practice.PostRequestTypes.ProjectPojo;

import static io.restassured.RestAssured.*;

public class postDataToServer {

	@Test
	public void postDataToServer() {
	//create an object to Pojo class
	Random random=new Random();
		int	ranNum=random.nextInt(5000);
	//api-1- add a project in side server
	ProjectPojo pobj= new ProjectPojo("madhoor1"+ranNum,"Completed","Masiha",10);
	
	
	 Response resp = given()
			 			.contentType(ContentType.JSON)
			 			.body(pobj)
			 		.when()
			 			.post("http://49.249.28.218:8091/addProject");
	resp.then()
	.assertThat().statusCode(201)
	.log().all();
	//capture project name from the response
	String projectID = resp.jsonPath().get("projectId");
	System.out.println(projectID);
	//api-2 delete project
	given()
	.delete("http://49.249.28.218:8091/project/"+projectID)
	.then()
	.log().all();
	
}
}