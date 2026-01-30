package file.Utility;


import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DataBaseUtility {
	static Connection con;
	static ResultSet result=null;
	FileUtility flib=new FileUtility();
	
public void getDbconnection(String url,String username,String password) throws SQLException {
	//Driver driverRef;
try {
	Driver driver=new Driver();
	DriverManager.registerDriver(driver);
  con = DriverManager.getConnection(url, username, password);
}
catch(Exception e) {
}
}
public void getDbconnection() throws SQLException {
	
try {
	Driver driver=new Driver();
	DriverManager.registerDriver(driver);
  con = DriverManager.getConnection(flib.getDataFromPropertiesFile("DBUri"), flib.getDataFromPropertiesFile("DB_Username"), flib.getDataFromPropertiesFile("DB_Password"));
}
catch(Exception e) {
}
}
public void closeDbConnection() {
	try {
		con.close();
	}
	catch(Exception e) {
}
}
public ResultSet executeconSelectQuery(String query) {
	ResultSet result=null;
	try {
		Statement stat = con.createStatement();
		 result=stat.executeQuery(query);
	}
	catch(Exception e) {
}
return result;
}
public boolean exectureQueryVerifyAndGetData(String query,int columnIndex,String expectedData) throws SQLException {
	boolean flag=false;
	 result = con.createStatement().executeQuery(query);
	
	while(result.next()) {
		if(result.getString(columnIndex).equals(expectedData)) {
			flag=true;
			break;
		}
		
	}
	if(flag) {
		System.out.println(expectedData+"data verified in data base table");
		return true;
	}else {
		System.out.println(expectedData+"data not verified in data base table");
		return false;
	}
}
public int executeNonselectQuery(String query) {
	int result=0;
	try {
		 Statement stat = con.createStatement();
		 result =stat.executeUpdate(query);
	}
	catch(Exception e) {
	}
		return result;
	}
}
