package repository;


import model.SuspiciousCardTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SuspiciousCardTransferRepository extends JpaRepository<SuspiciousCardTransfer, Long> {

    List<SuspiciousCardTransfer> findBySuspiciousTrueOrCardBlockedTrue();

    Optional<SuspiciousCardTransfer> findById(Long id);
}
