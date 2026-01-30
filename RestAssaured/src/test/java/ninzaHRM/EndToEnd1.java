package ninzaHRM;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Set;

import org.hamcrest.Matchers;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.mysql.jdbc.Driver;

import file.Utility.DataBaseUtility;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;

public class EndToEnd1 {

	public static void main(String[] args) throws InterruptedException, Throwable {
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
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
	
		
		driver.findElement(By.name("projectName")).sendKeys(ProjectName);
		driver.findElement(By.name("createdBy")).sendKeys("masiha");
	
		WebElement sel =driver.findElement(By.xpath("(//select[@name='status'])[2]"));
		Select s=new Select(sel);
				s.selectByValue("Created");
				Thread.sleep(1000);
				driver.findElement(By.xpath("//input[@value='Add Project']")).click();
				Thread.sleep(1000);
		driver.quit();
		
		//backend
		
		Response resp= given()
		.get("http://49.249.28.218:8091/project?projectName="+ProjectName);
		resp.then().log().all();
	resp.then().assertThat().body("projectName", Matchers.equalTo(ProjectName));
	
	//db
	DataBaseUtility Dobj=new DataBaseUtility();
	Dobj.getDbconnection();
	boolean flag=false;
	 ResultSet result = Dobj.executeconSelectQuery("select * from project");
	 while(result.next()) {
		 String pName = result.getString(4);
			if(pName.equals(ProjectName)) {
				System.out.println(pName);
				flag=true;
				break;
			}}
	System.out.println(result);
	Dobj.closeDbConnection();
	
//	boolean flag=false;
//	com.mysql.cj.jdbc.Driver driverRef= new Driver();
//	DriverManager.registerDriver(driverRef);
//	Connection con=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
//	 ResultSet result = con.createStatement().executeQuery("select * from project");
//	while(result.next()) {
//		if(result.getString(4).equals(ProjectName)) {
//			flag=true;
//			break;
//		}
//	}
//	con.close();
//	Assert.assertTrue("Project is DB is not verified", flag);
//	}
	
	 }}
