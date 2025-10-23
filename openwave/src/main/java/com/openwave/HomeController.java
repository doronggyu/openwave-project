package com.openwave;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/openwave")
    public String home() {
        // templates/main.html 렌더링
        return "main";
    }
    
    @GetMapping("/signup")
    public String signup() {
    	return "signup";
    }
}
