package ecommercePauseAndShop;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoclass.Utility.EcommerceCatPojo;


public class UpdateCategory {

	@Test
	public void PatchCategory() {
		String token="";
		EcommerceCatPojo ECobj=new EcommerceCatPojo("Books", "okkish_Book");
		given().auth().oauth2(token)
		.body(ECobj)
		.contentType(ContentType.JSON)
		.when()
		.patch("PauseAndShop/admin/cat_123")
		.then()
		.log().all();
	}
}


