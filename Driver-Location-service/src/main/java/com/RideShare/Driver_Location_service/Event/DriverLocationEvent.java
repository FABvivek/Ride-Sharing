package com.RideShare.Driver_Location_service.Event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DriverLocationEvent {
    private String driverId;
    private double latitude;
    private double longitude;
}
