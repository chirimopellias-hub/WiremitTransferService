package  com.chirimo.wiremitbackend.repository;

import  com.chirimo.wiremitbackend.entity.Transfer;
import  com.chirimo.wiremitbackend.entity.TransferStatus;
import org.springframework.data.jpa.repository.*;
import jakarta.persistence.LockModeType;
import java.util.*;

public interface TransferRepository extends JpaRepository<Transfer,Long> {
 List<Transfer> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
 List<Transfer> findByCustomerIdAndStatusOrderByCreatedAtDesc(Long customerId,TransferStatus status);
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select t from Transfer t where t.id=:id and t.customerId=:customerId")
 Optional<Transfer> findOwnedByIdForUpdate(Long id,Long customerId);
 Optional<Transfer> findByIdAndCustomerId(Long id,Long customerId);
}
