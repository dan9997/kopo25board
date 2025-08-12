package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Board;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class BoardRepositoryTest {

    @Autowired
    private BoardRepository boardRepository;

    @Test
    void crudTest() {
        // C
        Board board = new Board();
        board.setName("자유게시판");
        board.setTime(new Date());
        boardRepository.save(board);

        // R
        Optional<Board> findBoardOpt = boardRepository.findById(board.getId());
        assertThat(findBoardOpt.isPresent()).isTrue();
        Board findBoard = findBoardOpt.get();
        assertThat(findBoard.getName()).isEqualTo("자유게시판");

        // U
        findBoard.setName("공지사항");
        boardRepository.save(findBoard);
        Optional<Board> updatedBoardOpt = boardRepository.findById(findBoard.getId());
        assertThat(updatedBoardOpt.isPresent()).isTrue();
        assertThat(updatedBoardOpt.get().getName()).isEqualTo("공지사항");

        // D
        boardRepository.deleteById(findBoard.getId());
        Optional<Board> deletedBoardOpt = boardRepository.findById(findBoard.getId());
        assertThat(deletedBoardOpt.isPresent()).isFalse();
    }
}
