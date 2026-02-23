package crm.example.repo;

import crm.example.entity.Website;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WebsiteRepository  extends JpaRepository<Website,Long> {
    Optional<Website> findByApiKeyAndActiveTrue(String apiKey);
    boolean existsByDomain(String domain);

}
