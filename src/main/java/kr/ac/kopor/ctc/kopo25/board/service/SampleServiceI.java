// src/main/java/kr/ac/kopor/ctc/kopo25/board/service/SampleServiceI.java
package kr.ac.kopor.ctc.kopo25.board.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class SampleServiceI implements SampleService {

    @Override
    public String testNoCache(Long id) {
        sleep(3);
        return "NoCache";
    }

    @Override
    @Cacheable(value = "sample", key = "#id")
    public String testCache(Long id) {
        sleep(3);
        return "Cache";
    }

    @Override
    @CacheEvict(value = "sample", key = "#id")
    public void testCacheClear(Long id) {

        System.out.println(id + "번 캐시를 지웁니다.");
    }

    private void sleep(int second) {
        try {
            Thread.sleep(second * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}