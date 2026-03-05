package com.durvesh.maintenanceapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.durvesh.maintenanceapp.dto.AssetRequestDTO;
import com.durvesh.maintenanceapp.dto.AssetResponseDTO;
import com.durvesh.maintenanceapp.entity.Asset;
import com.durvesh.maintenanceapp.entity.AssetStatus;
import com.durvesh.maintenanceapp.exception.ResourceNotFoundException;
import com.durvesh.maintenanceapp.repository.AssetRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AssetService {
	
	
	private final AssetRepository assetRepository;


	
    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id " + id));
    }

    @Transactional
    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }

    @Transactional
	public AssetResponseDTO updateAsset(Long id, AssetRequestDTO dto) {
		Asset existing = assetRepository.findById(id).orElseThrow(()-> new RuntimeException("Asset not found"));
		existing.setLocation(dto.getLocation());
		existing.setName(dto.getName());
		existing.setStatus(AssetStatus.valueOf(dto.getStatus()));
		existing.setType(dto.getType());
		Asset saved = assetRepository.save(existing);
		return mapToResponseDTO(saved);
	}


	public List<Asset> searchAssets(String name, String status){
		if (name!= null&& status!=null) {
			return assetRepository.findByNameContainingIgnoreCaseAndStatusIgnoreCase(name, status);
		}
		else if (name != null) {
			return assetRepository.findByNameContainingIgnoreCase(name);
		}
		else if (status != null) {
			return assetRepository.findByStatusIgnoreCase(status);
		}
		else {
			return assetRepository.findAll();
		}
	}
	
	@Transactional
	public AssetResponseDTO createAsset(AssetRequestDTO dto) {
		Asset asset = new Asset();
		asset.setName(dto.getName());
		asset.setLocation(dto.getLocation());
		asset.setStatus(AssetStatus.valueOf(dto.getStatus().toUpperCase()));
		asset.setType(dto.getType());
		Asset saved = assetRepository.save(asset);
		return mapToResponseDTO(saved);
		
	}


	public AssetResponseDTO mapToResponseDTO(Asset asset) {
		AssetResponseDTO dto = new AssetResponseDTO();
		dto.setId(asset.getId());
		dto.setLocation(asset.getLocation());
		dto.setName(asset.getName());
		dto.setType(asset.getType());
		dto.setStatus(asset.getStatus().name());
		return dto;	
	}

	public Page<AssetResponseDTO> getAllAssets (Pageable pageable) {
		Page<Asset> assetPage = assetRepository.findAll(pageable);
		List<AssetResponseDTO> dtoList = new ArrayList<>();
		for ( Asset asset : assetPage.getContent()) {
			dtoList.add(mapToResponseDTO(asset));
		}
		Page<AssetResponseDTO> dtoPage = new PageImpl<>(dtoList, assetPage.getPageable(), assetPage.getTotalElements() );
		return dtoPage;                                                                                                                        
	}
}
