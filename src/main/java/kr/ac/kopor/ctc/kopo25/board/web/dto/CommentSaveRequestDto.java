package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.Comment;
import kr.ac.kopor.ctc.kopo25.board.domain.Post;
import kr.ac.kopor.ctc.kopo25.board.domain.User;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Getter
@NoArgsConstructor
public class CommentSaveRequestDto {
    private String content;
    private Long postId;
    private Long userId;

    public Comment toEntity(Post post, User user) {
        Comment comment = new Comment();
        comment.setContent(this.content);
        comment.setTime(new Date());
        comment.setPost(post);
        comment.setUser(user);
        return comment;
    }
}
