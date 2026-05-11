package io.ironbear.aopdemo.cglib.s01.app;

import io.ironbear.aopdemo.cglib.s01.SubLogicInterceptor;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.cglib.proxy.Enhancer;

public class cglibTests {

    @Test
    void t1(){

        MockService targetObject = new MockService();

        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(MockService.class);
        enhancer.setCallback(new SubLogicInterceptor(targetObject));

        MockService proxy = (MockService) enhancer.create();
        proxy.logic1();
    }
}
