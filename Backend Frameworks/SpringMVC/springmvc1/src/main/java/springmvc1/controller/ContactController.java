package springmvc1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import springmvc1.model.User;
import springmvc1.service.UserService;

@Controller
public class ContactController {
	
	@Autowired
	private UserService userService;
	
	@RequestMapping("/contact")
	public String showForm()
	{
		return "contact";	
	}
	
	@RequestMapping(path="processform",method=RequestMethod.POST)
	public String handleForm(@ModelAttribute User user, Model model )
	{
		this.userService.createUser(user);
		return "success";
	}

}



//package springmvc1.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//
//import springmvc1.model.User;
//
//@Controller
//// >>> Topic: Spring MVC Form Handling using @ModelAttribute (Automatic Data Binding)
//public class ContactController {
//	
//	// >>> Shows Contact Form Page (View: contact.jsp)
//	@RequestMapping("/contact")
//	public String showForm()
//	{
//		return "contact";	
//	}
//	
//	// >>> Automatically binds all form fields into User POJO using @ModelAttribute
//	@RequestMapping(path="processform", method=RequestMethod.POST)
//	public String handleForm(@ModelAttribute User user, Model model )
//	{
//		// @ModelAttribute automatically:
//		// 1. Creates User object
//		// 2. Reads form input values
//		// 3. Calls setters of User
//		// 4. Adds the object to Model
//		
//		return "success";  // >>> Forwarding to success.jsp
//	}
//
//}





//package springmvc1.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import springmvc1.model.User;
//
//@Controller  
//// >>> Topic: Spring MVC Form Handling using Model Attribute & POJO (User Object)
//public class ContactController {
//	
//	// >>> Shows Contact Form Page (View: contact.jsp)
//	@RequestMapping("/contact")
//	public String showForm()
//	{
//		return "contact";	
//	}
//	
//	// >>> Handles Form Submission & Stores Form Data into User (POJO) Object
//	@RequestMapping(path="processform", method=RequestMethod.POST)
//	public String handleForm(@RequestParam("email") String uemail,
//							 @RequestParam("name") String uname,
//							 @RequestParam("pass") String upass,
//							 Model model )
//	{
//		// >>> Creating POJO Class Object and Setting Form Data
//		User user = new User();
//		user.setEmail(uemail);
//		user.setName(uname);
//		user.setPass(upass);
//		
//		// >>> Adding User Object to Model (Will be used in JSP Page)
//		model.addAttribute(user);
//		
//		// >>> Returning Success View Page (success.jsp)
//		return "success";
//	}
//
//}





//package springmvc1.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestParam;
//
//@Controller   // >>> Topic: Spring MVC Form Handling using @RequestParam
//public class ContactController {
//	
//	// >>> Shows Contact Form Page (View: contact.jsp)
//	@RequestMapping("/contact")
//	public String showForm()
//	{
//		return "contact";
//	}
//	
//	// >>> Handles Form Submission & Reads Data using @RequestParam
//	@RequestMapping(path="processform", method=RequestMethod.POST)
//	public String handleForm(@RequestParam("email") String uemail,
//						     @RequestParam("name") String uname,
//						     @RequestParam("pass") String upass,
//						     Model model )
//	{
//		// >>> Sending form data to view page using Model
//		model.addAttribute("name", uname);
//		model.addAttribute("email", uemail);
//		model.addAttribute("password", upass);
//		
//		return "success";   // >>> View Name
//	}
//}

