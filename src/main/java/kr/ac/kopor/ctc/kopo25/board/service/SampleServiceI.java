package kr.ac.kopor.ctc.kopo25.board.service;

import jakarta.transaction.Transactional;
import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import kr.ac.kopor.ctc.kopo25.board.repository.SampleRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Service
public class SampleServiceI implements SampleService {

    private final SampleService sampleService;
    private final SampleRepository sampleRepository;

    public SampleServiceI(@Lazy SampleService sampleService, SampleRepository sampleRepository) {
        this.sampleService = sampleService;
        this.sampleRepository = sampleRepository;
    }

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

    @Transactional
    @Override
    public void testNoTransactional() {
        Sample sample = sampleRepository.findById(1L).get();
        sample.setTitle("update1");
        sampleRepository.save(sample);

        throw new RuntimeException("No Transactional Test");
    }

    @Transactional
    @Override
    public void testTransactional() {
        Sample sample = sampleRepository.findById(1L).get();
        sample.setTitle("update1");
        sampleRepository.save(sample);

        throw new RuntimeException("No Transactional Test");

    }

    private void sleep(int second) {
        try {
            Thread.sleep(second * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/noTransactional")
    @ResponseBody
    public String noTransactional() {
        sampleService.testNoTransactional();
        return "NoTransactional";
    }

    @GetMapping("/Transactional")
    @ResponseBody
    public String Transactional() {
        sampleService.testTransactional();
        return "Transactional";
    }
}
