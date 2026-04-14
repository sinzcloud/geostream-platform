package com.example.gis.service;

import com.example.gis.config.TrackWebSocketHandler;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@EnableScheduling
public class TrackPushService {

    private final TrackWebSocketHandler wsHandler;

    private int index = 0;

    // 模拟轨迹点
    private final double[][] points = {
            {139.7671, 35.6812},
            {139.7600, 35.6850},
            {139.7520, 35.6880},
            {139.7450, 35.6920},
            {139.7400, 35.6950},
            {139.7350, 35.7000},
            {139.7300, 35.7050},
            {139.7250, 35.7100},
            {139.7200, 35.7150},
            {139.7150, 35.7200},
            {139.7100, 35.7250}
    };

    public TrackPushService(TrackWebSocketHandler wsHandler) {
        this.wsHandler = wsHandler;
    }

    // 每 1 秒推送一次定位
    @Scheduled(fixedRate = 1000)
    public void pushLocation() {
        double lon = points[index][0];
        double lat = points[index][1];

        String json = String.format("""
                {
                  "carId": "CAR-001",
                  "lon": %.6f,
                  "lat": %.6f,
                  "time": "%d"
                }
                """, lon, lat, System.currentTimeMillis());

        wsHandler.broadcast(json);

        index++;
        if (index >= points.length) {
            index = 0;
        }
    }
}