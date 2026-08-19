package in.ashokit.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@Builder
public class DashboardDto {
	
	private String TotalEnquires;
	private String openEnquires;
	private String EnrolledEnquires;
	private String LostEnquires;
	public String getTotalEnquires() {
		return TotalEnquires;
	}
	public void setTotalEnquires(String totalEnquires) {
		TotalEnquires = totalEnquires;
	}
	public String getOpenEnquires() {
		return openEnquires;
	}
	public void setOpenEnquires(String openEnquires) {
		this.openEnquires = openEnquires;
	}
	public String getEnrolledEnquires() {
		return EnrolledEnquires;
	}
	public void setEnrolledEnquires(String enrolledEnquires) {
		EnrolledEnquires = enrolledEnquires;
	}
	public String getLostEnquires() {
		return LostEnquires;
	}
	public void setLostEnquires(String lostEnquires) {
		LostEnquires = lostEnquires;
	}
	

}
