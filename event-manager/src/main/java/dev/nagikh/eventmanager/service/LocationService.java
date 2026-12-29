package dev.nagikh.eventmanager.service;

import dev.nagikh.eventmanager.repository.LocationRepository;
import dev.nagikh.eventmanager.entity.LocationEntity;
import dev.nagikh.eventmanager.entity.LocationEntityConvertor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
public class LocationService {
    private final LocationRepository locationRepository;
    private final LocationEntityConvertor locationEntityConvertor;

    public LocationService(LocationRepository locationRepository, LocationEntityConvertor locationEntityConvertor) {
        this.locationRepository = locationRepository;
        this.locationEntityConvertor = locationEntityConvertor;
    }

    @Transactional
    public Location save(Location location) {
        if (location.id() != null) {
            throw new IllegalArgumentException("Id для локации не должен быть передан");
        }
        var entityToSave = locationEntityConvertor.toEntity(location);

        var locationSaved = locationEntityConvertor.toDomain(
                locationRepository.save(entityToSave));
        log.info(
                "Локация name = {} сохранена успешно", locationSaved.name());
        return locationSaved;
    }

    @Transactional
    public Location findById(Long id) {
        return locationEntityConvertor.toDomain(
                locationRepository.findById(id)
                        .orElseThrow(() -> new NoSuchElementException("Такой локации нет id=%s".formatted(id)))
        );
    }

    @Transactional
    public List<Location> findAll() {
        var locationsFound = locationRepository.findAll()
                .stream()
                .map(locationEntityConvertor::toDomain)
                .toList();
        log.info(
                "Найдено {} локаций", locationsFound.size());
        return locationsFound;
    }

    @Transactional
    public Location update(Long id, Location location) {
        LocationEntity locationEntity = locationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Локация не найдена"));
        locationEntity.setName(location.name());
        locationEntity.setAddress(location.address());
        locationEntity.setCapacity(location.capacity());
        locationEntity.setDescription(location.description());

        var locationSaved = locationEntityConvertor.toDomain(
                locationRepository.save(locationEntity));
        log.info(
                "Локация name = {} обновлена успешно", locationSaved.name());
        return locationSaved;
    }

    @Transactional
    public void delete(Long id) {
        LocationEntity locationEntity = locationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Локация не найдена"));
        locationRepository.delete(locationEntity);
        log.info(
                "Локация name = {} успешно удалена", locationEntity.getName());
    }
}
