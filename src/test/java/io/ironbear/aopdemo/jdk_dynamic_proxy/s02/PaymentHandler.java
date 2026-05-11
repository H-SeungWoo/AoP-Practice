package io.ironbear.aopdemo.jdk_dynamic_proxy.s02;

import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

@Slf4j
public class PaymentHandler implements InvocationHandler {

    private final PaymentService paymentService;

    public PaymentHandler(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    public Object invoke(
            Object proxy,
            Method method,
            Object[] args
    ) throws Throwable {

        log.info("결제 전에 로깅을 수행하겠습니다.");
        Object result = method.invoke(paymentService, args);
        log.info("결제 후에 로깅을 수행하겠습니다.");

        return result;
    }
}
