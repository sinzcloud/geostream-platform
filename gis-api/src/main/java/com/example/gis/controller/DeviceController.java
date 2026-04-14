package com.example.gis.controller;

import com.example.gis.model.Device;
import com.example.gis.repository.DeviceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/device")
@CrossOrigin
public class DeviceController {

    private final DeviceRepository repo;

    public DeviceController(DeviceRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/list")
    public List<Device> list() {
        return repo.findAll();
    }

    @PostMapping("/add")
    public String add(@RequestBody Device device) {
        repo.insert(device);
        return "ok";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return "ok";
    }

    @GetMapping("/bbox")
    public List<Device> bbox(@RequestParam double minLon,
                            @RequestParam double minLat,
                            @RequestParam double maxLon,
                            @RequestParam double maxLat) {
        return repo.queryByBBox(minLon, minLat, maxLon, maxLat);
    }

    @GetMapping("/radius")
    public List<Device> radius(@RequestParam double lon,
                              @RequestParam double lat,
                              @RequestParam double radius) {
        return repo.queryByRadius(lon, lat, radius);
    }

    @GetMapping("/{id}")
    public Device get(@PathVariable Integer id) {
        return repo.findById(id);
    }

    @PostMapping("/update")
    public String update(@RequestBody Device device) {
        repo.update(device);
        return "ok";
    }
}
