package practiceOtherApp;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class HeroPost {

	@Test
	public void samplePost() {
		
		String obj="{\"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"}";
		
		String postobj="{ \"firstname\" : \"Jimmy\",\r\n"
				+ "    \"lastname\" : \"Brown01\",\r\n"
				+ "    \"totalprice\" : 1110,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2020-01-01\",\r\n"
				+ "        \"checkout\" : \"2020-02-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"}";
						
		String updateobj="{ \"firstname\" : \"Yummy\",\r\n"
				+ "    \"lastname\" : \"Browny\",\r\n"
				+ "    \"totalprice\" : 1110,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2020-01-01\",\r\n"
				+ "        \"checkout\" : \"2020-02-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"}";
						
		String patchobj="{ \"firstname\" : \"James\",\r\n"
				+ "    \"lastname\" : \"Brown\"}";
		
		Response res = given()
		.contentType(ContentType.JSON)
		.body(obj)
		.when()
		.post("https://restful-booker.herokuapp.com/auth");
		res.then().log().all();
	
		Object tokn = res.jsonPath().get("token");
		System.out.println(tokn);
		
		given()
		.contentType(ContentType.JSON)
		.get("https://restful-booker.herokuapp.com/booking")
		.then()
		.log().all();
		
		given()
		.contentType(ContentType.JSON)
		.get("https://restful-booker.herokuapp.com/booking/578")
		.then()
		.log().all();
		
		given()
		.contentType(ContentType.JSON)
		.body(postobj)
		.when()
		.post("https://restful-booker.herokuapp.com/booking")
		.then()
		.log().all();
		
	Response	ress=given()
		.contentType(ContentType.JSON)
		.body(updateobj)
		.when()
		.post("https://restful-booker.herokuapp.com/booking");
		ress.then().log().all();
 
		//Object bookinid = ress.jsonPath().get("bookingid");
		
		given()
		.contentType(ContentType.JSON)
		.body(patchobj)
		.cookie("token",tokn)
		.when()
		.post("https://restful-booker.herokuapp.com/booking/1441")
		.then()
		.log().all();
		System.out.println(tokn);
	}

    
     
	

}
