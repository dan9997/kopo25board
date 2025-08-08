package kr.ac.kopor.ctc.kopo25.board.service;

import jakarta.transaction.Transactional;
import kr.ac.kopor.ctc.kopo25.board.domain.Sample;

public interface SampleService {
/*    void testNoTransactional();
    void testTransactional();*/

    String TestNoCache(Long id);
    String TestCache(Long id);
    void testCacheClear(Long id);
}

