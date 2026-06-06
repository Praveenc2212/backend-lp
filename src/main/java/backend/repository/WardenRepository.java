package backend.repository;


import backend.entity.Warden;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WardenRepository extends JpaRepository<Warden, Long> {
    boolean existsByWardenId(String wardenId);
}