package springmvcsearch;

import java.io.File;
import java.io.FileOutputStream;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

@Controller
public class FileUploadController {
	
	@RequestMapping("/fileform")
	public String showUploadForm() {
		return "fileform";
	}
	
	@RequestMapping(value="/uploadimage", method=RequestMethod.POST)
	public String fileupload(@RequestParam("profile") CommonsMultipartFile file, 
	                         HttpSession s, Model model) throws Exception {
		
		byte[] data = file.getBytes();
		
		// Correct path (outside WEB-INF)
		String path = s.getServletContext().getRealPath("/") 
				+ "resources" + File.separator + "images" 
				+ File.separator + file.getOriginalFilename();
		
		// Create folder if not exists
		File fileDir = new File(s.getServletContext().getRealPath("/") + "resources/images/");
		if (!fileDir.exists()) {
			fileDir.mkdirs();
		}
		
		// Write file
		FileOutputStream fos = new FileOutputStream(path);
		fos.write(data);
		fos.close();

		model.addAttribute("msg", "uploaded successfully");
		model.addAttribute("filename", file.getOriginalFilename());
		
		return "filesuccess";
	}
}
