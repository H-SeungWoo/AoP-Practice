package io.ironbear.aopdemo.service;


import io.ironbear.aopdemo.config.Logging;
import io.ironbear.aopdemo.repository.AopRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NonAopService {

    private final AopRepository aopRepository;

    public void Logic(){
        log.info("[NonAopService] 서비스 로직 시작!");
        aopRepository.logic();
        log.info("[NonAopService] 서비스 로직 종료!");
    }

    @Logging
    public void specialLogic(){
        log.info("[NonAopService] 스폐셜 로직 시작!");
        aopRepository.logic();
        log.info("[NonAopService] 스폐셜 로직 종료!");
    }
}
