package backend.dto;

import backend.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private String jwt;
    private Long userId;
    private String name;
    private String email;
    private Roles role;
}