package com.microservice2.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient("microservice1")
public interface messageClinet {

    @GetMapping("/m/getmessage")
    public   String getmesage();
}
