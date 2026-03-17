package com.swp391.condocare_swp.service;

import com.swp391.condocare_swp.entity.Apartment;
import com.swp391.condocare_swp.entity.Fee;
import com.swp391.condocare_swp.repository.ApartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApartmentService {

    private final ApartmentRepository apartmentRepository;

    public Page<Apartment> getApartmentsPaginated(String keyword, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by("building.name").ascending().and(Sort.by("number").ascending()));
        if (keyword != null && !keyword.trim().isEmpty()) {
            return apartmentRepository.findByNumberContainingIgnoreCase(keyword.trim(), pageable);
        }
        return apartmentRepository.findAll(pageable);
    }

    public Apartment getApartmentById(String id) {
        return apartmentRepository.findById(id).orElse(null);
    }

    // ĐÃ SỬA: Bỏ tham số Staff
    @Transactional
    public void saveApartment(Apartment apartment) {
        if (apartment.getFees() != null) {
            for (Fee fee : apartment.getFees()) {
                fee.setApartment(apartment); // Chỉ cần map ngược lại Căn hộ
            }
        }
        apartmentRepository.save(apartment);
    }

    @Transactional
    public void deleteApartment(String id) {
        apartmentRepository.deleteById(id);
    }

    public boolean checkDuplicateApartment(String buildingId, Integer floor, String number) {
        return apartmentRepository.existsByBuildingIdAndFloorAndNumber(buildingId, floor, number);
    }

    public Page<Apartment> filterApartments(String keyword, String buildingId,
                                            Apartment.ApartmentStatus status,
                                            Apartment.RentalStatus rentalStatus,
                                            int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize,
                Sort.by("building.name").ascending().and(Sort.by("number").ascending()));
        return apartmentRepository.filterApartments(keyword, buildingId, status, rentalStatus, pageable);
    }

    // Thêm hàm này vào trong class ApartmentService

    public List<Apartment> getApartmentsByBuilding(String buildingId) {
        return apartmentRepository.findByBuildingId(buildingId);
    }
}