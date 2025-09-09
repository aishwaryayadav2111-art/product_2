package com.nt.cntrl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.nt.dto.ProductResponseDto;
import com.nt.entity.Product;
import com.nt.dto.ProductRequestDto;
import com.nt.service.ProductService;
@Controller
public class HomeController {
	@Autowired
	private ProductService service;
	@GetMapping("/dashboard")
	public String dashboardPage() {
	    return "dashboard";  // dashboard.jsp दाखवेल
	}

	
@RequestMapping("/")
public String indexPage()
{
	return"index";
}
@RequestMapping(value="/registeration-form")
public String registerForm()
{
	return"register";
}


@RequestMapping(value="/update-form")
	public String updateForm() {
		return "update";
	}

		@RequestMapping(value="/select-form")
	public String selectForm() {
		return "select";
	}

	
    @RequestMapping(value="/delete-form", method=RequestMethod.GET)
    public String deleteForm() {
        return "delete_productform"; // delete_productform.jsp
    }

    // Delete action
  


	   
	@RequestMapping(value="/priceform")
public String pricelessForm() {
	return "priceformless";
}

	
	 @RequestMapping(value="/brandform")
	 public String brandandpricesForm() {
	 	return "brandandprice";
	 }

	 	
		 @RequestMapping(value= "/getexpired")
	 		public String expiredproduct(Model model) {
	 			List<ProductResponseDto> list = service.getexpiredproduct();
	 			model.addAttribute("prolist", list);
	 			return "getexpiredproduct";
	 		}
	 	 
}
