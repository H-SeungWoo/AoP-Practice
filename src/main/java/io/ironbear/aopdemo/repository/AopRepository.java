package io.ironbear.aopdemo.repository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class AopRepository {

    public void logic(){
        log.info("[AopRepository] 레포지토리 시작");
        log.info("[AopRepository] 레포지토리 종료");
    }

}
