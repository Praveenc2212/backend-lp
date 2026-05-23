package backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tutor_assignment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TutorAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "staff_id")
    private Staff staff; // This staff is the tutor

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
    private String section;
    private Integer year;
    private boolean active; // set default in application/service if needed
}