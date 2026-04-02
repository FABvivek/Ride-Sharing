package com.RideShare.Driver_Location_service.model;

import com.RideShare.Driver_Location_service.Enums.DriverStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Driver{
    @Id
    private String id;

    private String name;

    @Enumerated(EnumType.STRING)
    private DriverStatus status;
}
