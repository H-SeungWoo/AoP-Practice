package io.ironbear.aopdemo.jdk_dynamic_proxy.s01;

import io.ironbear.aopdemo.jdk_dynamic_proxy.s01.app.MockService;
import io.ironbear.aopdemo.jdk_dynamic_proxy.s01.app.MockServiceImpl;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

public class JdkDynamicProxyTests {

    @Test
    void t1(){

        MockServiceImpl targetObject = new MockServiceImpl();
        SublogicInvocaionHandler handler = new SublogicInvocaionHandler(targetObject);

        MockService proxy = (MockService)Proxy.newProxyInstance(
                MockService.class.getClassLoader(),
                new Class[]{MockService.class},
                handler
        );

        proxy.logic1();
        proxy.logic2();

    }
}
