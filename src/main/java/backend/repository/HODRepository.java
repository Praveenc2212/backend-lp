package backend.repository;

import backend.entity.HOD;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HODRepository extends JpaRepository<HOD, Long> {
    boolean existsByStaffId(String staffId);
}