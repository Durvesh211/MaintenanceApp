package com.durvesh.maintenanceapp.entity;

import com.durvesh.maintenanceapp.model.AssetStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name="assets")
public class Asset {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message="Name is Required")
	@Size(min = 2, max = 50, message="Name must be in 2 to 50 characters")
	@Column(nullable = false)
	private String name;
	
	@NotBlank(message="Type is Required")
	@Column(nullable = false)
	private String type;
	
	@NotBlank(message="Location is Required")
	private String location;	
	
	@Enumerated(EnumType.STRING)
	private AssetStatus status;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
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
	public AssetStatus getStatus() {
		return status;
	}
	public void setStatus(AssetStatus status) {
		this.status = status;
	}
	public Asset() {
		
	}
	public Asset(String name, String type, String location, AssetStatus status) {
		super();
		this.name = name;
		this.type = type;
		this.location = location;
		this.status = status;
	}
	

}
