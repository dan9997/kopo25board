package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Board;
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
public class PostRepositoryTest {

    @Autowired private PostRepository postRepository;
    @Autowired private BoardRepository boardRepository;
    @Autowired private UserRepository userRepository;

    private Board savedBoard;
    private User savedUser;

    @BeforeEach
    void setUp() {
        Board board = new Board();
        board.setName("테스트 게시판");
        board.setTime(new Date());
        savedBoard = boardRepository.save(board);

        User user = new User();
        user.setName("테스트 유저");
        user.setEmail("post_tester@example.com");
        user.setPasswd(123);
        savedUser = userRepository.save(user);
    }

    @Test
    void crudTest() {
        // C
        Post post = new Post();
        post.setName("첫 번째 글");
        post.setContent("이것은 테스트 내용입니다.");
        post.setTime(new Date());
        post.setBoard(savedBoard);
        post.setUser(savedUser);
        postRepository.save(post);

        // R
        Optional<Post> findPostOpt = postRepository.findById(post.getId());
        assertThat(findPostOpt.isPresent()).isTrue();
        Post findPost = findPostOpt.get();
        assertThat(findPost.getName()).isEqualTo("첫 번째 글");
        assertThat(findPost.getBoard().getName()).isEqualTo("테스트 게시판");
        assertThat(findPost.getUser().getName()).isEqualTo("테스트 유저");

        // U
        findPost.setContent("수정된 테스트 내용입니다.");
        postRepository.save(findPost);
        Optional<Post> updatedPostOpt = postRepository.findById(findPost.getId());
        assertThat(updatedPostOpt.isPresent()).isTrue();
        assertThat(updatedPostOpt.get().getContent()).isEqualTo("수정된 테스트 내용입니다.");

        // D
        postRepository.deleteById(findPost.getId());
        Optional<Post> deletedPostOpt = postRepository.findById(findPost.getId());
        assertThat(deletedPostOpt.isPresent()).isFalse();
    }
}
