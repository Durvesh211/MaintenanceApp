package com.durvesh.maintenanceapp.service;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.durvesh.maintenanceapp.dto.AssetRequestDTO;
import com.durvesh.maintenanceapp.entity.Asset;
import com.durvesh.maintenanceapp.entity.AssetStatus;
import com.durvesh.maintenanceapp.repository.AssetRepository;


@ExtendWith(MockitoExtension.class)
public class AssetServicetest {

	@Mock
	private AssetRepository assetRepository;
	
	@InjectMocks
	private AssetService assetService;
	
	
	@Test
	void createAsset_shouldSaveAsset() {
		AssetRequestDTO dto = new AssetRequestDTO();
		dto.setName("Pump");
		dto.setLocation("Factory");
		dto.setStatus("ACTIVE");
		dto.setType("Mechanical");
		
		
		Asset savedAsset= new Asset();
		savedAsset.setId(1L);
		savedAsset.setLocation("Mechanical");
		savedAsset.setLocation("Factory");
		savedAsset.setStatus(AssetStatus.ACTIVE);
		savedAsset.setName("Pump");
		
		when(assetRepository.save(any(Asset.class))).thenReturn(savedAsset);
		
		var response = assetService.createAsset(dto);
		
		assertEquals("Pump", response.getName());
	}
	
	
	
	
}
