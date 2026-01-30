package ecommercePauseAndShop;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;


public class DeleteSubCategory {

	@Test
	public void DeleteSubCategory() {
		String token="";
		given().auth().oauth2(token)
		.when()
		.delete("http://PauseAndShop/admin/subcat_123")
		.then()
		.log().all();
	}
}

