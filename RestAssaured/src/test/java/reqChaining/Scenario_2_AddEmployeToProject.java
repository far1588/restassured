package reqChaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.Utility.EmployeePOJO;
import practice.PostRequestTypes.ProjectPojo;

public class Scenario_2_AddEmployeToProject {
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
	.and()
	.assertThat().body("msg",Matchers.equalTo("successfully added"))
	.log().all();
	//capture project name from the response
	String projectName = resp.jsonPath().get("projectName");
	System.out.println(projectName);
	//api-2 add employee to same project
	//String designation, String dob, String email, String empName, double experience,
	//String mobileNo, String project, String role, String username
	EmployeePOJO empobj= new EmployeePOJO("teacher", "24/04/1993", "deepi@gmail.com", "user_"+ranNum, 18,"2356458965", projectName, "Role_Employee", "user_"+ranNum);
	given()
		.contentType(ContentType.JSON)
		.body(empobj)
	.when()
		.post("http://49.249.28.218:8091/addProject")
       .then()
       .assertThat().statusCode(201)
       .log().all();
	
	
	
	
	
	
	
	
	
}
}