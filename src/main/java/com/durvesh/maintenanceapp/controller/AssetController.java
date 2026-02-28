package com.durvesh.maintenanceapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.durvesh.maintenanceapp.dto.AssetRequestDTO;
import com.durvesh.maintenanceapp.dto.AssetResponseDTO;
import com.durvesh.maintenanceapp.entity.Asset;
import com.durvesh.maintenanceapp.service.AssetService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/assets")
public class AssetController {

    private final AssetService assetService;

    
    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @PostMapping
    public AssetResponseDTO createAsset(@Valid @RequestBody AssetRequestDTO asset) {
        return assetService.createAsset(asset);
    }

    @GetMapping
    public Page<AssetResponseDTO> getAllAssets(Pageable pageable) {
        return assetService.getAllAssets(pageable);
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
    }
    
    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id, 
    						 @Valid @RequestBody Asset updatedAsset) {
    	
    	return assetService.updateAsset(id, updatedAsset);
    	
    }
    
    @GetMapping("/search")
    public List<Asset> searchAssets(@RequestParam(required=false) String name, @RequestParam (required=false) String status){
    	
    	return assetService.searchAssets(name, status);
    	
    }
}
