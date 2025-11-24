package springmvc1.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
	
	@RequestMapping("/home")
	public String home(Model model)
	{
		System.out.println("this is home url");
		
		model.addAttribute("name","Syed Abdul Rehman");
		model.addAttribute("id", 15505); // fixed
		
		List<String> li = new ArrayList<>();
		li.add("Syed");
		li.add("Abdul");
		li.add("Rehman");
		
		model.addAttribute("friends", li); // fixed
		
		return "index";	
	}
}
