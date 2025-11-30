package com.microservice2.controller;

import com.microservice2.client.messageClinet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/micro2")
public class controller {

    @Autowired
    private messageClinet messageclinet;


    @GetMapping("/getmessage")
    public String getmessage(){
        return "welcomee micro2";
    }

    @GetMapping("call")
    public String call(){
        return messageclinet.getmesage();
    }

}
