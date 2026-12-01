package br.com.f1data.F1_DeepDive.repository;

import br.com.f1data.F1_DeepDive.domain.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByExternalId(String externalId);
}
