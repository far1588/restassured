package withoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class sampleTestForCompleteUpdatetest {

	@Test
	public void putDataToServer() {
		//creating json obj
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","MANGONO");
		jsonobj.put("projectName","range_108");
		jsonobj.put("status","created");
		jsonobj.put("teamSize",0);
		
		//preconditions
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jsonobj.toJSONString());
		
		Response res = req.put("http://49.249.28.218:8091/project/NH_PROJ_23309");
		res.then().log().all();
		res.then().assertThat().statusCode(200);
		
	}
}
