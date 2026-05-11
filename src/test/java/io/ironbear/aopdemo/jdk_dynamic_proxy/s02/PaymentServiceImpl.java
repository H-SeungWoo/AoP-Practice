package io.ironbear.aopdemo.jdk_dynamic_proxy.s02;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PaymentServiceImpl implements PaymentService{


    @Override
    public void payment() {
        log.info("결제를 수행합니다.");
        return;
    }
}
