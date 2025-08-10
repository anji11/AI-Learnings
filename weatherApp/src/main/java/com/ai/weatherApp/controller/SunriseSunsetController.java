package com.ai.weatherApp.controller;

import com.ai.weatherApp.service.WeatherAiAssistant;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SunriseSunsetController {

    private final WeatherAiAssistant weatherAiAssistant;

    public SunriseSunsetController(WeatherAiAssistant weatherAiAssistant) {
        this.weatherAiAssistant = weatherAiAssistant;
    }

    @RequestMapping("/sunrise-sunset")
    public ResponseEntity<?> getSunriseSunset(@RequestParam(name = "city") String city) {

        return new ResponseEntity<>(weatherAiAssistant.getSunriseSunset(city),
                                    HttpStatus.OK);
    }
}
