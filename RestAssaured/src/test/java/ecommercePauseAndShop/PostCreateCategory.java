package ecommercePauseAndShop;

import org.testng.annotations.Test;


import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import pojoclass.Utility.EcommerceCatPojo;


public class PostCreateCategory {

	@Test
	public void PostCreatCategory() {
		String token="ajdshfjkdhfjh154546565";
		EcommerceCatPojo ECobj=new EcommerceCatPojo("Books", "Excellent_Book");
		given()
		.auth().oauth2(token)
		.body(ECobj)
		.contentType(ContentType.JSON)
		.when()
		.post("http://PauseAndShop/admin/Category")
		.then()
		.log().all();
	}
}
