package dev.nagikh.eventmanager.controller;

import dev.nagikh.eventmanager.dto.LocationDto;
import dev.nagikh.eventmanager.dto.LocationDtoConvertor;
import dev.nagikh.eventmanager.service.LocationService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/locations")
public class LocationController {
    private final LocationService locationService;
    private final LocationDtoConvertor locationDtoConvertor;

    public LocationController(LocationService locationService, LocationDtoConvertor locationDtoConvertor) {
        this.locationService = locationService;
        this.locationDtoConvertor = locationDtoConvertor;
    }

    @PostMapping
    public ResponseEntity<LocationDto> create(@Valid @RequestBody
                                              LocationDto request) {
        log.info(
                "Вызван POST /locations: name={}, address={}, capacity={}, description={}",
                request.name(),
                request.address(),
                request.capacity(),
                request.description()
        );
        var result = locationService.save(locationDtoConvertor.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(locationDtoConvertor.toDto(result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationDto> update(@PathVariable Long id, @RequestBody LocationDto request) {
        log.info(
                "Вызван PUT /locations/{}: name={}, address={}, capacity={}, description={}",
                id,
                request.name(),
                request.address(),
                request.capacity(),
                request.description()
        );
        var result = locationService.update(id, locationDtoConvertor.toDomain(request));
        return ResponseEntity.ok(locationDtoConvertor.toDto(result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationDto> getLocation(@PathVariable Long id) {
        log.info(
                "Вызван GET /locations/{}",
                id
        );
        return ResponseEntity.status(HttpStatus.OK).body(locationDtoConvertor.toDto(locationService.findById(id)));
    }

    @GetMapping()
    public ResponseEntity<List<LocationDto>> getLocation() {
        log.info(
                "Вызван GET /locations"
        );
        return ResponseEntity.status(HttpStatus.OK).body(locationService.findAll()
                .stream()
                .map(locationDtoConvertor::toDto)
                .toList());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        log.info(
                "Вызван DELETE /locations/{}",
                id
        );
        locationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}