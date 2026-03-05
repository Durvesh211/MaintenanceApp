package com.durvesh.maintenanceapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.durvesh.maintenanceapp.entity.Asset;
import com.durvesh.maintenanceapp.entity.MaintenanceTask;
import com.durvesh.maintenanceapp.exception.ResourceNotFoundException;
import com.durvesh.maintenanceapp.repository.AssetRepository;
import com.durvesh.maintenanceapp.repository.MaintenanceTaskRepository;

@Service
public class MaintenanceTaskService {
	

    private final MaintenanceTaskRepository taskRepository;
    private final AssetRepository assetRepository;

    public MaintenanceTaskService(MaintenanceTaskRepository taskRepository,
    		AssetRepository assetRepository) {
        this.taskRepository = taskRepository;
        this.assetRepository = assetRepository;
    }

    public MaintenanceTask createTask(Long assetId, MaintenanceTask task) {
    	Asset asset = assetRepository.findById(assetId)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        task.setAsset(asset);
        task.setCompleted(false);
    	return taskRepository.save(task);
    }

    public List<MaintenanceTask> getTasksByAsset(Long assetId) {
        return taskRepository.findByAssetId(assetId);
    }
    
    public MaintenanceTask markCompleted(Long taskId) {
        MaintenanceTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));


   //     task.setAsset(assets);
        task.setCompleted(true);
        
        return taskRepository.save(task);
    }


    public List<MaintenanceTask> getAllTasks() {
        return taskRepository.findAll();
    }
}
	