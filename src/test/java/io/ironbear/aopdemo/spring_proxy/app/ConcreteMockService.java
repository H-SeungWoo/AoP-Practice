package io.ironbear.aopdemo.spring_proxy.app;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ConcreteMockService {

    public void logic(){
        log.info("[Service] ConcreteMockService.logic()");
    }
}
