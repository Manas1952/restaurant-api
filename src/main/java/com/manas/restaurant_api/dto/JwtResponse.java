package com.manas.restaurant_api.dto;

import lombok.Getter;

/**
 * @param accessToken Getters
 */
//@Getter
public record JwtResponse(String accessToken, String refreshToken) {

}
