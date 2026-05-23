package backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    private Long id; // matches user id

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    @Column(unique = true)
    private String rollNumber;

    @ManyToOne
    @JoinColumn(name = "department_id") // foreign key column in students table
    private Department department;

    private String section;
    private Integer year;
}
