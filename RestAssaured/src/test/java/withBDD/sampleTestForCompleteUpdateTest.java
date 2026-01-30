package withBDD;

import org.json.simple.JSONObject;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class sampleTestForCompleteUpdateTest {

	@Test
	public void putDataToServer() {
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","far");
		jsonobj.put("projectName","kar");
		jsonobj.put("status","Created");
		jsonobj.put("teamSize",0);
		
		given()
		.contentType(ContentType.JSON)
		.body(jsonobj.toJSONString())
		.when()
		.put("http://49.249.28.218:8091/project/NH_PROJ_23309")
		.then()
		.assertThat().statusCode(200)
		.log().all();
	}
	
}
