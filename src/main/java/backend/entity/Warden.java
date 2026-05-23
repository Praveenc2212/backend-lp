package backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "warden")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Warden {
    @Id
    private Long id;
    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    private String wardenId;

    @OneToOne
    private HostelBlock blockName;
}
