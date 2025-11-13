package repository;

import model.SuspiciousPhoneTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SuspiciousPhoneTransferRepository extends JpaRepository<SuspiciousPhoneTransfer , Integer> {

    List<SuspiciousPhoneTransfer> findBySuspiciousTrueOrBlockedTrue();

    Optional<SuspiciousPhoneTransfer> findById(Integer id);

}
