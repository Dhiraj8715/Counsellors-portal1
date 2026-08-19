package in.ashokit.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Enquiry {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer EnquiriesId;
	
	private String name;
	
	private Long phno;
	
	private String classmode;
	
	private String coursemode;
	
	private String enqStatus;
	
	
	@CreationTimestamp
	private LocalDate createdAt;
	@UpdateTimestamp
	private LocalDate updatedAt;
	
	
	
	@ManyToOne
	@JoinColumn(name = "counsellor_id")
	private Counsellor counsellor;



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



	public Counsellor getCounsellor() {
		return counsellor;
	}



	public void setCounsellor(Counsellor counsellor) {
		this.counsellor = counsellor;
	}



	public String getClassmode() {
		return classmode;
	}



	public void setClassmode(String classmode) {
		this.classmode = classmode;
	}



	public LocalDate getCreatedAt() {
		return createdAt;
	}



	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}



	public LocalDate getUpdatedAt() {
		return updatedAt;
	}



	public void setUpdatedAt(LocalDate updatedAt) {
		this.updatedAt = updatedAt;
	}

}
