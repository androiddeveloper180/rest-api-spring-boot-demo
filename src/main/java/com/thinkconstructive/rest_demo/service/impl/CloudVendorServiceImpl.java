package com.thinkconstructive.rest_demo.service.impl;

import com.thinkconstructive.rest_demo.exception.CloudVendorNotFoundException;
import com.thinkconstructive.rest_demo.model.CloudVendor;
import com.thinkconstructive.rest_demo.repository.CloudVendorRepository;
import com.thinkconstructive.rest_demo.response.ApiResponse;
import com.thinkconstructive.rest_demo.service.CloudVendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CloudVendorServiceImpl implements CloudVendorService {

    @Autowired
    private  CloudVendorRepository cloudVendorRepository;

    // CREATE VENDOR
    @Override
    public ApiResponse<CloudVendor> createCloudVendor(CloudVendor cloudVendor) {

        CloudVendor savedVendor = cloudVendorRepository.save(cloudVendor);

        return new ApiResponse<>(
                true,
                savedVendor,
                null
        );
    }

    // UPDATE VENDOR
    @Override
    public ApiResponse<CloudVendor> updateCloudVendor(CloudVendor cloudVendor) {

        if (!cloudVendorRepository.existsById(cloudVendor.getVendorId())) {
            throw new CloudVendorNotFoundException(
                    "Vendor not found with ID: " + cloudVendor.getVendorId()
            );
        }

        CloudVendor updatedVendor = cloudVendorRepository.save(cloudVendor);

        return new ApiResponse<>(
                true,
                updatedVendor,
                null
        );
    }

    // DELETE VENDOR
    @Override
    public ApiResponse<CloudVendor> deleteCloudVendor(String cloudVendorId) {

        CloudVendor vendor = cloudVendorRepository.findById(cloudVendorId)
                .orElseThrow(() -> new CloudVendorNotFoundException(
                        "Vendor not found with ID: " + cloudVendorId
                ));

        cloudVendorRepository.delete(vendor);

        return new ApiResponse<>(
                true,
                vendor,
                null
        );
    }

    // GET SINGLE VENDOR
    @Override
    public ApiResponse<CloudVendor> getCloudVendor(String cloudVendorId) {

        CloudVendor vendor = cloudVendorRepository.findById(cloudVendorId)
                .orElseThrow(() -> new CloudVendorNotFoundException(
                        "Vendor not found with ID: " + cloudVendorId
                ));

        return new ApiResponse<>(
                true,
                vendor,
                null
        );

    }

    // GET ALL VENDORS
    @Override
    public ApiResponse<List<CloudVendor>> getAllCloudVendors() {

        List<CloudVendor> vendorList = cloudVendorRepository.findAll();

        return new ApiResponse<>(
                true,
                vendorList,
                null
        );
    }
}
