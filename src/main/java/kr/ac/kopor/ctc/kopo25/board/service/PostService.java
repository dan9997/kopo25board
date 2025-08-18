package kr.ac.kopor.ctc.kopo25.board.service;

import kr.ac.kopor.ctc.kopo25.board.domain.Board;
import kr.ac.kopor.ctc.kopo25.board.domain.Post;
import kr.ac.kopor.ctc.kopo25.board.domain.User;
import kr.ac.kopor.ctc.kopo25.board.repository.BoardRepository;
import kr.ac.kopor.ctc.kopo25.board.repository.PostRepository;
import kr.ac.kopor.ctc.kopo25.board.repository.UserRepository;
import kr.ac.kopor.ctc.kopo25.board.web.dto.PostResponseDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.PostSaveRequestDto;
import kr.ac.kopor.ctc.kopo25.board.web.dto.PostUpdateRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final BoardRepository boardRepository;

    @Transactional
    public Long save(PostSaveRequestDto requestDto) {
        User user = userRepository.findById(requestDto.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자가 없습니다. id=" + requestDto.getUserId()));
        Board board = boardRepository.findById(requestDto.getBoardId())
                .orElseThrow(() -> new IllegalArgumentException("해당 게시판이 없습니다. id=" + requestDto.getBoardId()));

        return postRepository.save(requestDto.toEntity(board, user)).getId();
    }

    @Transactional(readOnly = true)
    public PostResponseDto findById(Long id) {
        Post entity = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시물이 없습니다. id=" + id));
        return new PostResponseDto(entity);
    }

    @Transactional(readOnly = true)
    public List<PostResponseDto> findAll() {
        return postRepository.findAll().stream()
                .map(PostResponseDto::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<PostResponseDto> findAll(Pageable pageable) {
        return postRepository.findAll(pageable).map(PostResponseDto::new);
    }

    @Transactional
    public Long update(Long id, PostUpdateRequestDto requestDto) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시물이 없습니다. id=" + id));
        post.setName(requestDto.getName());
        post.setContent(requestDto.getContent());
        return id;
    }

    @Transactional
    public void delete(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시물이 없습니다. id=" + id));
        postRepository.delete(post);
    }
}
