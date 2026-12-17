package com.thinkconstructive.rest_demo.service;

import com.thinkconstructive.rest_demo.model.CloudVendor;
import com.thinkconstructive.rest_demo.response.ApiResponse;

import java.util.List;

public interface CloudVendorService {
    public ApiResponse<CloudVendor> createCloudVendor(CloudVendor cloudVendor);
    public ApiResponse<CloudVendor> updateCloudVendor(CloudVendor cloudVendor);
    public ApiResponse<CloudVendor> deleteCloudVendor(String cloudVendorId);
    public ApiResponse<CloudVendor> getCloudVendor(String cloudVendorId);
    public ApiResponse<List<CloudVendor>> getAllCloudVendors();
}
