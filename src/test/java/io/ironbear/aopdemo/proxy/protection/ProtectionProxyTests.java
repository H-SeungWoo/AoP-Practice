package io.ironbear.aopdemo.proxy.protection;

import org.junit.jupiter.api.Test;

public class ProtectionProxyTests {

    @Test
    void protection_proxy_test(){

        Subject originSubject = new RealSubject();
        Subject proxy = new Proxy(originSubject);

        proxy.operation();

    }
}
