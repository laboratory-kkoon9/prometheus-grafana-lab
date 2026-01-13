package com.laboratorykkoon9.alertdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AlertController
{
    @GetMapping("/1")
    public String test1(){
        return "Test Api 1";
    }

    @GetMapping("/2")
    public String test2(){
        return "Test Api 2";
    }

}
