package br.com.f1data.F1_DeepDive.repository;

import br.com.f1data.F1_DeepDive.domain.Constructor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConstructorRepository extends JpaRepository<Constructor, Long> {
    Optional<Constructor> findByExternalId(String externalId);
}
