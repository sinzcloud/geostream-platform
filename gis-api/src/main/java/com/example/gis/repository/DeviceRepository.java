package com.example.gis.repository;

import com.example.gis.model.Device;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DeviceRepository {

    private final JdbcTemplate jdbcTemplate;

    public DeviceRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Device> mapper = (rs, rowNum) -> {
        Device d = new Device();
        d.setId(rs.getInt("id"));
        d.setName(rs.getString("name"));
        d.setType(rs.getString("type"));
        d.setStatus(rs.getInt("status"));
        d.setLon(rs.getDouble("lon"));
        d.setLat(rs.getDouble("lat"));
        return d;
    };

    public List<Device> findAll() {
        String sql = "SELECT id,name,type,status,lon,lat FROM device ORDER BY id";
        return jdbcTemplate.query(sql, mapper);
    }

    public int insert(Device device) {
        String sql = """
                INSERT INTO device(name,type,status,lon,lat,geom)
                VALUES(?,?,?,?,?, ST_SetSRID(ST_MakePoint(?,?),4326))
                """;
        return jdbcTemplate.update(sql,
                device.getName(),
                device.getType(),
                device.getStatus(),
                device.getLon(),
                device.getLat(),
                device.getLon(),
                device.getLat()
        );
    }

    public int deleteById(Integer id) {
        return jdbcTemplate.update("DELETE FROM device WHERE id=?", id);
    }

    public List<Device> queryByBBox(double minLon, double minLat, double maxLon, double maxLat) {
        String sql = """
                SELECT id,name,type,status,lon,lat
                FROM device
                WHERE geom && ST_MakeEnvelope(?, ?, ?, ?, 4326)
                ORDER BY id
                """;
        return jdbcTemplate.query(sql, mapper, minLon, minLat, maxLon, maxLat);
    }

    public List<Device> queryByRadius(double lon, double lat, double radiusMeter) {
        String sql = """
                SELECT id,name,type,status,lon,lat
                FROM device
                WHERE ST_DWithin(
                    geom::geography,
                    ST_SetSRID(ST_MakePoint(?,?),4326)::geography,
                    ?
                )
                ORDER BY id
                """;
        return jdbcTemplate.query(sql, mapper, lon, lat, radiusMeter);
    }

    public Device findById(Integer id) {
        String sql = "SELECT id,name,type,status,lon,lat FROM device WHERE id=?";
        return jdbcTemplate.queryForObject(sql, mapper, id);
    }

    public int update(Device device) {
        String sql = """
            UPDATE device
            SET name=?, type=?, status=?, lon=?, lat=?,
                geom=ST_SetSRID(ST_MakePoint(?,?),4326)
            WHERE id=?
            """;

        return jdbcTemplate.update(sql,
                device.getName(),
                device.getType(),
                device.getStatus(),
                device.getLon(),
                device.getLat(),
                device.getLon(),
                device.getLat(),
                device.getId()
        );
    }
}
