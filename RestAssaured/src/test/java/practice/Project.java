package practice;

import java.util.List;

public class Project {

	String Projname;
	String Projstatus;
	List<String> teammembers;
	ProjectManager pmobj;
	public Project(String projname, String projstatus, List<String> teammembers, ProjectManager pmobj) {
	
		Projname = projname;
		Projstatus = projstatus;
		this.teammembers = teammembers;
		this.pmobj = pmobj;
	}
	/**
	 * @return the projname
	 */
	public String getProjname() {
		return Projname;
	}
	/**
	 * @param projname the projname to set
	 */
	public void setProjname(String projname) {
		Projname = projname;
	}
	/**
	 * @return the projstatus
	 */
	public String getProjstatus() {
		return Projstatus;
	}
	/**
	 * @param projstatus the projstatus to set
	 */
	public void setProjstatus(String projstatus) {
		Projstatus = projstatus;
	}
	/**
	 * @return the teammembers
	 */
	public List<String> getTeammembers() {
		return teammembers;
	}
	/**
	 * @param teammembers the teammembers to set
	 */
	public void setTeammembers(List<String> teammembers) {
		this.teammembers = teammembers;
	}
	/**
	 * @return the pmobj
	 */
	public ProjectManager getPmobj() {
		return pmobj;
	}
	/**
	 * @param pmobj the pmobj to set
	 */
	public void setPmobj(ProjectManager pmobj) {
		this.pmobj = pmobj;
	}
	
	
}
