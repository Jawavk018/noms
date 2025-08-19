package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.TrackDto;
import com.noms.entity.Track;
import com.noms.repository.TrackRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TrackService {

    private final TrackRepository trackRepository;
    private final ModelMapper modelMapper;

    public TrackService(TrackRepository trackRepository, ModelMapper modelMapper) {
        this.trackRepository = trackRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public TrackDto createTrack(TrackDto trackDto) {
        Track track = convertToEntity(trackDto);
        track.setId(null);
        track.setTimestamp(LocalDateTime.now());
        track.setSource("GPS");
        Track saved = trackRepository.save(track);
        return convertToDto(saved);
    }

    public List<TrackDto> createTracks(List<TrackDto> trackDtos) {
        List<Track> tracks = trackDtos.stream()
                .map(this::convertToEntity)
                .peek(track -> {
                    track.setId(null);
                    if (track.getTimestamp() == null) {
                        track.setTimestamp(LocalDateTime.now());
                    }
                    if (track.getSource() == null) {
                        track.setSource("GPS");
                    }
                })
                .collect(Collectors.toList());
        
        List<Track> savedTracks = trackRepository.saveAll(tracks);
        return savedTracks.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // READ
    public List<TrackDto> getAllTracks() {
        return trackRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<TrackDto> getTrackById(UUID id) {
        return trackRepository.findById(id).map(this::convertToDto);
    }

    public List<TrackDto> getTracksByBoatId(UUID boatId) {
        return trackRepository.findByBoatIdOrderByTimestampDesc(boatId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<TrackDto> getTracksByNodeId(UUID nodeId) {
        return trackRepository.findByNodeId(nodeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<TrackDto> getTracksByBoatIdAndTimeRange(UUID boatId, LocalDateTime startTime, LocalDateTime endTime) {
        return trackRepository.findByBoatIdAndTimestampBetweenOrderByTimestampDesc(boatId, startTime, endTime).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<TrackDto> getRecentTracksByBoatId(UUID boatId, int limit) {
        return trackRepository.findTop10ByBoatIdOrderByTimestampDesc(boatId).stream()
                .limit(limit)
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<TrackDto> getLatestTrackByBoatId(UUID boatId) {
        return trackRepository.findFirstByBoatIdOrderByTimestampDesc(boatId).map(this::convertToDto);
    }

    public List<TrackDto> getTracksByLocationRange(BigDecimal minLat, BigDecimal maxLat, BigDecimal minLng, BigDecimal maxLng) {
        return trackRepository.findByLocationLatBetweenAndLocationLngBetween(minLat, maxLat, minLng, maxLng).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<TrackDto> updateTrack(UUID id, TrackDto trackDto) {
        return trackRepository.findById(id)
                .map(existing -> {
                    existing.setBoatId(trackDto.getBoatId());
                    existing.setNodeId(trackDto.getNodeId());
                    existing.setLocationLat(trackDto.getLocationLat());
                    existing.setLocationLng(trackDto.getLocationLng());
                    existing.setSpeedKnots(trackDto.getSpeedKnots());
                    existing.setHeadingDegrees(trackDto.getHeadingDegrees());
                    existing.setSource(trackDto.getSource());
                    return convertToDto(trackRepository.save(existing));
                });
    }

    // DELETE
    public void deleteTrack(UUID id) {
        trackRepository.deleteById(id);
    }

    public void deleteTracksByBoatId(UUID boatId) {
        trackRepository.deleteByBoatId(boatId);
    }

    public void deleteOldTracks(LocalDateTime beforeDate) {
        trackRepository.deleteByTimestampBefore(beforeDate);
    }

    // UTILITY
    public long getTotalTrackCount() {
        return trackRepository.count();
    }

    public long getTrackCountByBoatId(UUID boatId) {
        return trackRepository.countByBoatId(boatId);
    }

    private TrackDto convertToDto(Track track) {
        return modelMapper.map(track, TrackDto.class);
    }

    private Track convertToEntity(TrackDto trackDto) {
        return modelMapper.map(trackDto, Track.class);
    }
}
