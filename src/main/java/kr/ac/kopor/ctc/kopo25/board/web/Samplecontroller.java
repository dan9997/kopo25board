package kr.ac.kopor.ctc.kopo25.board.web;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import kr.ac.kopor.ctc.kopo25.board.repository.SampleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping
public class Samplecontroller {

    @Autowired
    private SampleRepository sampleRepository;

    @GetMapping("/sample/list")
    @ResponseBody
    public List<Sample> findAll(){
        return sampleRepository.findAll();
    }
}
