package repository;

import model.SuspiciousAccountTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import service.SuspiciousTransferService;

import java.util.List;
import java.util.Optional;

@Repository
public interface SuspiciousAccountTransferRepository extends JpaRepository<SuspiciousAccountTransfer , Integer> {

    List<SuspiciousAccountTransfer> findBySuspiciousTrueOrBlockedTrue();
    Optional<SuspiciousAccountTransfer> findById(Integer id);

}
