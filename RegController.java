package ganeshmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class RegController {

	
	@RequestMapping("/Reg")
    public String Regs( Model model)
    {
    	return "result";
    }

  @RequestMapping(path="processdata",method=RequestMethod.POST)
   public String form(@ModelAttribute User user)
   {
	return "result";
	   
   }
}
