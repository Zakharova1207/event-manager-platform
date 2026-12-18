package dev.nagikh.eventmanager.dto;

import dev.nagikh.eventmanager.service.Location;
import org.springframework.stereotype.Component;

@Component
public class LocationDtoConvertor {

    public Location toDomain(LocationDto locationDto) {
        return new Location(
                null,
                locationDto.name(),
                locationDto.address(),
                locationDto.capacity(),
                locationDto.description()
        );
    }

    public LocationDto toDto(Location location) {
        return new LocationDto(
                location.name(),
                location.address(),
                location.capacity(),
                location.description()
        );
    }
}