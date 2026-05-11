package io.ironbear.aopdemo.jdk_dynamic_proxy.s02;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

public class PaymentsServiceTests {
    @Test
    void t1(){

        PaymentServiceImpl targetObject = new PaymentServiceImpl();
        PaymentHandler paymentHandler = new PaymentHandler(targetObject);

        PaymentService proxy = (PaymentService)Proxy.newProxyInstance(
                PaymentService.class.getClassLoader(),
                new Class[]{PaymentService.class},
                paymentHandler
        );

        proxy.payment();
    }

}
