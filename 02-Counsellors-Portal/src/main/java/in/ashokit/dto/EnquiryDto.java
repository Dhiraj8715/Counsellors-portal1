package in.ashokit.dto;

import lombok.Data;

@Data
public class EnquiryDto {
	
	
   private Integer EnquiriesId;
	
	private String name;
	
	private Long phno;
	
	private String classmode;
	
	private String coursemode;
	
	private String enqStatus;

	public Integer getEnquiriesId() {
		return EnquiriesId;
	}

	public void setEnquiriesId(Integer enquiriesId) {
		EnquiriesId = enquiriesId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhno() {
		return phno;
	}

	public void setPhno(Long phno) {
		this.phno = phno;
	}

	public String getClassmode() {
		return classmode;
	}

	public void setClassmode(String classmode) {
		this.classmode = classmode;
	}

	public String getCoursemode() {
		return coursemode;
	}

	public void setCoursemode(String coursemode) {
		this.coursemode = coursemode;
	}

	public String getEnqStatus() {
		return enqStatus;
	}

	public void setEnqStatus(String enqStatus) {
		this.enqStatus = enqStatus;
	}
	

}
