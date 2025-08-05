package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class SampleDao2Test {
    @Autowired
    SampleDao2 sampleDao2;

    @Test
    void findAll(){
        List<Sample> list = sampleDao2.findAll();
        for (Sample sample : list) {
            System.out.println(sample.toString());
        }
        assertEquals(2,list.size());
    }

    void findById(){
        Sample sample = sampleDao2.findById(1L);
        assertEquals(1L,sample.getId());
    }
}
