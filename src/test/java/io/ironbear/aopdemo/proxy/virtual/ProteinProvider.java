package io.ironbear.aopdemo.proxy.virtual;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ProteinProvider implements SupplementProvicer{

    @Override
    public String provide() throws Exception {
        log.info("프로틴 생산자가 프로틴을 포장해서 보내줍니다!");
        return "SYNTHA-6";
    }
}
