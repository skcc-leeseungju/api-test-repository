package com.skcc.apitest.controller;


import com.skcc.apitest.dto.TestRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import lombok.Data;

@RestController
@RequestMapping("/test")
public class TestController {

    @PostMapping("/echo")
    public TestRequest echoRequest(@RequestBody TestRequest request) {
        return request;
    }
}
