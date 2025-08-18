package kr.ac.kopor.ctc.kopo25.board.service;

import kr.ac.kopor.ctc.kopo25.board.repository.PaginationInfo;

public class PaginationInfoService {
    public PaginationInfo getPaginationInfo(int currentPage, int pagesPerBlock, int itemsPerPage, int totalItems){
        PaginationInfo paginationInfo = new PaginationInfo();
        paginationInfo.setFirstPage(-1);
    }
}
