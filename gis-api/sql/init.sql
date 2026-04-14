-- PostGIS init SQL
CREATE EXTENSION IF NOT EXISTS postgis;

DROP TABLE IF EXISTS device;

CREATE TABLE device (
  id SERIAL PRIMARY KEY,
  name VARCHAR(50),
  type VARCHAR(30),
  status INT DEFAULT 1,
  lon DOUBLE PRECISION,
  lat DOUBLE PRECISION,
  geom geometry(Point, 4326)
);

CREATE INDEX idx_device_geom ON device USING GIST(geom);

INSERT INTO device(name,type,status,lon,lat,geom)
VALUES
('Camera-A','camera',1,139.7671,35.6812,ST_SetSRID(ST_MakePoint(139.7671,35.6812),4326)),
('Camera-B','camera',1,139.7000,35.6895,ST_SetSRID(ST_MakePoint(139.7000,35.6895),4326)),
('Lamp-C','lamp',0,139.8107,35.7101,ST_SetSRID(ST_MakePoint(139.8107,35.7101),4326));
