package practice;

import java.io.File;



import org.json.simple.JSONObject;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PostReq_via_JSONFileTest3 {

	@Test
	public void postDataToServer() {
		File fileobj=new File("C:\\Users\\DELL\\eclipse-workspace\\RestAssaured\\proj1.json");
		given()
		.contentType(ContentType.JSON)
		.body(fileobj)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	}
}
