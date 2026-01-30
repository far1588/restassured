package ecommercePauseAndShop;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import pojoclass.Utility.EcommerceCatPojo;


public class GetCategory {
	@Test
	public void GetCategory() {
		String token="";
		given().auth().oauth2(token)
		.when()
		.get("http://PauseAndShop/admin/cat_123")
		.then()
		.log().all();
	}
}


