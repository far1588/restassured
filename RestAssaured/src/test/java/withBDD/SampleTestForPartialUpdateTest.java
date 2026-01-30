package withBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class SampleTestForPartialUpdateTest {

	@Test
	public void putDataToServer() {
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","mas");
		given()
		.contentType(ContentType.JSON)
		.when()
		.patch("http://49.249.28.218:8091/project/NH_PROJ_23309")
		.then()
		.log().all();
		
	}


}
