package in.ashokit.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.dto.EnquiryDto;
import in.ashokit.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {
	
	@Autowired
	private EnquiryService enquiryService;
	
	
	@GetMapping("/enquiry")
	public String addEnquiry(Model model) {
		
		EnquiryDto enquiryDto= new EnquiryDto();
		
		model.addAttribute("enq",enquiryDto);
		
		return "addEnq";
		
	}
	
	@PostMapping("/enquiry")
	public String handleAddEnq(@ModelAttribute ("enq")EnquiryDto enq,HttpServletRequest req,Model model) {
		
		HttpSession session=req.getSession(false);
		if (session == null) {
            return "redirect:/";
        }
		
		Integer cid = (Integer) session.getAttribute("COUNSELLOR_ID");
		if (cid == null) {
	            return "redirect:/";
	        }
	    System.out.println("CID = " + cid);
		
		boolean upsertEnquiry =enquiryService.upsertEnquiry(enq,cid);
		
		if(upsertEnquiry) {
			model.addAttribute("smsg", "Enquiryadded");
		}else {
			model.addAttribute("emsg", " failed to add Enquiry");
			
		}
		
		
		
		return "addEnq";
	}
    
	@GetMapping("/view-enqs")
	public String getEnquiries(HttpServletRequest req,Model model) {
		
		HttpSession session =req.getSession(false);
		if (session == null) {
            return "redirect:/";
        }
		
		Integer cid = (Integer) session.getAttribute("COUNSELLOR_ID");
		if (cid == null) {
            return "redirect:/";
        }
		 System.out.println("COUNSELLOR_ID = " + cid);
		
		List<EnquiryDto>enqList=enquiryService.GetEnquiries(cid);
		
		model.addAttribute("enquiries", enqList);
		
		EnquiryDto searchFormDto= new EnquiryDto();
		model.addAttribute("filterDto", searchFormDto);
		
		
		return "/view-enqs";
		
	
	

}
	@PostMapping("/filter-enqs")
	public String handleEnqsFilter(@ModelAttribute("filterdto") EnquiryDto filterdto,HttpServletRequest req,Model model) {
		
		HttpSession session =req.getSession(false);
		if (session == null) {
            return "redirect:/";
        }
		Integer cid = (Integer) session.getAttribute("COUNSELLOR_ID");
		if (cid == null) {
            return "redirect:/";
        }
		
		List<EnquiryDto> enqList=enquiryService.FilterEnqs(filterdto,cid);
		
		model.addAttribute("enquiries", enqList);

	    model.addAttribute("filterDto", filterdto);
		
		return "view-enqs";
		
	}
	
	@GetMapping("/edit-enquiry")
	public String editEnquiry(@RequestParam("enqId")Integer enqId,Model model) {
		
	EnquiryDto enqDtoObj=enquiryService.getEnquiry(enqId);
	
	model.addAttribute("enq", enqDtoObj);
	
		return "addEnq";
		
	}
}