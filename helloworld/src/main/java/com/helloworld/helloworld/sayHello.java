package com.helloworld.helloworld;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
public class sayHello {
  @RequestMapping("/helloworld")
  public String hello() {
    
      return "Hello World!\n kc";
  }
  //kuberatic
 
}
