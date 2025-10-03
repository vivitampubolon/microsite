package id.co.fifgroup.microsite.repository;

import id.co.fifgroup.microsite.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContractRepository extends JpaRepository<Contract, Long> {
    Optional<Contract> findByContractNo(String contractNo);
}
