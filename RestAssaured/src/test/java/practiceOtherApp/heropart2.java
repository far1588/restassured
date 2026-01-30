package practiceOtherApp;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.HashMap;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class heropart2 {
	@Test
	public void samplePost() {
		
//		JSONObject jobj=new JSONObject();
//		jobj.put("firstname","James");
//		jobj.put("lastname","Brown");
//String patchobj="{ \"firstname\" : \"James\",\r\n"
//	+ "    \"lastname\" : \"Brown\"}";
//HashMap jobj=new HashMap();
//jobj.put("firstname","James");
//jobj.put("lastname","Brown");
File file=new File("C:\\Users\\DELL\\eclipse-workspace\\RestAssaured\\testdata\\hero.json");
given()
.contentType(ContentType.JSON)
//.accept(ContentType.JSON)
.body(file)
.cookie("token","a67d26270e288f5")
.when()
.patch("https://restful-booker.herokuapp.com/booking/781")
.then()
.log().all();

//    Response ress = given()
//    .contentType(ContentType.JSON)
//    .cookie("token","12f45fca32cf18a")
//    .body(file)
//    .when()
//    .delete("https://restful-booker.herokuapp.com/booking/35");
//    ress.then().log().all();
//   ress.then().assertThat().statusCode(201);
    

	}
}
