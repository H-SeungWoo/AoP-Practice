package io.ironbear.aopdemo.jdk_dynamic_proxy.s01;

import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

@Slf4j
public class SublogicInvocaionHandler implements InvocationHandler {

    private Object targetObject;

    public SublogicInvocaionHandler(Object targetObject) {
        this.targetObject = targetObject;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        log.info("[BEFORE] 로직 실행 전!");
        Object result = method.invoke(targetObject, args);
        log.info("[BEFORE] 로직 실행 후!");

        return result;
    }
}
