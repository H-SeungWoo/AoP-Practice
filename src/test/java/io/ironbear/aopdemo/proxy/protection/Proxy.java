package io.ironbear.aopdemo.proxy.protection;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Proxy implements Subject{

    private Subject targetObject;

    public Proxy(Subject targetObject) {
        this.targetObject = targetObject;
    }

    @Override
    public void operation() {
        log.info("[prefix] Proxy.operation");
        targetObject.operation();
        log.info("[postfix] Proxy.operation");
    }
}
