package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void crudTest() {
        // C
        User user = new User();
        user.setName("테스터");
        user.setPasswd(1234);
        user.setEmail("tester@example.com");
        userRepository.save(user);

        // R
        Optional<User> findUserOpt = userRepository.findById(user.getId());
        assertThat(findUserOpt.isPresent()).isTrue();
        User findUser = findUserOpt.get();
        assertThat(findUser.getName()).isEqualTo("테스터");

        // U
        findUser.setName("관리자");
        userRepository.save(findUser);
        Optional<User> updatedUserOpt = userRepository.findById(findUser.getId());
        assertThat(updatedUserOpt.isPresent()).isTrue();
        assertThat(updatedUserOpt.get().getName()).isEqualTo("관리자");

        // D
        userRepository.deleteById(findUser.getId());
        Optional<User> deletedUserOpt = userRepository.findById(findUser.getId());
        assertThat(deletedUserOpt.isPresent()).isFalse();
    }
}
