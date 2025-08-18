package kr.ac.kopor.ctc.kopo25.board.web;

import kr.ac.kopor.ctc.kopo25.board.service.PostService;
import kr.ac.kopor.ctc.kopo25.board.web.dto.PostResponseDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.PostSaveRequestDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.PostUpdateRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<Long> savePost(@RequestBody PostSaveRequestDto requestDto) {
        Long savedId = postService.save(requestDto);
        return ResponseEntity.created(URI.create("/api/posts/" + savedId)).body(savedId);
    }

    @GetMapping
    public ResponseEntity<Page<PostResponseDto>> findAllPosts(Pageable pageable) {
        return ResponseEntity.ok(postService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponseDto> findPostById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updatePost(@PathVariable Long id, @RequestBody PostUpdateRequestDto requestDto) {
        return ResponseEntity.ok(postService.update(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
