package com.example.gis.model;

import lombok.Data;

@Data
public class TrackPoint {
    private Double lon;
    private Double lat;
    private String time;

    public TrackPoint(Double lon, Double lat, String time) {
        this.lon = lon;
        this.lat = lat;
        this.time = time;
    }
}