package com.RideShare.Driver_Location_service.Service;

import com.RideShare.Driver_Location_service.Event.DriverLocationEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    private static final String KEY = "drivers";

    @KafkaListener(topics = "driver-location", groupId = "driver-group")
    public void consume(DriverLocationEvent event) {

        // Save to Redis
        redisTemplate.opsForGeo().add(
                KEY,
                new Point(event.getLongitude(), event.getLatitude()),
                event.getDriverId()
        );

        // 🔥 Send real-time update
        messagingTemplate.convertAndSend(
                "/topic/driver-location",
                event
        );
    }
}
