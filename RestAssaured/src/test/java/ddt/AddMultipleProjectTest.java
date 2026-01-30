package ddt;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import file.Utility.ExcelUtility;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class AddMultipleProjectTest {

	@Test(dataProvider="getData")
	public void sampleTest(String pName,String status){
		String reqBody="{\r\n"
				+ "  \"createdBy\": \"string\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
	
		given()
		.contentType(ContentType.JSON)
		//to create request body u can create by pojo class or hashmap or string variable thr r multiple ways
		.body(reqBody)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.log().all();
	}
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		ExcelUtility eLib=new ExcelUtility();
		int count =eLib.getRowcount("project");
		Object[][] objarr=new Object[count][2];
		
		for(int i=0;i<count;i++) {
			objarr[i][0]=eLib.getDataFromExcel("project", i+1, 0);
					objarr[i][1]=eLib.getDataFromExcel("project", i+1, 1);
		}	
		return objarr;
	}
	
}



//objarr[0][0]="airindiana_1";
//objarr[0][1]="Created";
//
//objarr[1][0]="airindiana_2";
//objarr[1][1]="Created";
//
//objarr[2][0]="airindiana_3";
//objarr[2][1]="Created";