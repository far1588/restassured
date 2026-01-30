package ecommercePauseAndShop;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import pojoclass.Utility.EcommerceSubCatPojo;

public class PostSubCategory {

	@Test
	public void PostSubCategory() {
		String token="";
		EcommerceSubCatPojo ESobj=new EcommerceSubCatPojo("HarryPotter", "contemporary fantasy");
		given().auth().oauth2(token)
		.body(ESobj)
		.contentType(ContentType.JSON)
		.when()
		.post("http://PauseAndShop/admin/Category")
		.then()
		.log().all();
	}
}


