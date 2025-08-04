package kr.ac.kopor.ctc.kopo25.board.reoository;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import kr.ac.kopor.ctc.kopo25.board.repository.SampleRepository;
import kr.ac.kopor.ctc.kopo25.board.repository.SampleSpecs;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class SampleRepositoryTest {

    @Autowired
    SampleRepository sampleRepository;

   /* @Test
    void findAll() {
        List<Sample> list = sampleRepository.findAll();
        assertEquals(2, list.size());
    }*/

    @Test
    void findAllByTitle() {
        Map<String, Object> filter = new HashMap<>();
        filter.put("title","t1");

        PageRequest pageable = PageRequest.of(0, 10);
        Page<Sample> page = sampleRepository.findAll(SampleSpecs.search(filter), pageable);

        for (Sample s: page) {
            System.out.println(s.getTitle());
        }
    }
}
