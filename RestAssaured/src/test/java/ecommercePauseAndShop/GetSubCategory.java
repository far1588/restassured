package ecommercePauseAndShop;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;


public class GetSubCategory {
	@Test
	public void GetSubCategory() {
		String token="";
		given().auth().oauth2(token)
		.when()
		.get("http://PauseAndShop/admin/subcat_123")
		.then()
		.log().all();
	}
}


