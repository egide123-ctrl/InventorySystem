package com.airtel.inventorysystem.service;

import com.airtel.inventorysystem.model.Asset;
import com.airtel.inventorysystem.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class AssetService {

    @Autowired
    private AssetRepository assetRepository;

    // Save or Update an asset
    public Asset saveAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    // Get all assets
    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    // Find asset by ID
    public Optional<Asset> getAssetById(Long id) {
        return assetRepository.findById(id);
    }

    // Delete an asset
    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }

    // Search by Name
    public List<Asset> searchByName(String name) {
        return assetRepository.findByAssetNameContainingIgnoreCase(name);
    }

    /**
     * Business Logic: Exports the current inventory to a CSV file.
     * This can be opened in Microsoft Excel for reporting.
     */
    public void exportToCSV(String filePath) throws IOException {
        List<Asset> assets = getAllAssets();
        try (FileWriter writer = new FileWriter(filePath)) {
            // Write CSV Headers
            writer.append("Asset Name,Serial Number,Assigned To,Date,Status\n");

            // Write Data Rows
            for (Asset asset : assets) {
                writer.append(escapeCsv(asset.getAssetName())).append(",")
                      .append(escapeCsv(asset.getSerialNumber())).append(",")
                      .append(asset.getAssignedTo() != null ? escapeCsv(asset.getAssignedTo()) : "N/A").append(",")
                      .append(asset.getAssignmentDate() != null ? asset.getAssignmentDate().toString() : "N/A").append(",")
                      .append(escapeCsv(asset.getStatus())).append("\n");
            }
        }
    }

    // Helper to prevent commas inside data from breaking the CSV format
    private String escapeCsv(String value) {
        if (value == null) return "";
        return value.replace(",", ";");
    }
}