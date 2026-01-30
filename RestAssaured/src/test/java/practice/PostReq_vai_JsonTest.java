package practice;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostReq_vai_JsonTest {

	@Test
	public void postDataToServer() {
		JSONObject jsonObj= new JSONObject();
		
		jsonObj.put("createdBy", "farh12");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize",0);
		jsonObj.put("projectName", "chocolatecake2013");
		
		
		
		Response res = given()
		.contentType(ContentType.JSON)
		.body(jsonObj)
		.when()
		.post("http://49.249.28.218:8091/addProject");
	   // .prettyPeek()
		
	//	.then()
	//	.assertThat().statusCode(201)
	//	.log().all();
		 System.out.println(res.asString());
	}
}

