package com.example.CRS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CRS.entity.CRS_Entity;
@Repository
public interface CRS_Repository extends JpaRepository<CRS_Entity, Long>{

}
