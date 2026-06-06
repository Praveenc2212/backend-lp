package backend.dto;

import lombok.Data;

@Data
public class StaffRegistrationRequest {
    private String name;
    private String email;
    private String password;
    private String staffId;
    private Long departmentId;
    private Integer year;
}
