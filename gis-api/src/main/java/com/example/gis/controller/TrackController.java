package com.example.gis.controller;

import com.example.gis.model.TrackPoint;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/track")
@CrossOrigin
public class TrackController {

    /**
     * mock 一条轨迹：东京附近路线
     */
    @GetMapping("/mock")
    public List<TrackPoint> mock() {
        List<TrackPoint> list = new ArrayList<>();

        list.add(new TrackPoint(139.7671, 35.6812, "2026-04-08 10:00:00"));
        list.add(new TrackPoint(139.7600, 35.6850, "2026-04-08 10:01:00"));
        list.add(new TrackPoint(139.7520, 35.6880, "2026-04-08 10:02:00"));
        list.add(new TrackPoint(139.7450, 35.6920, "2026-04-08 10:03:00"));
        list.add(new TrackPoint(139.7400, 35.6950, "2026-04-08 10:04:00"));
        list.add(new TrackPoint(139.7350, 35.7000, "2026-04-08 10:05:00"));
        list.add(new TrackPoint(139.7300, 35.7050, "2026-04-08 10:06:00"));
        list.add(new TrackPoint(139.7250, 35.7100, "2026-04-08 10:07:00"));
        list.add(new TrackPoint(139.7200, 35.7150, "2026-04-08 10:08:00"));
        list.add(new TrackPoint(139.7150, 35.7200, "2026-04-08 10:09:00"));
        list.add(new TrackPoint(139.7100, 35.7250, "2026-04-08 10:10:00"));

        return list;
    }
}