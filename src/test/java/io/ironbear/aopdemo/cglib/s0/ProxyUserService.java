package io.ironbear.aopdemo.cglib.s0;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ProxyUserService extends UserService{

    @Override
    public void createUser() {
        log.info("전처리!");
        super.createUser();
        log.info("후처리!");
    }
}