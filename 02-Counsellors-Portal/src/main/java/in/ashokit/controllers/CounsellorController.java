package in.ashokit.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.dto.CounsellorDto;
import in.ashokit.dto.DashboardDto;
import in.ashokit.service.CounsellorService;
import in.ashokit.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorController {

	@Autowired
	private CounsellorService counsellorservice;

	@Autowired
	private EnquiryService enqService;

	// This methood for handling login page
	@GetMapping("/")
	public String index(Model model) {

		CounsellorDto counsellorDto = new CounsellorDto();
		model.addAttribute("counsellor", counsellorDto);

		return "index";

	}

	// This method for handle login request
	@PostMapping("/login")
	public String handleLogin(CounsellorDto counsellor, HttpServletRequest request, Model model) {

		CounsellorDto dto = counsellorservice.counsellorlogin(counsellor.getEmail(), counsellor.getPwd());

		if (dto == null) {
			model.addAttribute("emsg", "Invalid Credentials");

			CounsellorDto counsellorDto = new CounsellorDto();
			model.addAttribute("counsellor", counsellorDto);

			return "index";
		} else {
			HttpSession session = request.getSession(true);
			session.setAttribute("COUNSELLOR_ID", dto.getCounsellorId());
			return "redirect:/dashboard";
		}
	}

	@GetMapping("/logout")
	public String logout(HttpServletRequest req) {

		HttpSession session = req.getSession(false);

		if (session != null) {
			session.invalidate();
		}

		return "redirect:/";

	}

	@GetMapping("/dashboard")
	public String buildDashboard(HttpServletRequest req, Model model) {

		HttpSession session = req.getSession(false);
		Integer cid = (Integer) session.getAttribute("COUNSELLOR_ID");

		DashboardDto dashboardInfo = enqService.getDashboardInfo(cid);

		model.addAttribute("dashboardInfo", dashboardInfo);

		return "dashboardReportview";

	}

	@GetMapping("/register")
	public String registerpage(Model model) {
		CounsellorDto counsellorDto = new CounsellorDto();

		model.addAttribute("counsellor", counsellorDto);

		return "registerView";

	}

	@PostMapping("/register")
	public String handleRegistration(@ModelAttribute("counsellor") CounsellorDto counsellor, Model model) {
		boolean status = counsellorservice.isEmailUnique(counsellor.getEmail());

		if (status) {
			boolean register = counsellorservice.register(counsellor);
			if (register) {
				model.addAttribute("smsg", "Registration Success");
			} else {
				model.addAttribute("emsg", "Registration failed");
			}

		} else {
			model.addAttribute("emsg", "Duplicate Email Found");

		}
		CounsellorDto counsellorDto = new CounsellorDto();
		model.addAttribute("counsellor", counsellorDto);

		return "registerView";

	}
}