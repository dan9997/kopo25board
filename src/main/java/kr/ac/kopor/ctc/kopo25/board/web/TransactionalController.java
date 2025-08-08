package kr.ac.kopor.ctc.kopo25.board.web;

import kr.ac.kopor.ctc.kopo25.board.service.SampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TransactionalController {

    @Autowired
    private SampleService sampleService;
    @GetMapping("/noTransactional")
    @ResponseBody
    public String noTransactionnal(Model model) {
        sampleService.testNoTransactional();
        return "noTransactional";
    }

    @GetMapping("/Transactional")
    @ResponseBody
    public String Transactionnal(Model model) {
        sampleService.testNoTransactional();
        return "Transactional";
    }
}
