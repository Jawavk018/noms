package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.BulletinDto;
import com.noms.entity.Bulletin;
import com.noms.enums.BulletinPriority;
import com.noms.enums.BulletinStatus;
import com.noms.repository.BulletinRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class BulletinService {

    private final BulletinRepository bulletinRepository;
    private final ModelMapper modelMapper;

    public BulletinService(BulletinRepository bulletinRepository, ModelMapper modelMapper) {
        this.bulletinRepository = bulletinRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public BulletinDto createBulletin(BulletinDto bulletinDto) {
        Bulletin bulletin = modelMapper.map(bulletinDto, Bulletin.class);
        bulletin.setId(null);
        bulletin.setCreatedAt(LocalDateTime.now());
        bulletin.setUpdatedAt(LocalDateTime.now());
        bulletin.setStatus(BulletinStatus.ACTIVE); // Default status
        Bulletin saved = bulletinRepository.save(bulletin);
        return modelMapper.map(saved, BulletinDto.class);
    }

    // READ
    public List<BulletinDto> getAllBulletins() {
        return bulletinRepository.findAll().stream()
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    public Optional<BulletinDto> getBulletinById(UUID id) { // Changed ID type to UUID
        return bulletinRepository.findById(id).map(bulletin -> modelMapper.map(bulletin, BulletinDto.class));
    }

    public List<BulletinDto> getBulletinsByNodeId(UUID nodeId) {
        return bulletinRepository.findByNodeId(nodeId).stream()
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    public List<BulletinDto> getBulletinsByPriority(BulletinPriority priority) {
        return bulletinRepository.findByPriority(priority).stream()
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    public List<BulletinDto> getBulletinsByStatus(BulletinStatus status) {
        return bulletinRepository.findByStatus(status).stream()
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    public List<BulletinDto> getActiveBulletins() {
        LocalDate now = LocalDate.now();
        return bulletinRepository.findByStatus(BulletinStatus.ACTIVE).stream()
                .filter(b -> (b.getStartDate().isBefore(now) || b.getStartDate().isEqual(now)) &&
                             (b.getEndDate() == null || b.getEndDate().isAfter(now) || b.getEndDate().isEqual(now)))
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    public List<BulletinDto> getBulletinsByCreatedBy(UUID createdBy) {
        return bulletinRepository.findByCreatedBy(createdBy).stream()
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    public List<BulletinDto> getBulletinsByReportedBy(String reportedBy) {
        return bulletinRepository.findByReportedBy(reportedBy).stream()
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    public List<BulletinDto> searchBulletinsByTitle(String title) {
        return bulletinRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(bulletin -> modelMapper.map(bulletin, BulletinDto.class))
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<BulletinDto> updateBulletin(UUID id, BulletinDto bulletinDto) { // Changed ID type to UUID
        return bulletinRepository.findById(id)
                .map(existing -> {
                    existing.setNodeId(bulletinDto.getNodeId());
                    existing.setTitle(bulletinDto.getTitle());
                    existing.setContent(bulletinDto.getContent());
                    existing.setPriority(bulletinDto.getPriority());
                    existing.setStatus(bulletinDto.getStatus());
                    existing.setStartDate(bulletinDto.getStartDate());
                    existing.setEndDate(bulletinDto.getEndDate());
                    existing.setCreatedBy(bulletinDto.getCreatedBy());
                    existing.setReportedBy(bulletinDto.getReportedBy());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(bulletinRepository.save(existing), BulletinDto.class);
                });
    }

    public boolean updateBulletinStatus(UUID id, BulletinStatus status) { // Changed ID type to UUID
        return bulletinRepository.findById(id)
                .map(bulletin -> {
                    bulletin.setStatus(status);
                    bulletin.setUpdatedAt(LocalDateTime.now());
                    bulletinRepository.save(bulletin);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public boolean deleteBulletin(UUID id) { // Changed ID type to UUID
        if (bulletinRepository.existsById(id)) {
            bulletinRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public void deleteBulletinsByNodeId(UUID nodeId) {
        bulletinRepository.deleteByNodeId(nodeId);
    }

    // UTILITY
    public long getTotalBulletinCount() {
        return bulletinRepository.count();
    }

    public long getActiveBulletinCount() {
        LocalDate now = LocalDate.now();
        return bulletinRepository.findByStatus(BulletinStatus.ACTIVE).stream()
                .filter(b -> (b.getStartDate().isBefore(now) || b.getStartDate().isEqual(now)) &&
                             (b.getEndDate() == null || b.getEndDate().isAfter(now) || b.getEndDate().isEqual(now)))
                .count();
    }

    public long getExpiredBulletinCount() {
        LocalDate now = LocalDate.now();
        return bulletinRepository.findByEndDateBeforeAndStatus(now, BulletinStatus.ACTIVE).size();
    }
}
