package com.nt.cntrl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.nt.dto.ProductRequestDto;
import com.nt.dto.ProductResponseDto;
import com.nt.service.ProductService;
@Controller

public class ProductController {
	@Autowired
	private ProductService service;
	@RequestMapping(value="/addProduct", method=RequestMethod.POST) 

	public String registration(@ModelAttribute ProductRequestDto dto, Model model) {
	    boolean isAdded = service.register(dto);
	    if(isAdded) {
	        model.addAttribute("msg", "product created successfully");
	        return "success";
	    } else {
	        model.addAttribute("errorMsg", "product creation is failed");
	        return "error";
	    }
	}
	@RequestMapping(value="/update-Product", method=RequestMethod.POST)
	public String update(@ModelAttribute ProductRequestDto dto, Model model) 
	{
		boolean isUpdated=service.update(dto);
		if(isUpdated) {
			model.addAttribute("msg","updated successfully");
        return "success";
		}
		else
		{
		model.addAttribute("errormsg","updated failed");
		return "error";
		}
	}
@RequestMapping(value="/select-Product",method=RequestMethod.GET)
	

	public String getById(@RequestParam("id") int id, Model model) {
	    ProductResponseDto dto = service.getById(id);
	    System.out.println("Fetched: " + dto);
	    model.addAttribute("p", dto); // "p" हे JSP मध्ये ${p.xxx} ला match होतं
	    return "display";  // display.jsp
	}

@RequestMapping(value = "/selectAll", method = RequestMethod.GET)
public String getAllRecords(Model model,HttpSession session) {
	List<ProductResponseDto> list=service.getAllRecords();
	model.addAttribute("plist", list);
	return "displayall";
}
@RequestMapping(value="/delete-product", method=RequestMethod.GET)
public String deleteById(@RequestParam("id") int id, Model model) {
    String msg = service.deleteById(id);
    model.addAttribute("msg", msg);
    return "success"; // success.jsp
}
@RequestMapping(value= "/pricelessthan",method=RequestMethod.GET)
public String getpricelessthan(@RequestParam int price,Model model,HttpSession session) {
	List<ProductResponseDto> list = service.getpricelessthan(price);
    System.out.println("Found products: " + list.size());   // debug

	model.addAttribute("prolist", list);
	return "pricelessthan";
}
@RequestMapping(value= "/brandandprice",method=RequestMethod.GET)
	public String showbrandandprice(@RequestParam String brand,@RequestParam int price,Model model,HttpSession session) {
		List<ProductResponseDto> list = service.getbybrandandprice(brand,price);
		model.addAttribute("prolist", list);
		return "getbrandandprice";
	}
}
