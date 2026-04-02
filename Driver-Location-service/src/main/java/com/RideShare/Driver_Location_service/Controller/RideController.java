package com.RideShare.Driver_Location_service.Controller;

import com.RideShare.Driver_Location_service.Service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/ride")
public class RideController {

    @Autowired
    private DriverService driverService;

    @PostMapping("/request")
    public String requestRide(@RequestBody Map<String, Object> request) {

        String riderId = (String) request.get("riderId");
        double lat = (double) request.get("latitude");
        double lon = (double) request.get("longitude");

        String driverId = driverService.assignDriverWithDB(lat, lon, riderId);

        return driverId == null ? "No driver available" : "Driver assigned: " + driverId;
    }
}
