package in.ashokit.service;

import java.util.List;

import in.ashokit.dto.DashboardDto;
import in.ashokit.dto.EnquiryDto;

public interface EnquiryService {

	public DashboardDto getDashboardInfo(Integer counsellorId);

	public boolean upsertEnquiry(EnquiryDto enqDto, Integer counsellorId);

	public List<EnquiryDto> GetEnquiries(Integer counsellorId);

	public List<EnquiryDto> FilterEnqs(EnquiryDto filterDto, Integer counsellorId);

	public EnquiryDto getEnquiry(Integer enqid);

}
