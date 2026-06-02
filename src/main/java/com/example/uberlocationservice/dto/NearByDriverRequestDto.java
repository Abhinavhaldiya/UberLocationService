package com.example.uberlocationservice.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NearByDriverRequestDto {
    Double Latitude;
    Double Longitude;
}
