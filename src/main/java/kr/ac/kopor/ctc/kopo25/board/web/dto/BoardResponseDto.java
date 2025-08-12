package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.Board;
import lombok.Getter;

import java.util.Date;

@Getter
public class BoardResponseDto {
    private final Long id;
    private final String name;
    private final Date time;

    public BoardResponseDto(Board entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.time = entity.getTime();
    }
}
