package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.Comment;
import lombok.Getter;

import java.util.Date;

@Getter
public class CommentResponseDto {
    private final Long id;
    private final String content;
    private final Date time;
    private final String userName;
    private final Long postId;

    public CommentResponseDto(Comment entity) {
        this.id = entity.getId();
        this.content = entity.getContent();
        this.time = entity.getTime();
        this.userName = entity.getUser().getName();
        this.postId = entity.getPost().getId();
    }
}
