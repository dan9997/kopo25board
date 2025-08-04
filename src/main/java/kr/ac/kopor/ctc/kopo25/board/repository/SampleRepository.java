package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface SampleRepository extends JpaRepository<Sample,Long>, JpaSpecificationExecutor<Sample> {
    Optional<Sample> findOneByTitle(String title);

    Page<Sample> findAllByTitle(String title, Pageable pageable);
    List<Sample> findAllBytitle(String types);
}
