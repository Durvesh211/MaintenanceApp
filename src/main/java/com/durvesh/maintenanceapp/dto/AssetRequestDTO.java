package com.durvesh.maintenanceapp.dto;

import jakarta.validation.constraints.NotBlank;

public class AssetRequestDTO {

	@NotBlank(message = "Name is required")
	private String name;
	
	@NotBlank(message = "Type is required")
	private String type;
	
	@NotBlank(message = "Location is required")
	private String location;
	
	@NotBlank(message = "Status is required")
	private String status;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}


}
