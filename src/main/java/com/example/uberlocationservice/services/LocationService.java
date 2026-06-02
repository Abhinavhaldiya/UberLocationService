package com.example.uberlocationservice.services;

import com.example.uberlocationservice.dto.DriverLocationDto;

import java.util.List;

public interface LocationService {
    Boolean saveDriverLocation(String driverId, Double latitude, Double longitude);
    List<DriverLocationDto> getNearByDrivers(Double latitude, Double Longitude);
}
