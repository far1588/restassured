package jsonschemavalidator;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import practice.PostRequestTypes.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.io.File;



public class JsonSchemaValidatorPost {

	@Test
	public void PostjsonSchemavalidator() {
		
		ProjectPojo pobj=new ProjectPojo("Mongolish_120", "Created", "Abc", 0);
		
		Response resp = given()
		.body(pobj)
		.contentType(ContentType.JSON)
		.when()
		.post("http://49.249.28.218:8091/addProject");
		resp.then().log().all();
		resp.then().body(JsonSchemaValidator.matchesJsonSchema(new File("./src/test/resources/jsonschema.json")));
	//	resp.then().body("msg",Matchers.instanceOf(StringClass()));
	}
}
