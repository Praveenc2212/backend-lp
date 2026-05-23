package backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hod")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HOD {
    @Id
    private Long id;
    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    private String staffId;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private Integer year;

}