package com.durvesh.maintenanceapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.durvesh.maintenanceapp.exception.ResourceNotFoundException;
import com.durvesh.maintenanceapp.model.Asset;
import com.durvesh.maintenanceapp.repository.AssetRepository;

@Service
public class AssetService {
	
	
	private final AssetRepository assetRepository;

    // Constructor Injection (BEST PRACTICE)
    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public Asset createAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id " + id));
    }

    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }

	public Asset updateAsset(Long id, Asset updatedAsset) {
		Asset existing = assetRepository.findById(id).orElseThrow(()-> new RuntimeException("Asset not found"));
		existing.setLocation(updatedAsset.getLocation());
		existing.setName(updatedAsset.getName());
		existing.setStatus(updatedAsset.getStatus());
		existing.setType(updatedAsset.getType());
		
		

		return assetRepository.save(existing);
	}
	

}
