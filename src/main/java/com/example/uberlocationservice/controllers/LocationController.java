package com.example.uberlocationservice.controllers;

import com.example.uberlocationservice.dto.DriverLocationDto;
import com.example.uberlocationservice.dto.SaveDriverLocationRequestDto;
import com.example.uberlocationservice.services.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/location")
public class LocationController {
    private final LocationService locationService;

    @PostMapping("/driver")
    public ResponseEntity<?> saveDriverLocation(@RequestBody SaveDriverLocationRequestDto saveDriverLocationRequestDto) {
        try {
            Boolean response = locationService.saveDriverLocation(saveDriverLocationRequestDto.getDriverId(), saveDriverLocationRequestDto.getLatitude(), saveDriverLocationRequestDto.getLongitude());
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
    @GetMapping("/nearby/drivers")
    public ResponseEntity<List<DriverLocationDto>> getNearByDrivers(@RequestParam Double latitude, @RequestParam Double longitude) {
        try {
            return new ResponseEntity<>(locationService.getNearByDrivers(latitude, longitude), HttpStatus.OK);
        }catch (Exception e) {
            System.out.println("getNearByDrivers error: " + e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
