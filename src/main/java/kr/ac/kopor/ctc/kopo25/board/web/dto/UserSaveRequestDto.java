package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.User;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UserSaveRequestDto {
    private String name;
    private Integer passwd;
    private String email;

    public User toEntity() {
        User user = new User();
        user.setName(this.name);
        user.setPasswd(this.passwd);
        user.setEmail(this.email);
        return user;
    }
}
