package com.ai.weatherApp.service;

import com.ai.weatherApp.model.SunResponse;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface WeatherAiAssistant {
    @SystemMessage("You are a helpful assistant that gives sunrise/sunset info in a friendly way. Strictly show sunrise and sunset time in IST timezone")
    SunResponse getSunriseSunset(String city);
}
