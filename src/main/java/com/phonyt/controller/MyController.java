package com.phonyt.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.phonyt.dao.UserDAO;
import com.phonyt.model.User;

@Controller
public class MyController {
	@RequestMapping("/home")
	public String home()
	{
		return "index";
	}
	
	@RequestMapping("/about")
	public String about()
	{
		return "about";
	}
	
	@RequestMapping("/blog")
	public String blog()
	{
		return "blog";
	}
	
	@RequestMapping("/contact")
	public String contact()
	{
		return "contact";
	}
	
	@RequestMapping("/faqs")
	public String faqs()
	{
		return "faqs";
	}
	
	@RequestMapping("/project")
	public String project()
	{
		return "project";
	}
	
	@RequestMapping("/service")
	public String service()
	{
		return "service";
	}
	
	@RequestMapping("/signup")
	public String signup()
	{
		return "signup";
	}
	
	@RequestMapping("/team")
	public String team()
	{
		return "team";
	}
	
	@RequestMapping("/testimonial")
	public String testimonial()
	{
		return "testimonial";
	}
	
	@RequestMapping("/currency")
	public String currency() 
	{
		return "currency";
	}
	
	@RequestMapping("/investment")
	public String investment() 
	{
		return "investment";
	}
	
	@RequestMapping(value = "/signup", method = RequestMethod.POST)
	public String processSignup(
	        @RequestParam("fullname") String fullname,
	        @RequestParam("number") String number,
	        @RequestParam("email") String email,
	        @RequestParam("password") String password,
	        @RequestParam("confirmpassword") String confirmpassword,
	        HttpSession session,
	        Model model) {

	    if (!password.equals(confirmpassword)) {
	        model.addAttribute("error", "Passwords do not match.");
	        return "signup";
	    }

	    User user = new User(fullname, number, email, password);
	    boolean success = UserDAO.insertUser(user);

	    if (success) {
	        session.setAttribute("user", user); 
	        return "redirect:/home"; 
	    } else {
	        model.addAttribute("error", "Signup failed. Please try again.");
	        return "signup";
	    }
	}
	
	@RequestMapping("/logout")
	public String logout(HttpSession session) {
	    session.invalidate(); 
	    return "redirect:/home"; 
	}


}



