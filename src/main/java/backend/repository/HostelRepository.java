package backend.repository;

import backend.entity.HostelBlock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HostelRepository extends JpaRepository<HostelBlock, Long> {
    
}
