package com.durvesh.maintenanceapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.durvesh.maintenanceapp.entity.MaintenanceTask;

public interface MaintenanceTaskRepository extends JpaRepository <MaintenanceTask, Long>{
	List<MaintenanceTask> findByAssetId(Long assetId);
	
	List<MaintenanceTask> findByCompleted(boolean completed);

}
