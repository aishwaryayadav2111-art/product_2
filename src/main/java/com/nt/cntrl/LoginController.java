package com.nt.cntrl;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class LoginController {
	@RequestMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "login";
	}
	
	@RequestMapping(value = "/login",method = RequestMethod.POST)
	public String login(@RequestParam String username,@RequestParam String password,Model model,HttpSession session) {
		if(username.equals(password)) {
			//valid user
			session.setAttribute("user", username);
		    return "redirect:/dashboard";   // ✅ dashboard.jsp कडे redirect
		}else {
			//invalid user
			model.addAttribute("errorMsg", "enter correct data");
			return "login";
		}
		
	}

	@GetMapping("/login-form")
	public String loginForm() {
		return "login";
	}
	

}



