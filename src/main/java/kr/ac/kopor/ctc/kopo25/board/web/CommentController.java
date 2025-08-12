package kr.ac.kopor.ctc.kopo25.board.web;

import kr.ac.kopor.ctc.kopo25.board.service.CommentService;
import kr.ac.kopor.ctc.kopo25.board.web.dto.CommentResponseDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.CommentSaveRequestDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.CommentUpdateRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<Long> saveComment(@RequestBody CommentSaveRequestDto requestDto) {
        Long savedId = commentService.save(requestDto);
        return ResponseEntity.created(URI.create("/api/comments/" + savedId)).body(savedId);
    }

    @GetMapping
    public ResponseEntity<List<CommentResponseDto>> findAllComments() {
        return ResponseEntity.ok(commentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentResponseDto> findCommentById(@PathVariable Long id) {
        return ResponseEntity.ok(commentService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateComment(@PathVariable Long id, @RequestBody CommentUpdateRequestDto requestDto) {
        return ResponseEntity.ok(commentService.update(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
