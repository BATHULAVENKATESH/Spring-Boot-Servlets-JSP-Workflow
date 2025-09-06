package com.pack1;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

/* In Spring MVC, the controller annotations define how HTTP requests are 
   mapped to methods in a controller class. These annotations are used to handle requests and direct the flow of data between the user interface and the backend.
    Here's a breakdown of the most commonly used controller annotations:
   1. @Controller
   Purpose: Marks a class as a Spring MVC controller. This annotation is used to indicate that the class contains handler methods that handle web requests.
   Usage: You place @Controller on a class to tell Spring that it should treat this class as a controller for handling HTTP requests.
*/

@Controller
public class StudentController {
	
	/*Request Handling
      When a request is made to the "/" URL (root URL), the DispatcherServlet intercepts this request.
      The DispatcherServlet looks at the request, checks the mappings, and forwards the request 
      to the StudentController based on the @RequestMapping("/") annotation.
      The hello() method in the controller is called, which returns the view name "index".
	*/
	
	@RequestMapping("/")
	String hello() {
		return "index";
	}
	
	
	/* Model Attribute Binding
	Spring uses data-binding to convert form parameters into Java objects. The @ModelAttribute("student") annotation tells Spring to bind the form data to the Student object.
	Once the data is bound to the Student object, it's available for use within the model and can be passed to a view (in this case, result.jsp). */
	
	/*When the user submits the form, the DispatcherServlet again intercepts the request.
      It forwards the request to the addStudent method in the StudentController, where the @ModelAttribute("student") annotation binds the form data 
      to the Student object automatically. This is done by matching the form field names (sid, sname, age) with the Student class properties.
	*/
	
	
	@RequestMapping("addStudent")
	public String addStudent(@ModelAttribute("student") Student student) {
		return "result";
	}
	
	
}

