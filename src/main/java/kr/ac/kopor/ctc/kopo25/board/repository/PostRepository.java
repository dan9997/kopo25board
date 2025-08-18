package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    @Override // JpaRepository의 findAll을 덮어씁니다.
    @Query(
            value = "SELECT p FROM Post p JOIN FETCH p.user JOIN FETCH p.board", // 데이터 조회 쿼리
            countQuery = "SELECT COUNT(p) FROM Post p" // 페이지네이션을 위한 전체 개수 조회 쿼리
    )
    Page<Post> findAll(Pageable pageable);
}
