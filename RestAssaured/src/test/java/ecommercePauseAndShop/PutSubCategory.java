package ecommercePauseAndShop;

import static io.restassured.RestAssured.*;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import pojoclass.Utility.EcommerceSubCatPojo;

public class PutSubCategory {

	@Test
	public void PutSubCategory() {
		String token="";
		EcommerceSubCatPojo ESobj=new EcommerceSubCatPojo("Harry Potter and the Chamber of Secrets", "fantasy");
		given().auth().oauth2(token)
		.body(ESobj)
		.contentType(ContentType.JSON)
		.when()
		.patch("PauseAndShop/admin/subcat_123")
		.then()
		.log().all();
	}
}
