package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jakarta.persistence.criteria.Predicate;

public class SampleSpecs {
    public static Specification<Sample> search(Map<String, Object> filter){
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            filter.forEach((key,value)->{
                switch (key) {
                    case "title":
                        predicates.add(builder.equal(root.get(key).as(String.class),value));

                }
            });
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
