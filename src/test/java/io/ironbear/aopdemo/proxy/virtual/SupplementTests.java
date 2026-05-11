package io.ironbear.aopdemo.proxy.virtual;

import org.junit.jupiter.api.Test;

public class SupplementTests {

    @Test
    void test1() throws Exception{

        ProteinProvider provider = new ProteinProvider();
        ProteinDistributor 유통업체 = new ProteinDistributor(provider);

        유통업체.provide();
        유통업체.provide();
        유통업체.provide();

    }
}
