package com.durvesh.maintenanceapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.durvesh.maintenanceapp.model.Asset;

@Repository
public interface AssetRepository extends JpaRepository<Asset,Long>{

}
