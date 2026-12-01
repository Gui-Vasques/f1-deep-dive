package br.com.f1data.F1_DeepDive.repository;

import br.com.f1data.F1_DeepDive.domain.Championship;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChampionshipRepository extends JpaRepository<Championship, Integer> {
}
