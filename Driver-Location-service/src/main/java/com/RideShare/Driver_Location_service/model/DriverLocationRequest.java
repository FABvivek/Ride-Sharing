package com.RideShare.Driver_Location_service.model;

import lombok.Data;

@Data
public class DriverLocationRequest {
    private String driverId;
    private double latitude;
    private double longitude;
}
