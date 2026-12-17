
package com.thinkconstructive.rest_demo.controller;

import com.thinkconstructive.rest_demo.model.CloudVendor;
import com.thinkconstructive.rest_demo.response.ApiResponse;
import com.thinkconstructive.rest_demo.service.CloudVendorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorController {

    @Autowired
    private CloudVendorService cloudVendorService;

    // Get specific vendor
    @GetMapping("/{vendorId}")
    public ResponseEntity<ApiResponse<CloudVendor>> getCloudVendorDetails(
            @PathVariable String vendorId) {

        ApiResponse<CloudVendor> response =
                cloudVendorService.getCloudVendor(vendorId);

        /*return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);*/
        return ResponseEntity.ok(response);
    }

    // Get all vendors
    @GetMapping
    public ResponseEntity<ApiResponse<List<CloudVendor>>> getAllCloudVendorDetails() {

        ApiResponse<List<CloudVendor>> response =
                cloudVendorService.getAllCloudVendors();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    // Create vendor
    @PostMapping
    public ResponseEntity<ApiResponse<CloudVendor>> createVendorCloudDetails(
            @Valid @RequestBody CloudVendor cloudVendor) {

        ApiResponse<CloudVendor> response =
                cloudVendorService.createCloudVendor(cloudVendor);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Update vendor
    @PutMapping
    public ResponseEntity<ApiResponse<CloudVendor>> updateVendorCloudDetails(
            @Valid @RequestBody CloudVendor cloudVendor) {

        ApiResponse<CloudVendor> response =
                cloudVendorService.updateCloudVendor(cloudVendor);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    // Delete vendor
    @DeleteMapping("/{vendorId}")
    public ResponseEntity<ApiResponse<CloudVendor>> deleteVendorCloudDetails(
            @PathVariable String vendorId) {

        ApiResponse<CloudVendor> response =
                cloudVendorService.deleteCloudVendor(vendorId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
