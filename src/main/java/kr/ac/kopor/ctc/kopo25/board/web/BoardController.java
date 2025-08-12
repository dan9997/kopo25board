package kr.ac.kopor.ctc.kopo25.board.web;

import kr.ac.kopor.ctc.kopo25.board.service.BoardService;
import kr.ac.kopor.ctc.kopo25.board.web.dto.BoardResponseDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.BoardSaveRequestDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.BoardUpdateRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @PostMapping
    public ResponseEntity<Long> saveBoard(@RequestBody BoardSaveRequestDto requestDto) {
        Long savedId = boardService.save(requestDto);
        return ResponseEntity.created(URI.create("/api/boards/" + savedId)).body(savedId);
    }

    @GetMapping
    public ResponseEntity<List<BoardResponseDto>> findAllBoards() {
        return ResponseEntity.ok(boardService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardResponseDto> findBoardById(@PathVariable Long id) {
        return ResponseEntity.ok(boardService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateBoard(@PathVariable Long id, @RequestBody BoardUpdateRequestDto requestDto) {
        return ResponseEntity.ok(boardService.update(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable Long id) {
        boardService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
