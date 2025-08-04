package kr.ac.kopor.ctc.kopo25.board.reoository;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import kr.ac.kopor.ctc.kopo25.board.repository.SampleMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class SampleMapperTest {

    @Autowired
    SampleMapper sampleMapper;

    @Test
    void findAll(){
        List<Sample> samples = sampleMapper.findAll();
        for (Sample sample: samples) {
            System.out.println(sample.getTitle());
        }
    }
}
