package backend.entity;


import backend.Roles;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private String email;

    @Enumerated(EnumType.STRING)
    private Roles role;

    // These should all be mappedBy, as the foreign keys live in the child entities.
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Student studentInfo;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Staff staffInfo;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private HOD hodInfo;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Warden wardenInfo;



}