package com.RideShare.Driver_Location_service.Repository;

import com.RideShare.Driver_Location_service.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository extends JpaRepository<Trip,String> {
}
