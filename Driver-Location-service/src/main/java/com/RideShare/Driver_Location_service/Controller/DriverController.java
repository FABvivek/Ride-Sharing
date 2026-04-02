package com.RideShare.Driver_Location_service.Controller;

import com.RideShare.Driver_Location_service.Event.DriverLocationEvent;
import com.RideShare.Driver_Location_service.Service.DriverService;
import com.RideShare.Driver_Location_service.Service.KafkaProducerService;
import com.RideShare.Driver_Location_service.model.DriverLocationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/driver")
@RequiredArgsConstructor
public class DriverController {
    @Autowired
    private DriverService driverService;

    @Autowired
    private final KafkaProducerService kafkaProducerService;

    @PostMapping("/location")
    public String updateLocation(@RequestBody DriverLocationRequest request) {

        DriverLocationEvent event = new DriverLocationEvent(
                request.getDriverId(),
                request.getLatitude(),
                request.getLongitude()
        );

        kafkaProducerService.sendLocation(event);

        return "Location sent to Kafka";
    }

    @GetMapping("/nearby")
    public List<String> getNearbyDrivers(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam double radius) {

        return driverService.findNearbyDrivers(lat, lon, radius);
    }
}
