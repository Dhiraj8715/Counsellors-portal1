package in.ashokit.service;

import in.ashokit.dto.CounsellorDto;

public interface CounsellorService {
	
	public CounsellorDto counsellorlogin(String email,String pwd);
	
	public boolean isEmailUnique(String email);
	
	public boolean register(CounsellorDto counsellordto);
	
	
	

}
