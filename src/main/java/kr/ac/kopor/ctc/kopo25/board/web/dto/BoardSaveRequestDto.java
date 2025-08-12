package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.Board;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Getter
@NoArgsConstructor
public class BoardSaveRequestDto {
    private String name;
    private Date time;

    public Board toEntity() {
        Board board = new Board();
        board.setName(this.name);
        board.setTime(this.time != null ? this.time : new Date());
        return board;
    }
}
