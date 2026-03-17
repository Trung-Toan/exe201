package com.swp391.condocare_swp.repository;

import com.swp391.condocare_swp.entity.Fee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeeRepository extends JpaRepository<Fee, String> {
    List<Fee> findByApartmentId(String apartmentId);
}