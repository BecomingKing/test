package com.example.demo.Controller;

import com.example.demo.Service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class testController {
    @Autowired
    TestService testService;
    @GetMapping("/look")
    public  void test(){
        testService.check();
    }

}
