package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.ContractDto;
import com.noms.entity.Contract;
import com.noms.enums.ContractStatus;
import com.noms.repository.ContractRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class ContractService {

    private final ContractRepository contractRepository;
    private final ModelMapper modelMapper;

    public ContractService(ContractRepository contractRepository, ModelMapper modelMapper) {
        this.contractRepository = contractRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public ContractDto createContract(ContractDto contractDto) {
        Contract contract = convertToEntity(contractDto);
        contract.setId(null);
        contract.setCreatedAt(LocalDateTime.now());
        contract.setUpdatedAt(LocalDateTime.now());
        contract.setStatus(ContractStatus.PENDING);
        contract.setAutoRenewal(false);
        Contract saved = contractRepository.save(contract);
        return convertToDto(saved);
    }

    // READ
    public List<ContractDto> getAllContracts() {
        return contractRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<ContractDto> getContractById(UUID id) {
        return contractRepository.findById(id).map(this::convertToDto);
    }

    public Optional<ContractDto> getContractByContractNumber(String contractNumber) {
        return contractRepository.findByContractNumber(contractNumber).map(this::convertToDto);
    }

    public List<ContractDto> getContractsByBoatId(UUID boatId) {
        return contractRepository.findByBoatId(boatId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ContractDto> getContractsByNodeId(UUID nodeId) {
        return contractRepository.findByNodeId(nodeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ContractDto> getContractsByStatus(ContractStatus status) {
        return contractRepository.findByStatus(status).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ContractDto> getContractsByDockId(UUID dockId) {
        return contractRepository.findByDockId(dockId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ContractDto> getContractsByMooringId(UUID mooringId) {
        return contractRepository.findByMooringId(mooringId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ContractDto> getActiveContracts() {
        return contractRepository.findByStatus(ContractStatus.ACTIVE).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ContractDto> getExpiringContracts(LocalDate beforeDate) {
        return contractRepository.findByEndDateBeforeAndStatus(beforeDate, ContractStatus.ACTIVE).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ContractDto> getContractsForAutoRenewal() {
        return contractRepository.findByAutoRenewalTrueAndStatus(ContractStatus.ACTIVE).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<ContractDto> updateContract(UUID id, ContractDto contractDto) {
        return contractRepository.findById(id)
                .map(existing -> {
                    existing.setContractNumber(contractDto.getContractNumber());
                    existing.setBoatId(contractDto.getBoatId());
                    existing.setDockId(contractDto.getDockId());
                    existing.setMooringId(contractDto.getMooringId());
                    existing.setNodeId(contractDto.getNodeId());
                    existing.setStartDate(contractDto.getStartDate());
                    existing.setEndDate(contractDto.getEndDate());
                    existing.setStatus(contractDto.getStatus());
                    existing.setMonthlyFee(contractDto.getMonthlyFee());
                    existing.setDepositAmount(contractDto.getDepositAmount());
                    existing.setTermsAndConditions(contractDto.getTermsAndConditions());
                    existing.setSpecialConditions(contractDto.getSpecialConditions());
                    existing.setAutoRenewal(contractDto.getAutoRenewal());
                    existing.setCreatedBy(contractDto.getCreatedBy());
                    existing.setApprovedBy(contractDto.getApprovedBy());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return convertToDto(contractRepository.save(existing));
                });
    }

    public boolean updateContractStatus(UUID id, ContractStatus status) {
        return contractRepository.findById(id)
                .map(contract -> {
                    contract.setStatus(status);
                    contract.setUpdatedAt(LocalDateTime.now());
                    contractRepository.save(contract);
                    return true;
                }).orElse(false);
    }

    public boolean approveContract(UUID id, UUID approvedBy) {
        return contractRepository.findById(id)
                .map(contract -> {
                    contract.setStatus(ContractStatus.ACTIVE);
                    contract.setApprovedBy(approvedBy);
                    contract.setUpdatedAt(LocalDateTime.now());
                    contractRepository.save(contract);
                    return true;
                }).orElse(false);
    }

    public boolean renewContract(UUID id, LocalDate newEndDate) {
        return contractRepository.findById(id)
                .map(contract -> {
                    contract.setEndDate(newEndDate);
                    contract.setStatus(ContractStatus.ACTIVE);
                    contract.setUpdatedAt(LocalDateTime.now());
                    contractRepository.save(contract);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public void deleteContract(UUID id) {
        contractRepository.deleteById(id);
    }

    public void deleteContractsByBoatId(UUID boatId) {
        contractRepository.deleteByBoatId(boatId);
    }

    // UTILITY
    public boolean existsByContractNumber(String contractNumber) {
        return contractRepository.existsByContractNumber(contractNumber);
    }

    public long getTotalContractCount() {
        return contractRepository.count();
    }

    public long getContractCountByStatus(ContractStatus status) {
        return contractRepository.countByStatus(status);
    }

    public boolean isContractActive(UUID id) {
        return contractRepository.findById(id)
                .map(contract -> contract.getStatus() == ContractStatus.ACTIVE)
                .orElse(false);
    }

    private ContractDto convertToDto(Contract contract) {
        return modelMapper.map(contract, ContractDto.class);
    }

    private Contract convertToEntity(ContractDto contractDto) {
        return modelMapper.map(contractDto, Contract.class);
    }
}
