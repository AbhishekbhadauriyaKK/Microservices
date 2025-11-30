package com.microservice1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/m")
@RestController
public class controller {

    @GetMapping("/call")
    public String call(){
        return "call";
    }


    //micro1micro1getmessage
    @GetMapping("/getmessage")
    public   String getmesage(){
        return "welcome micro1";
    }
}
