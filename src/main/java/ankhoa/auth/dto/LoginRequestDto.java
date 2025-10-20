package ankhoa.auth.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
    String username;
    String password;
}
