package ecommercePauseAndShop;

import static io.restassured.RestAssured.*;


import org.testng.annotations.Test;



public class DeleteCatgory {

	@Test
	public void DeleteCatgory() {
		String token="";
		given().auth().oauth2(token)
		.when()
		.delete("http://PauseAndShop/admin/cat_123")
		.then()
		.log().all();
	}
}

