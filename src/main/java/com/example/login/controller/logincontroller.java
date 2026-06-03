package com.example.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@Controller
@RestController
public class logincontroller {
  @GetMapping("/")
  public String getuser() {
      return new String();
  }

  @GetMapping("/view")
  public String view () {
      return "Hello!";
  }
  
  @PostMapping("/login")
  public void login() {
      
  }
  
  
}
