package io.ironbear.aopdemo.contorller;

import io.ironbear.aopdemo.service.AopService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
//
//@ResponseBody
//@Controller
@RestController
@RequiredArgsConstructor
public class AopController {

    private final AopService aopService;

    @GetMapping("/aop")
    public String aop(){

        aopService.logic();

        return "OK";
    }


}
