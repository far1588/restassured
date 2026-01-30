package file.Utility;

import java.io.IOException;

import java.util.List;

import org.openqa.selenium.devtools.v127.fetch.model.AuthChallengeResponse.Response;

import com.jayway.jsonpath.JsonPath;

import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class JsonUtility {
	FileUtility flib=new FileUtility();
	
	public String getDataOnJsonPath(Response resp,String jsonXpath) {
		List<Object> list=JsonPath.read(resp.asString(), jsonXpath);
		return list.get(0).toString();
	}
	public boolean VerifyDataOnJsonPath(Response resp,String jsonXpath,String expectedData) {
	List<String> list= JsonPath.read(resp.asString(), jsonXpath);
	boolean flag=false;
	for(String str: list) {
		if(str.equals(expectedData)) {
			System.out.println(expectedData+"is available==PASS");
			flag=true;
		}
	}
	if(flag==false) {
		System.out.println(expectedData+"is not available==PASS");
	}
	return flag;
}
	public String getAcessToken() throws IOException {
		  io.restassured.response.Response resp = given()
		  .formParam("client_id", flib.getDataFromPropertiesFile("ClienttID"))
			 .formParam("client_secret",flib.getDataFromPropertiesFile("clientSecret"))
			 .formParam("grant_type", "client_credentials")
			 .when()
			 .post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openin-connect/token");
	 resp.then()
	 .log().all();
	 String token=resp.jsonPath().getString("access_token");
	 return token;
				 
	}
}