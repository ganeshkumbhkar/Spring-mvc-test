package ganeshmvc;


import java.util.ArrayList;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.sun.tools.javac.util.List;

@org.springframework.stereotype.Controller

public class Controller {
//Model is return jsp page and model
    @RequestMapping("/home")
    public String home(Model model) {
        System.out.println("Going to home view");
       // model.addAttribute("name","Ganesh");
        ArrayList<String> list= new ArrayList<String>();
    	list.add("Ganesh");
    	list.add("rohan");
    	list.add("puspaRoy");
    	list.add("Mohan");
    	model.addAttribute("name",list);
    	
        
        return "home";
    }
    
    // Model 
    @RequestMapping("/hello")
    public String about(Model model) {
    	model.addAttribute("roll",1234);
    	System.out.println("Going to home view");
    	
    	
    	return "about";
    }
    
    @RequestMapping("/fun")
    public ModelAndView fun()
    {
    	ModelAndView  model = new ModelAndView();
    	model.addObject("Name","Rohan");
    	
    	model.setViewName("home");
    	
    	return model;
    	
    	
    }
}
