package dev.nagikh.eventmanager.repository;

import dev.nagikh.eventmanager.entity.LocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<LocationEntity, Long> {
}