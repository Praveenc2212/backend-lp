package backend.dto;

import lombok.Data;

@Data
public class HodRegistrationRequest {
    private String name;
    private String email;
    private String password;
    private String staffId;
    private Long departmentId;
}