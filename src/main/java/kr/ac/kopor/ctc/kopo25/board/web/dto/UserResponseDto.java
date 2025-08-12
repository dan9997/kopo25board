package kr.ac.kopor.ctc.kopo25.board.web.dto;

import kr.ac.kopor.ctc.kopo25.board.domain.User;
import lombok.Getter;

@Getter
public class UserResponseDto {
    private final Long id;
    private final String name;
    private final String email;

    public UserResponseDto(User entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.email = entity.getEmail();
    }
}
