package com.ninza.hrm.api.baseClass;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import file.Utility.DataBaseUtility;
import file.Utility.FileUtility;
import file.Utility.JavaUtility;
import static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import practice.PostRequestTypes.ProjectPojo;

public class BaseAPIClass {


	public JavaUtility jlib=new JavaUtility();
	public FileUtility flib=new FileUtility();
	public DataBaseUtility dblib=new DataBaseUtility();
	//to use in every api tc to be used in every tc
	public static RequestSpecification specReqobj;
	public static ResponseSpecification specRespobj;
	
	@BeforeSuite
	public void configBS() throws SQLException, IOException {
		dblib.getDbconnection();
		System.out.println("===connect to DB====");
		RequestSpecBuilder builder=new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
		builder.setBaseUri(flib.getDataFromPropertiesFile("BASEUri"));
		specReqobj=builder.build();
		
		ResponseSpecBuilder resBuilder= new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		specRespobj=resBuilder.build();
	}
	
	@AfterSuite
	public void configAS() {
		dblib.closeDbConnection();
		System.out.println("====DISCONNECT DB====");
	}
}
//use in configBS
//builder.setAuth(basic("username","password"));
//	builder.addHeader("", "");