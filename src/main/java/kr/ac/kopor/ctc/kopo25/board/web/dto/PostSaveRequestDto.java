package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.Board;
import kr.ac.kopor.ctc.kopo25.board.domain.Post;
import kr.ac.kopor.ctc.kopo25.board.domain.User;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Getter
@NoArgsConstructor
public class PostSaveRequestDto {
    private String name;
    private String content;
    private Long boardId;
    private Long userId;

    public Post toEntity(Board board, User user) {
        Post post = new Post();
        post.setName(this.name);
        post.setContent(this.content);
        post.setTime(new Date());
        post.setBoard(board);
        post.setUser(user);
        return post;
    }
}
