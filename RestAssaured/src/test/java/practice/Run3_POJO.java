package practice;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class Project1 {

	   String projectName;
	   String projectstatus;
	   int teamSize;
	   List<String> teamMember;
	   ProjectManager1 projectManager;


	    public Project1(String projectName, String projectstatus, int teamSize, List<String> teamMember,
			ProjectManager1 projectManager) {
		super();
		this.projectName = projectName;
		this.projectstatus = projectstatus;
		this.teamSize = teamSize;
		this.teamMember = teamMember;
		this.projectManager = projectManager;
	}
		public void setProjectName(String projectName) {
	        this.projectName = projectName;
	    }
	    public String getProjectName() {
	        return projectName;
	    }
	    
	    public void setProjectstatus(String projectstatus) {
	        this.projectstatus = projectstatus;
	    }
	    public String getProjectstatus() {
	        return projectstatus;
	    }
	    
	    public void setTeamSize(int teamSize) {
	        this.teamSize = teamSize;
	    }
	    public int getTeamSize() {
	        return teamSize;
	    }
	    
	    public void setTeamMember(List<String> teamMember) {
	        this.teamMember = teamMember;
	    }
	    public List<String> getTeamMember() {
	        return teamMember;
	    }
	    
	    public void setProjectManager(ProjectManager1 projectManager) {
	        this.projectManager = projectManager;
	    }
	    public ProjectManager1 getProjectManager() {
	        return projectManager;
	    }
	    
	}
class ProjectManager1 {

	
	   String name;
	   String empID;

	  
		public ProjectManager1(String name, String empID) {
		super();
		this.name = name;
		this.empID = empID;
	}
		public void setName(String name) {
	        this.name = name;
	    }
	    public String getName() {
	        return name;
	    }
	    
	    public void setEmpID(String empID) {
	        this.empID = empID;
	    }
	    public String getEmpID() {
	        return empID;
	    }
	    
	}

public class Run3_POJO {
public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
	List<String> list=new ArrayList<String>();
	list.add("jon");
	list.add("devid");
	list.add("stiiev");
	
	ProjectManager1 pm=new ProjectManager1("sagr","tp520");
	Project1 projectobj=new Project1("dee","created",10,list,pm);
	System.out.println(projectobj.projectName);
	
	ObjectMapper objm=new ObjectMapper();
	objm.writeValue(new File("./Project.json"), projectobj);
}
}
