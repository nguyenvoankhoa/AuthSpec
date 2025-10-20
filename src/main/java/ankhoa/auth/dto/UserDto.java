package ankhoa.auth.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UserDto {
    private Long id;
    private String fullName;
    private String username;
    private String password;
    private Set<String> roles;
}
