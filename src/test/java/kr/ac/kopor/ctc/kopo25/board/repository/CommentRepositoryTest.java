package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Board;
import kr.ac.kopor.ctc.kopo25.board.domain.Comment;
import kr.ac.kopor.ctc.kopo25.board.domain.Post;
import kr.ac.kopor.ctc.kopo25.board.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class CommentRepositoryTest {

    @Autowired private CommentRepository commentRepository;
    @Autowired private PostRepository postRepository;
    @Autowired private BoardRepository boardRepository;
    @Autowired private UserRepository userRepository;

    private Post savedPost;
    private User savedUser;

    @BeforeEach
    void setUp() {
        Board board = new Board();
        board.setName("댓글 테스트용 게시판");
        boardRepository.save(board);

        User user = new User();
        user.setName("댓글 작성자");
        user.setEmail("comment_tester@example.com");
        user.setPasswd(456);
        savedUser = userRepository.save(user);

        Post post = new Post();
        post.setName("댓글이 달릴 글");
        post.setContent("여기에 댓글을 답니다.");
        post.setTime(new Date());
        post.setBoard(board);
        post.setUser(user);
        savedPost = postRepository.save(post);
    }

    @Test
    void crudTest() {
        // C
        Comment comment = new Comment();
        comment.setContent("첫 번째 댓글입니다.");
        comment.setTime(new Date());
        comment.setPost(savedPost);
        comment.setUser(savedUser);
        commentRepository.save(comment);

        // R
        Optional<Comment> findCommentOpt = commentRepository.findById(comment.getId());
        assertThat(findCommentOpt.isPresent()).isTrue();
        Comment findComment = findCommentOpt.get();
        assertThat(findComment.getContent()).isEqualTo("첫 번째 댓글입니다.");
        assertThat(findComment.getPost().getName()).isEqualTo("댓글이 달릴 글");
        assertThat(findComment.getUser().getName()).isEqualTo("댓글 작성자");

        // U
        findComment.setContent("수정된 댓글입니다.");
        commentRepository.save(findComment);
        Optional<Comment> updatedCommentOpt = commentRepository.findById(findComment.getId());
        assertThat(updatedCommentOpt.isPresent()).isTrue();
        assertThat(updatedCommentOpt.get().getContent()).isEqualTo("수정된 댓글입니다.");

        // D
        commentRepository.deleteById(findComment.getId());
        Optional<Comment> deletedCommentOpt = commentRepository.findById(findComment.getId());
        assertThat(deletedCommentOpt.isPresent()).isFalse();
    }
}
