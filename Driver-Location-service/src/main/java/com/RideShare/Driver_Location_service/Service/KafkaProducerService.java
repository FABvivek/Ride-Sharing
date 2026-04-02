package com.RideShare.Driver_Location_service.Service;

import com.RideShare.Driver_Location_service.Event.DriverLocationEvent;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, DriverLocationEvent> kafkaTemplate;

    private static final String TOPIC = "driver-location";

    public void sendLocation(DriverLocationEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}
