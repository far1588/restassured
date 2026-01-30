package pratice.responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;import java.lang.reflect.Array;
import java.util.ArrayList;

public class VerifyResponseBody_Vai_JsonPath {

	@Test
	public void sampleTest1(){
		Response resp = given()
		.get("http://49.249.28.218:8091/projects-paginated");
		resp.then()
		.log().all();
		//assertion
		resp.then().assertThat().body("numberOfElements",Matchers.greaterThanOrEqualTo(20));
		resp.then().assertThat().body("pageable.sort.unsorted",Matchers.equalTo(true) );
		resp.then().assertThat().body("content[0].projectId", Matchers.equalTo("projName"));
		
		//go to site24x7.com/tools/json-path-evaluator.html paste ur respose payload 
		//to get all project id
	ArrayList<String>	lst=resp.jsonPath().get("content.projectName");
	System.out.println(lst);
		//in get() no need to start for ./ as it knows it should start from root object where ever using jsonpath
//		int data = resp.jsonPath().get("numberOfElements");
//		System.out.println(data);
		
		//get this from json path - response body
//		boolean data1=resp.jsonPath().get("pageable.sort.unsorted");
//		System.out.println(data1);
		
//		String data3=resp.jsonPath().get("content[0].projectId");
//		System.out.println(data3);
	}
}
