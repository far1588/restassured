package uploadImage;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import java.io.File;

public class UploadImageTest {
	
	@Test
	public void uploadImage() {
	    given()
	    .multiPart(new File("./src/test/resources/disneyPrincess.jpg"))
	    .when().post("http://postman-echo.com/post")
	    .then().log().all();
	}

}
