package ecommercePauseAndShop;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoclass.Utility.EcommerceSubCatPojo;

public class PatchSubCategory {

	@Test
	public void PatchSubCategory() {
		String token="";
		EcommerceSubCatPojo ESobj=new EcommerceSubCatPojo("Harry Potter and the Prisoner of Azkaban", "fantasy");
		given().auth().oauth2(token)
		.body(ESobj)
		.contentType(ContentType.JSON)
		.when()
		.patch("http://PauseAndShop/admin/subcat_123")
		.then()
		.log().all();
	}
}



