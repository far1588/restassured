package com.ninza.hrm.api.projecttest;

import java.io.IOException;
import java.sql.SQLException;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.ninza.hrm.api.baseClass.BaseAPIClass;
import com.ninza.hrm.contants.endpoints.IEndPoint;


import io.restassured.http.ContentType;
import io.restassured.response.Response;


import static io.restassured.RestAssured.*;
import practice.PostRequestTypes.ProjectPojo;

public class ProjectTest extends BaseAPIClass {
  
	String projectName;
	ProjectPojo pobj;
	@Test
	public void createProject() throws Throwable {
		//create an object to pojo class
		String BASEUri=flib.getDataFromPropertiesFile("BASEUri");
		 projectName="asdf_"+jlib.getRandomNumber();
		String expsuchmsg="Successfully Added";
		 pobj=new ProjectPojo(projectName, "Created", "mas", 0);
		//IF YOU WANT TO CAPTURE RESPONSE , U NEED TO USE RESPONSE OBJ
		 Response res = given()
				//common specification from baseclass
				 //spec(specReqobj) this should be very 1st line always
		.spec(specReqobj)
		.body(pobj)
		.when()
		.post(IEndPoint.ADDProj);
		res.then()
		.assertThat().statusCode(201)
		.assertThat().time(Matchers.lessThan(3000L))
		//common specification from baseclass
		.spec(specRespobj)
		.log().all();
		
		//to capture data from response
		String actmsg = res.jsonPath().get("msg");
		Assert.assertEquals(actmsg,expsuchmsg );
		
		//db
		
	boolean	flag=dblib.exectureQueryVerifyAndGetData("select * from project", 4, projectName);
		Assert.assertTrue(flag,"Project in DB is not verified");
		
	}	
		@Test(dependsOnMethods = "createProject")
		public void createDuplicateProjectTest() throws IOException {
			String BASEUri=flib.getDataFromPropertiesFile("BASEUri");
			given()
			.spec(specReqobj)
			.body(pobj)
			.when()
			.post(IEndPoint.ADDProj)
			.then()
			
			.assertThat().statusCode(409)
			.spec(specRespobj)
			.log().all();
		}
		
		
	}
	

