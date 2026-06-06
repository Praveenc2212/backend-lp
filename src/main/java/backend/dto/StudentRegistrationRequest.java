package backend.dto;

import lombok.Data;

@Data
public class StudentRegistrationRequest {
    private String name;
    private String email;
    private String password;
    private String rollNumber;
    private Long departmentId;
    private String section;
    private Integer year;
}
