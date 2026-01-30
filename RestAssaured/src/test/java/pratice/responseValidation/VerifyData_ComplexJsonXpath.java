package pratice.responseValidation;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class VerifyData_ComplexJsonXpath {

	@Test
	public void sampleTest() {
		Response resp = given()
		.get("http://49.249.28.218:8091/projects-paginated");
		
//		resp.then()
//		.log().all();
		//JSONPATH is class, read is a method,convert respsonse into string, capture project name
	List<String>	list =JsonPath.read(resp.asString(),"content[*].projectName");
		for(String data:list) {
			System.out.println(data);
			//condition - if projectname is there display project id
			List<String>	list1 =JsonPath.read(resp.asString(),"content[*].[?(@.projectName=='timetravelermonion22000')].projectId");
			 
			String actprojectId=list1.get(0);
			//i cannot us testng assertion as i am extracting data from response
			Assert.assertEquals(actprojectId, "ty_project29090999");
		}
		
		}
}
