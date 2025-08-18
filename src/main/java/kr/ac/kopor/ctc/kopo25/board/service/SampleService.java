// src/main/java/kr/ac/kopor/ctc/kopo25/board/service/SampleService.java
package kr.ac.kopor.ctc.kopo25.board.service;

public interface SampleService {
    String testNoCache(Long id);
    String testCache(Long id);
    void testCacheClear(Long id);
    void testNoTransactional();
    void testTransactional();
}