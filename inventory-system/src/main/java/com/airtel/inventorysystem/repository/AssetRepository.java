package com.airtel.inventorysystem.repository;

import com.airtel.inventorysystem.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {
    
    // Custom search to find assets by serial number
    Asset findBySerialNumber(String serialNumber);
    
    // Custom search to find assets by their status (e.g., "Available", "Assigned")
    List<Asset> findByStatus(String status);
    
    // Custom search to find assets by asset name (e.g., "Laptop")
    List<Asset> findByAssetNameContainingIgnoreCase(String assetName);
}