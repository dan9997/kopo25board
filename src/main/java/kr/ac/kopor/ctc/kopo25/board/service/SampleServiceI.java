package kr.ac.kopor.ctc.kopo25.board.service;

import jakarta.persistence.Cacheable;
import kr.ac.kopor.ctc.kopo25.board.repository.SampleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;




@Service
public class SampleServiceI {
    @Autowired
    private SampleRepository sampleRepository;

  /*  @Override
    public void testNoTransactional() {
        Sample sample = sampleRepository.findById(1L).get();
        sample.setTitle("update1");
        sampleRepository.save(sample);

        throw new RuntimeException("No transactional test");
    }

    @Transactional
    @Override
    public void testTransactional() {
        Sample sample = sampleRepository.findById(1L).get();
        sample.setTitle("update1");
        sampleRepository.save(sample);

        throw new RuntimeException("Transactional test");
    }
    */
    @Override
    public String TestNoCache(Long id){
        sleep(300);
        return "NoCache";
    }

    @Cacheable(value="sample", key="id")
    public String TestCache(Long id){
        sleep(300);
        return "Cache";
    }
}