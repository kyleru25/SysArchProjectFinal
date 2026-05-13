package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.example.demo.Model.DutyPlace;

public interface DutyPlaceRepository extends JpaRepository<DutyPlace, Integer> {

    boolean existsByDutyPlaceName(String dutyPlaceName);

    boolean existsByDutyPlaceAddress(String dutyPlaceAddress);

    Optional<DutyPlace> findByDutyPlaceName(String dutyPlaceName);
}
