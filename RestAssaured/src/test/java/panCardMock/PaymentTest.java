package panCardMock;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;



import static io.restassured.RestAssured.*;

public class PaymentTest {

	@Test
	public void sampleTest() {
		JSONObject obj=new JSONObject();
		obj.put("creditcard", "1234567891235");
		obj.put("cvv", "123");
		obj.put("cardName", "dee");
		
				given()
				.body(obj)
				//.contentType(ContentType.JSON)
				.when()
				.post("http://localhost:8886/credit-card")
				.then().log().all();
				
	}
}
