package com.example.gis.model;

import lombok.Data;

@Data
public class Device {
    private Integer id;
    private String name;
    private String type;
    private Integer status;
    private Double lon;
    private Double lat;
}
