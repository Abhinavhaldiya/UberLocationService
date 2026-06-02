package com.example.uberlocationservice.services;

import com.example.uberlocationservice.dto.DriverLocationDto;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationServiceImpl implements LocationService {

    private static final String DRIVER_GEO_OPS_KEY = "drivers";
    private final StringRedisTemplate stringRedisTemplate;
    private static final double SEARCH_RADIUS_IN_KM = 5.0;

    LocationServiceImpl(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }


    @Override
    public Boolean saveDriverLocation(String driverId, Double latitude, Double longitude) {
        GeoOperations<String, String> geoOperations = stringRedisTemplate.opsForGeo();
        geoOperations.add(DRIVER_GEO_OPS_KEY, new Point(longitude, latitude), driverId);
        return true;
    }
    @Override
    public List<DriverLocationDto> getNearByDrivers(Double latitude, Double longitude) {
        GeoOperations<String, String> geoOperations = stringRedisTemplate.opsForGeo();
        Distance distance=new Distance(SEARCH_RADIUS_IN_KM, Metrics.KILOMETERS);
        Circle circle = new Circle(new Point(longitude, latitude), distance);

        GeoResults<RedisGeoCommands.GeoLocation<String>> geoResults = geoOperations.radius(
                DRIVER_GEO_OPS_KEY, circle,
                RedisGeoCommands.GeoRadiusCommandArgs.newGeoRadiusArgs().includeCoordinates()
        );
        if (geoResults == null) return List.of();
        return geoResults.getContent().stream().map(result -> {
            String driverId = result.getContent().getName();
            Point location = result.getContent().getPoint();
            return new DriverLocationDto(driverId, location.getY(), location.getX());
        }).toList();
    }
}
