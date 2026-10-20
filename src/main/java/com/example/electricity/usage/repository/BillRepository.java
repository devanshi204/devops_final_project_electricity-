
package com.example.electricity.usage.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.electricity.usage.domain.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findAllByUserId(Long userId);

    Optional<Bill> findByIdAndUserId(Long id, Long userId);
}
