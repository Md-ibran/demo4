package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {

}
