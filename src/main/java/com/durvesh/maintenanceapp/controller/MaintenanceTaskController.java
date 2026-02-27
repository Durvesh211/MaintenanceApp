
package com.durvesh.maintenanceapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.durvesh.maintenanceapp.entity.MaintenanceTask;
import com.durvesh.maintenanceapp.service.MaintenanceTaskService;
@CrossOrigin(origins = "http://localhost:3000")
@RestController

@RequestMapping("/api/tasks")
public class MaintenanceTaskController {

    private final MaintenanceTaskService taskService;

    public MaintenanceTaskController(MaintenanceTaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/asset/{assetId}")
    public MaintenanceTask createTask(
            @PathVariable Long assetId,
            @RequestBody MaintenanceTask task) {

        return taskService.createTask(assetId, task);
    }

    @GetMapping("/asset/{assetId}")
    public List<MaintenanceTask> getTasksForAsset(
            @PathVariable Long assetId) {

        return taskService.getTasksByAsset(assetId);
    }

    @PutMapping("/{taskId}/complete")
    public MaintenanceTask markCompleted(
            @PathVariable Long taskId) {

        return taskService.markCompleted(taskId);
    }
}
