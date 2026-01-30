package practice_serialization;

public class Project {
private String projectName;
private String createBy;
private int teamSize;
private String status;

private Project() {}

public Project(String projectName, String createBy, int teamSize, String status) {
	super();
	this.projectName = projectName;
	this.createBy = createBy;
	this.teamSize = teamSize;
	this.status = status;
}

/**
 * @return the projectName
 */
public String getProjectName() {
	return projectName;
}

/**
 * @param projectName the projectName to set
 */
public void setProjectName(String projectName) {
	this.projectName = projectName;
}

/**
 * @return the createBy
 */
public String getCreateBy() {
	return createBy;
}

/**
 * @param createBy the createBy to set
 */
public void setCreateBy(String createBy) {
	this.createBy = createBy;
}

/**
 * @return the teamSize
 */
public int getTeamSize() {
	return teamSize;
}

/**
 * @param teamSize the teamSize to set
 */
public void setTeamSize(int teamSize) {
	this.teamSize = teamSize;
}

/**
 * @return the status
 */
public String getStatus() {
	return status;
}

/**
 * @param status the status to set
 */
public void setStatus(String status) {
	this.status = status;
}


}
