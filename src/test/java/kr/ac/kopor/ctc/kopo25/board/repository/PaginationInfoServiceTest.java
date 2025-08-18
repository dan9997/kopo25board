package kr.ac.kopor.ctc.kopo25.board.repository;


import kr.ac.kopor.ctc.kopo25.board.service.PaginationInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class PaginationInfoServiceTest {

    @Autowired
    PaginationInfoService paginationInfoService;

    void check(PaginationInfo paginationInfo, int firstPage, int prevPage, int startPage, int currentPage, int endPage, int totalPageCount){
        assertEquals(paginationInfo.getFirstPage(), firstPage);
    }

}
