package cookies;

import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;

public class PassingCookiesTest {

	@Test
	public void cookies() {
		given()
		.cookie("Username","masiha")
		.log().all()
		.when().get("http://49.249.28.218:8091/addProject/NH_PROJ_24594")
		.then().log().all();
		
	}
}
