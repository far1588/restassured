package ninzaHRM;

import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import file.Utility.DataBaseUtility;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

public class EndToEnd2 {
	Random ran=new Random();
	int ranNum = ran.nextInt();
	String ProjectName = "applishious_1"+ranNum;
	@Test
	public void BackEnd() throws SQLException, InterruptedException {
		
		
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","far");
		jsonobj.put("projectName",ProjectName);
		jsonobj.put("status","Created");
		jsonobj.put("teamSize",0);
		
		given()
		.contentType(ContentType.JSON)
		.body(jsonobj.toJSONString())
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	
	//DB
	DataBaseUtility dobj=new DataBaseUtility();
	
	dobj.getDbconnection();
	boolean flag=false;
	 ResultSet result = dobj.executeconSelectQuery("select * from project");
	 while(result.next()) {
		 String pName = result.getString(4);
			if(pName.equals(ProjectName)) {
				System.out.println(pName);
				flag=true;
				break;
			}}
	System.out.println(result);
	dobj.closeDbConnection();
	
	//front end
	WebDriver driver=new ChromeDriver();
	Random ran=new Random();
	int ranNum = ran.nextInt();
	String ProjectName="mangolish_"+ranNum;
	driver.get("http://49.249.28.218:8091/");
	driver.findElement(By.id("username")).sendKeys("rmgyantra");
	driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	driver.findElement(By.xpath("//button[@class='btn btn-primary btn-lg btn-block']")).click();
	Thread.sleep(5000);
	driver.findElement(By.linkText("Projects")).click();
	WebElement sel1 = driver.findElement(By.xpath("//select[@class='form-control']"));
	Select se=new Select(sel1);
	se.selectByValue("projectName");
	driver.findElement(By.xpath("//input[@class='form-control']")).sendKeys(ProjectName);
	String expected = driver.findElement(By.xpath("//tr[@class='tr']/td[2]")).getText();
	if(ProjectName.equalsIgnoreCase(expected)) {
		System.out.println("pass");
	}else
	{
		System.out.println("fail");
	}
//ass.assertEquals(ProjectName, expected);mangolish_1400654722
}
}
	
