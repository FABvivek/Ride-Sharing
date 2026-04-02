package com.RideShare.Driver_Location_service.model;

import com.RideShare.Driver_Location_service.Enums.TripStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String riderId;
    private String driverId;

    @Enumerated(EnumType.STRING)
    private TripStatus status;
}
