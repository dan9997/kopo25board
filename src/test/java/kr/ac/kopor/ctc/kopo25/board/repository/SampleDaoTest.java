package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
@SpringBootTest
public class SampleDaoTest {

    @Autowired
    SampleDao SampleDao;

    @Test
    void findAll(){
        List<Sample> sampleList = SampleDao.findAll();
        for (Sample sample : sampleList) {
            System.out.println(sample.toString());
        }
    }

    @Test
    void findById(){
        Long id=1L;
        Sample sample = SampleDao.findById(id);
        System.out.println(id + " : " + sample.toString());
    }
}
