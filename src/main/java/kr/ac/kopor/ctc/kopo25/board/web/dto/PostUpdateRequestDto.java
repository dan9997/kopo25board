package kr.ac.kopor.ctc.kopo25.board.web.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class PostUpdateRequestDto {
    private String name;
    private String content;
}
