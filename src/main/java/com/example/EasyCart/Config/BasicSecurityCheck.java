package com.example.EasyCart.Config;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/security")
public class BasicSecurityCheck {
//    @GetMapping
//    public String greet(){
//        return "Hello we are performing security check";
//    }

    @GetMapping
    public String greet(HttpServletRequest request){
        return "Hello we are performing security check and Session ID : "+request.getSession().getId();
    }


}
