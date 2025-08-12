package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.Post;
import lombok.Getter;

import java.util.Date;

@Getter
public class PostResponseDto {
    private final Long id;
    private final String name;
    private final String content;
    private final Date time;
    private final String boardName;
    private final String userName;

    public PostResponseDto(Post entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.content = entity.getContent();
        this.time = entity.getTime();
        this.boardName = entity.getBoard().getName();
        this.userName = entity.getUser().getName();
    }
}
