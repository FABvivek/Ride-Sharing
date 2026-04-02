package com.RideShare.Driver_Location_service.Service;

import com.RideShare.Driver_Location_service.Enums.DriverStatus;
import com.RideShare.Driver_Location_service.Enums.TripStatus;
import com.RideShare.Driver_Location_service.Repository.DriverRepository;
import com.RideShare.Driver_Location_service.Repository.TripRepository;
import com.RideShare.Driver_Location_service.model.Driver;
import com.RideShare.Driver_Location_service.model.Trip;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {
    @Autowired
    private StringRedisTemplate redisTemplate;

    private final DriverRepository driverRepository;
    private final TripRepository tripRepository;

    private static final String KEY = "drivers";

    public void updateLocation(String driverId, double lat, double lon) {
        redisTemplate.opsForGeo()
                .add(KEY, new Point(lon, lat), driverId);
    }

    public List<String> findNearbyDrivers(double lat, double lon, double radiusKm) {

        Circle circle = new Circle(new Point(lon, lat),
                new Distance(radiusKm, Metrics.KILOMETERS));

        GeoResults<RedisGeoCommands.GeoLocation<String>> results =
                redisTemplate.opsForGeo().radius("drivers", circle);

        List<String> drivers = new ArrayList<>();

        if (results != null) {
            for (GeoResult<RedisGeoCommands.GeoLocation<String>> res : results) {
                drivers.add(res.getContent().getName());
            }
        }

        return drivers;
    }
    @Transactional
    public String assignDriverWithDB(double lat, double lon, String riderId) {

        List<String> nearbyDrivers = findNearbyDrivers(lat, lon, 5);

        for (String driverId : nearbyDrivers) {

            Driver driver = driverRepository.findById(driverId).orElse(null);

            if (driver != null && driver.getStatus() == DriverStatus.AVAILABLE) {

                driver.setStatus(DriverStatus.BUSY);
                driverRepository.save(driver);

                Trip trip = new Trip();
                trip.setDriverId(driverId);
                trip.setRiderId(riderId);
                trip.setStatus(TripStatus.REQUESTED);

                tripRepository.save(trip);

                return driverId;
            }
        }

        return null;
    }
}
