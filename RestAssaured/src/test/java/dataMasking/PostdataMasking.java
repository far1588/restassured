package dataMasking;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import practice.PostRequestTypes.ProjectPojo;

public class PostdataMasking {

	//public static void main(String[] args) {
	@Test
	public void dataMasking() {
	ProjectPojo Pobj=new ProjectPojo("Juicilish011", "Created", "Farheen", 0);
     given()
     .config(RestAssured.config.logConfig(LogConfig.logConfig().blacklistHeader("Transfer-Encoding")))
     .body(Pobj)
     .contentType(ContentType.JSON)
     .when()
     .post("http://49.249.28.218:8091/addProject")
     .then()
     .log().all();

	}

}
