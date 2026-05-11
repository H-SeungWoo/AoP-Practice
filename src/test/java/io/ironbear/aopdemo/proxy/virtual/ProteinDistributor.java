package io.ironbear.aopdemo.proxy.virtual;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ProteinDistributor implements SupplementProvicer{

    private SupplementProvicer provider;
    private String protein;

    public ProteinDistributor(SupplementProvicer provicer) {
        this.provider = provicer;
    }

    @Override
    public String provide() throws Exception {

        log.info("유통업체가 주문을 받았습니다.");

        if(protein==null){
            log.info("보유하고 있는 재고가 없습니다.");
            protein = provider.provide();
        }

        log.info("재고를 유통합니다!");

        return this.protein;
    }
}