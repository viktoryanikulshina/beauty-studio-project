package com.rubeshka.springapp.repository;

import com.rubeshka.springapp.model.BeautyService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<BeautyService, Long> {
}
