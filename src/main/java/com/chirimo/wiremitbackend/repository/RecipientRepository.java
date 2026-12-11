package  com.chirimo.wiremitbackend.repository;

import  com.chirimo.wiremitbackend.entity.Recipient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RecipientRepository extends JpaRepository<Recipient, Long> {
    boolean existsByOwnerCustomerIdAndRecipientCustomerIdAndActiveTrue(Long ownerId, Long targetId);
    Optional<Recipient> findByIdAndOwnerCustomerIdAndActiveTrue(Long id, Long ownerId);
    List<Recipient> findByOwnerCustomerIdAndActiveTrueOrderByCreatedAtDesc(Long ownerId);
}
