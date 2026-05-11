package io.ironbear.aopdemo.spring_proxy.app;

import lombok.extern.slf4j.Slf4j;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.aop.framework.ProxyFactory;

@Slf4j
public class SpringProxyTests {

    @Test
    @DisplayName("JDK 동적 프록시를 사용합니다.")
    void proxy_test(){

        MockServiceImpl mockService = new MockServiceImpl();

        ProxyFactory factory = new ProxyFactory(mockService);
        factory.addAdvice(new SubLogicInterceptor());

        MockService proxy = (MockService) factory.getProxy();

        log.info("factory.getClass() = {}", factory.getClass());
        log.info("factory.getClass() = {}", proxy.getClass());

    }

    static class SubLogicInterceptor implements MethodInterceptor {

        @Override
        public @Nullable Object invoke(MethodInvocation invocation) throws Throwable {
            log.info("전처리");
            Object result = invocation.proceed();
            log.info("후처리");

            return result;
        }
    }

    @Test
    void t2(){

        ConcreteMockService mockService = new ConcreteMockService();

        ProxyFactory factory = new ProxyFactory(mockService);
        factory.addAdvice(new SubLogicInterceptor());

        ConcreteMockService proxy = (ConcreteMockService) factory.getProxy();

        log.info("factory.getClass() = {}", factory.getClass());
        log.info("factory.getClass() = {}", proxy.getClass());
    }

    @Test
    void t3(){

        MockServiceImpl mockService = new MockServiceImpl();

        ProxyFactory factory = new ProxyFactory(mockService);
        factory.setProxyTargetClass(true);
        factory.addAdvice(new SubLogicInterceptor());

        MockService proxy = (MockService) factory.getProxy();

        log.info("factory.getClass() = {}", factory.getClass());
        log.info("factory.getClass() = {}", proxy.getClass());
    }
}
