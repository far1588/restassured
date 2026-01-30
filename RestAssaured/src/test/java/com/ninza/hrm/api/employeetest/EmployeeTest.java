package com.ninza.hrm.api.employeetest;

import static io.restassured.RestAssured.given;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import file.Utility.DataBaseUtility;
import io.restassured.http.ContentType;

import pojoclass.Utility.EmployePojo;
import practice.PostRequestTypes.ProjectPojo;

public class EmployeeTest {
	String projectName;
	@Test
	public void addEmployeeTest() throws SQLException {
		//create adn object to pojo class
		Random random=new Random();
		int ranNum=random.nextInt(5000);
		String userName="user"+ranNum;
		 projectName="jio_"+ranNum;
		//api-1-> add a project in side server
		ProjectPojo pobj=new ProjectPojo(projectName, "Created", "mas", 0);
		 given()
				.contentType(ContentType.JSON)
				.body(pobj)
				.when()
				.post("http://49.249.28.218:8091/addProject")
				.then()
				.log().all();
		 
		 //api-1-> add employee to same project
		 EmployePojo empobj=new EmployePojo("Professor","24/04/1938","dee@gmail.com",userName,18,"1236549875",projectName,"Role",userName);
			given()
			.contentType(ContentType.JSON)
			.body(empobj)
			.when()
			.post("http://49.249.28.218:8091/employees")
			.then()
			.assertThat().contentType(ContentType.JSON)
			.assertThat().statusCode(201)
			.and()
			.time(Matchers.lessThan(3000L))
			.log().all();
			
			//DB
			DataBaseUtility Dobj=new DataBaseUtility();
			Dobj.getDbconnection();
			boolean flag=false;
			 ResultSet result = Dobj.executeconSelectQuery("select * from employee");
			 while(result.next()) {
				 //data valable in th column in mysql
				// String pName = result.getString(5);
					if(result.getString(4).equals(userName)) {
						//System.out.println(pName);
						System.out.println(userName);
						flag=true;
						break;
					}}
			//System.out.println(result);
			Dobj.closeDbConnection();
			Assert.assertEquals(flag, "Employee in DB is not verified");
		}	
			
			@Test
			public void addEmplyeeWithoutEmailTest() {
				//create adn object to pojo class
				Random random=new Random();
				int ranNum=random.nextInt();
				String userName="user"+ranNum;
				 projectName="jio_"+ranNum;
				//api-1-> add a project in side server
				ProjectPojo pobj=new ProjectPojo(projectName, "Created", "mas", 0);
				 given()
						.contentType(ContentType.JSON)
						.body(pobj)
						.when()
						.post("http://49.249.28.218:8091/addProject")
						.then()
						.log().all();
				 
				 //api-1-> add employee to same project
				 EmployePojo empobj=new EmployePojo("Professor","24/04/1938","",userName,18,"1236549875",projectName,"Role",userName);
					given()
					.contentType(ContentType.JSON)
					.body(pobj)
					.when()
					.post("http://49.249.28.218:8091/employees")
					.then()
					.assertThat().contentType(ContentType.JSON)
					.assertThat().statusCode(500)
					
					.log().all();
					
					
					
			}
		
	}

