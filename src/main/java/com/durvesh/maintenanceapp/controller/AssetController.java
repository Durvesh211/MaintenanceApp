package com.durvesh.maintenanceapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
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
import com.durvesh.maintenanceapp.config.JwtUtil;
import com.durvesh.maintenanceapp.dto.ApiResponse;
import com.durvesh.maintenanceapp.dto.AssetRequestDTO;
import com.durvesh.maintenanceapp.dto.AssetResponseDTO;
import com.durvesh.maintenanceapp.entity.Asset;
import com.durvesh.maintenanceapp.service.AssetService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/assets")
public class AssetController {

    private final JwtUtil jwtUtil;

    private final AssetService assetService;

    
    public AssetController(AssetService assetService, JwtUtil jwtUtil) {
        this.assetService = assetService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<@Valid AssetRequestDTO>> createAsset(@Valid @RequestBody AssetRequestDTO asset) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Asset created successfully", asset));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<AssetResponseDTO>>> getAllAssets(Pageable pageable) {
    	Page<AssetResponseDTO> page = assetService.getAllAssets(pageable);
    	System.out.println("hit endpoint");
    	return ResponseEntity.ok(new ApiResponse<>(true, "Asset fetched Successfully",page));
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
    }
    // Method changed 
  //  public ResponseEntity<AssetResponseDTO> updateAsset(@PathVariable Long id, 
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AssetResponseDTO>> updateAsset(@PathVariable Long id, 
    						 @Valid @RequestBody AssetRequestDTO dto) {
    	
    	AssetResponseDTO created = assetService.createAsset(dto);
    	
    	return ResponseEntity.ok(new ApiResponse<>(true, "Asset Created", created));
    	
    }
    
    @GetMapping("/search")
    public List<Asset> searchAssets(@RequestParam(required=false) String name, @RequestParam (required=false) String status){
    	
    	return assetService.searchAssets(name, status);
    	
    }
}
