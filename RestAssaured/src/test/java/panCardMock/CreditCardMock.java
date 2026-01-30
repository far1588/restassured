package panCardMock;

import org.apache.commons.lang3.StringUtils;

import com.jayway.jsonpath.JsonPath;

import spark.Spark;

public class CreditCardMock {
	
	public static void main(String[] args) {
		//to run the mocking solution on this port number
		Spark.port(6666);
		//this syntax
		Spark.post("/credit-card", (req,res)->{
			String response="";
			String card=JsonPath.read(req.body().toString(),"$.creditcard");
			//if(card.equals("1234567896")) {
			if(StringUtils.equalsAny(card, "1234567891235","136547896555")) {
				response="{\"status\":\"Payment success\"}";
				res.status(200);
			}
			else {
				response="{\"status\":\"Payment failed\"}";
				res.status(404);
			}
			res.type("application/json");
			return response;
		});
		System.out.println("==Running....====");
	}

}
