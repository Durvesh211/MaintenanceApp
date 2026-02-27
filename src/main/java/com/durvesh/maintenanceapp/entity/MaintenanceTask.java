package com.durvesh.maintenanceapp.entity;

import java.time.LocalDate;




import com.durvesh.maintenanceapp.model.Asset;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "maintenance_tasks")
public class MaintenanceTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private boolean completed = false;

    private String description;

    private String priority; // LOW, MEDIUM, HIGH

    private String status; // OPEN, IN_PROGRESS, COMPLETED

    private LocalDate scheduledDate;
    
 // MANY tasks -> ONE asset
    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;

    public MaintenanceTask() {
    }

    public MaintenanceTask(String title, String description, String priority,
                           String status, LocalDate scheduledDate, Asset asset) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.scheduledDate = scheduledDate;
        this.asset = asset;
    }
    

    public boolean isCompleted() {   // 👈 must be isCompleted for boolean
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getScheduledDate() {
		return scheduledDate;
	}

	public void setScheduledDate(LocalDate scheduledDate) {
		this.scheduledDate = scheduledDate;
	}

	public Asset getAsset() {
		return asset;
	}

	public void setAsset(Asset asset) {
		this.asset = asset;
	}
    


}
