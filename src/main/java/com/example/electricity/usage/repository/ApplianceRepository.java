
package com.example.electricity.usage.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.electricity.usage.domain.Appliance;

public interface ApplianceRepository
        extends JpaRepository<Appliance, Long> {

    List<Appliance> findAllByUserId(Long userId);

    Optional<Appliance> findByIdAndUserId(Long id, Long userId);
}
