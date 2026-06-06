package backend.dto;


import lombok.Data;

@Data
public class WardenRegistrationRequest {
    private String name;
    private String email;
    private String password;
    private String wardenId;
    private Long blockId; // Reference to HostelBlock entity
}