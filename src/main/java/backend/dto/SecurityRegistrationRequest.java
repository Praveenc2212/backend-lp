package backend.dto;

import lombok.Data;

@Data
public class SecurityRegistrationRequest {
    private String name;
    private String email;
    private String password;
}