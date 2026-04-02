package com.RideShare.Driver_Location_service.Repository;

import com.RideShare.Driver_Location_service.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, String> {
}
