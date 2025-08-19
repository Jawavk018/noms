package com.noms.controller;

import com.noms.dto.ContractDto;
import com.noms.enums.ContractStatus;
import com.noms.service.ContractService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/contracts")
@Tag(name = "Contracts Controller", description = "APIs for contract management")
@Validated
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new contract", description = "Creates a new contract in the system")
    public ResponseEntity<ContractDto> createContract(@Valid @RequestBody ContractDto contractDto) {
        ContractDto createdContract = contractService.createContract(contractDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdContract);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all contracts", description = "Retrieves all contracts from the system")
    public ResponseEntity<List<ContractDto>> getAllContracts() {
        List<ContractDto> contracts = contractService.getAllContracts();
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get contract by ID", description = "Retrieves a contract by its ID")
    public ResponseEntity<ContractDto> getContractById(@Parameter(description = "Contract ID") @PathVariable UUID id) {
        Optional<ContractDto> contract = contractService.getContractById(id);
        return contract.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/number/{contractNumber}")
    @Operation(summary = "Get contract by contract number", description = "Retrieves a contract by its contract number")
    public ResponseEntity<ContractDto> getContractByContractNumber(@Parameter(description = "Contract number") @PathVariable String contractNumber) {
        Optional<ContractDto> contract = contractService.getContractByContractNumber(contractNumber);
        return contract.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/boat/{boatId}")
    @Operation(summary = "Get contracts by boat ID", description = "Retrieves all contracts for a specific boat")
    public ResponseEntity<List<ContractDto>> getContractsByBoatId(@Parameter(description = "Boat ID") @PathVariable UUID boatId) {
        List<ContractDto> contracts = contractService.getContractsByBoatId(boatId);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get contracts by node ID", description = "Retrieves all contracts for a specific node")
    public ResponseEntity<List<ContractDto>> getContractsByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<ContractDto> contracts = contractService.getContractsByNodeId(nodeId);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get contracts by status", description = "Retrieves all contracts with a specific status")
    public ResponseEntity<List<ContractDto>> getContractsByStatus(@Parameter(description = "Contract status") @PathVariable ContractStatus status) {
        List<ContractDto> contracts = contractService.getContractsByStatus(status);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/dock/{dockId}")
    @Operation(summary = "Get contracts by dock ID", description = "Retrieves all contracts for a specific dock")
    public ResponseEntity<List<ContractDto>> getContractsByDockId(@Parameter(description = "Dock ID") @PathVariable UUID dockId) {
        List<ContractDto> contracts = contractService.getContractsByDockId(dockId);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/mooring/{mooringId}")
    @Operation(summary = "Get contracts by mooring ID", description = "Retrieves all contracts for a specific mooring")
    public ResponseEntity<List<ContractDto>> getContractsByMooringId(@Parameter(description = "Mooring ID") @PathVariable UUID mooringId) {
        List<ContractDto> contracts = contractService.getContractsByMooringId(mooringId);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/active")
    @Operation(summary = "Get active contracts", description = "Retrieves all active contracts")
    public ResponseEntity<List<ContractDto>> getActiveContracts() {
        List<ContractDto> contracts = contractService.getActiveContracts();
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/expiring")
    @Operation(summary = "Get expiring contracts", description = "Retrieves contracts expiring before a specific date")
    public ResponseEntity<List<ContractDto>> getExpiringContracts(
            @Parameter(description = "Before date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate beforeDate) {
        List<ContractDto> contracts = contractService.getExpiringContracts(beforeDate);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/auto-renewal")
    @Operation(summary = "Get contracts for auto renewal", description = "Retrieves contracts eligible for auto renewal")
    public ResponseEntity<List<ContractDto>> getContractsForAutoRenewal() {
        List<ContractDto> contracts = contractService.getContractsForAutoRenewal();
        return ResponseEntity.ok(contracts);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update contract", description = "Updates a contract completely")
    public ResponseEntity<ContractDto> updateContract(@Parameter(description = "Contract ID") @PathVariable UUID id,
                                                    @Valid @RequestBody ContractDto contractDto) {
        Optional<ContractDto> updatedContract = contractService.updateContract(id, contractDto);
        return updatedContract.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update contract status", description = "Updates the status of a contract")
    public ResponseEntity<Void> updateContractStatus(@Parameter(description = "Contract ID") @PathVariable UUID id,
                                                    @Parameter(description = "New status") @RequestParam ContractStatus status) {
        boolean updated = contractService.updateContractStatus(id, status);
        return updated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/approve")
    @Operation(summary = "Approve contract", description = "Approves a contract")
    public ResponseEntity<Void> approveContract(@Parameter(description = "Contract ID") @PathVariable UUID id,
                                              @Parameter(description = "Approved by user ID") @RequestParam UUID approvedBy) {
        boolean approved = contractService.approveContract(id, approvedBy);
        return approved ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/renew")
    @Operation(summary = "Renew contract", description = "Renews a contract with a new end date")
    public ResponseEntity<Void> renewContract(@Parameter(description = "Contract ID") @PathVariable UUID id,
                                            @Parameter(description = "New end date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate newEndDate) {
        boolean renewed = contractService.renewContract(id, newEndDate);
        return renewed ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete contract", description = "Deletes a contract from the system")
    public ResponseEntity<Void> deleteContract(@Parameter(description = "Contract ID") @PathVariable UUID id) {
        contractService.deleteContract(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/boat/{boatId}")
    @Operation(summary = "Delete contracts by boat", description = "Deletes all contracts for a specific boat")
    public ResponseEntity<Void> deleteContractsByBoatId(@Parameter(description = "Boat ID") @PathVariable UUID boatId) {
        contractService.deleteContractsByBoatId(boatId);
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/count")
    @Operation(summary = "Get total contract count", description = "Returns the total number of contracts")
    public ResponseEntity<Long> getTotalContractCount() {
        long count = contractService.getTotalContractCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/status/{status}")
    @Operation(summary = "Get contract count by status", description = "Returns the number of contracts with a specific status")
    public ResponseEntity<Long> getContractCountByStatus(@Parameter(description = "Contract status") @PathVariable ContractStatus status) {
        long count = contractService.getContractCountByStatus(status);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/{id}/active")
    @Operation(summary = "Check if contract is active", description = "Checks if a contract is active")
    public ResponseEntity<Boolean> isContractActive(@Parameter(description = "Contract ID") @PathVariable UUID id) {
        boolean active = contractService.isContractActive(id);
        return ResponseEntity.ok(active);
    }

    @GetMapping("/exists/number/{contractNumber}")
    @Operation(summary = "Check if contract number exists", description = "Checks if a contract number already exists")
    public ResponseEntity<Boolean> existsByContractNumber(@Parameter(description = "Contract number") @PathVariable String contractNumber) {
        boolean exists = contractService.existsByContractNumber(contractNumber);
        return ResponseEntity.ok(exists);
    }
}
