package mockingSolutions;

import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PostMock {

	@Test

	public void addProject() {
	JSONObject Jobj=new JSONObject();
	Jobj.put("debitCardNum", "1234567887654321");
	Jobj.put("cvv", "543");
	Jobj.put("expDate", "28/30");
		
	       given()
	       .body(Jobj)
	       .contentType(ContentType.JSON)
	       .body(Jobj)
	       .when()
	       .post("http://localhost:9999/debitCard")
	       .then().log().all();
	       
	       
	}

	}


