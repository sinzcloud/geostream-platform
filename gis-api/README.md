# gis-api (Spring Boot 3 + PostGIS)

## Requirements
- JDK 17+
- Maven 3.8+
- PostgreSQL + PostGIS

## Database
Create database: gisdb
User: gis
Password: gis123

Run SQL:
- sql/init.sql

## Run
mvn clean package
java -jar target/gis-api-1.0.0.jar

## API
GET  /api/device/list
POST /api/device/add
DELETE /api/device/delete/{id}
GET  /api/device/bbox?minLon=&minLat=&maxLon=&maxLat=
GET  /api/device/radius?lon=&lat=&radius=
