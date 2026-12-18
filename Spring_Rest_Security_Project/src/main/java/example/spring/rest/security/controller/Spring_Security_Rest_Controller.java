package example.spring.rest.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Spring_Security_Rest_Controller {
    @GetMapping("/greet")
    public String doGreet() {
    	return "Welcome To Spring Security" ;
    }
    
    @GetMapping("/regular")
    public String doRegular() {
    	return "doing regular work";
    }
    
    @GetMapping("/admin")
    public String doAdmin() {
    	return "doing admin work";
    }
	
}
