package kr.ac.kopor.ctc.kopo25.board.service;

import kr.ac.kopor.ctc.kopo25.board.domain.Comment;
import kr.ac.kopor.ctc.kopo25.board.domain.Post;
import kr.ac.kopor.ctc.kopo25.board.domain.User;
import kr.ac.kopor.ctc.kopo25.board.repository.CommentRepository;
import kr.ac.kopor.ctc.kopo25.board.repository.PostRepository;
import kr.ac.kopor.ctc.kopo25.board.repository.UserRepository;
import kr.ac.kopor.ctc.kopo25.board.web.dto.CommentResponseDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.CommentSaveRequestDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.CommentUpdateRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    @Transactional
    public Long save(CommentSaveRequestDto requestDto) {
        User user = userRepository.findById(requestDto.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자가 없습니다. id=" + requestDto.getUserId()));
        Post post = postRepository.findById(requestDto.getPostId())
                .orElseThrow(() -> new IllegalArgumentException("해당 게시물이 없습니다. id=" + requestDto.getPostId()));

        return commentRepository.save(requestDto.toEntity(post, user)).getId();
    }

    @Transactional(readOnly = true)
    public CommentResponseDto findById(Long id) {
        Comment entity = commentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 댓글이 없습니다. id=" + id));
        return new CommentResponseDto(entity);
    }

    @Transactional(readOnly = true)
    public List<CommentResponseDto> findAll() {
        return commentRepository.findAll().stream()
                .map(CommentResponseDto::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public Long update(Long id, CommentUpdateRequestDto requestDto) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 댓글이 없습니다. id=" + id));
        comment.setContent(requestDto.getContent());
        return id;
    }

    @Transactional
    public void delete(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 댓글이 없습니다. id=" + id));
        commentRepository.delete(comment);
    }
}
