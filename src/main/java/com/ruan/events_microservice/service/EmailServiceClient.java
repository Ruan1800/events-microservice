package com.ruan.events_microservice.service;

import com.ruan.events_microservice.dtos.EmailRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

    
  @FeignClient(name = "email-service", url = "http://localhost:8081/api/email")
  public interface EmailServiceClient {
    
    
   @PostMapping("/send") 
   void sendEmail(@RequestBody EmailRequestDTO emailRequst);
                 

}
