package com.noms.repository;

import com.noms.entity.Contract;
import com.noms.enums.ContractStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContractRepository extends JpaRepository<Contract, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(Contract entity)
    // - saveAll(Iterable<Contract> entities)
    // - deleteById(UUID id)
    // - delete(Contract entity)
    // - deleteAll(Iterable<Contract> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    Optional<Contract> findByContractNumber(String contractNumber);
    List<Contract> findByBoatId(UUID boatId);
    List<Contract> findByNodeId(UUID nodeId);
    List<Contract> findByStatus(ContractStatus status);
    List<Contract> findByDockId(UUID dockId);
    List<Contract> findByMooringId(UUID mooringId);
    List<Contract> findByEndDateBeforeAndStatus(LocalDate date, ContractStatus status);
    List<Contract> findByAutoRenewalTrueAndStatus(ContractStatus status);
    void deleteByBoatId(UUID boatId);
    boolean existsByContractNumber(String contractNumber);
    long countByStatus(ContractStatus status);
}
