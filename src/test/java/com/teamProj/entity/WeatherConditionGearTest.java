package com.teamProj.entity;
import com.teamProj.restfulNews.WeatherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the WeatherConditionGear class
 */
public class WeatherConditionGearTest {
    private WeatherService weatherService;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        weatherService = new WeatherService();
    }

    /**
     * Tests the WeatherConditionGear class for a condition set to clear to return the proper gear
     */
    @Test
    void testResponseClearCondition() {
        Location location = new Location();
        location.setName(null);

        Condition condition = new Condition();
        condition.setText("Clear");

        Current current = new Current();
        current.setTempF(null);
        current.setFeelslikeF(null);
        current.setCondition(condition);

        CurrentWeather weather = new CurrentWeather();
        weather.setLocation(location);
        weather.setCurrent(current);

        AttireResponse response = weatherService.getAttireRecommendation(weather, "53704");

        assertEquals("[Sunglasses, Sunscreen]", response.getRecommendedGear().toString());
    }

    /**
     * Tests the WeatherConditionGear class for an unknown weather condition to return an empty array list
     */
    @Test
    void testResponseUnknownCondition() {
        Location location = new Location();
        location.setName(null);

        Condition condition = new Condition();
        condition.setText("an Unknown Condition");

        Current current = new Current();
        current.setTempF(null);
        current.setFeelslikeF(null);
        current.setCondition(condition);

        CurrentWeather weather = new CurrentWeather();
        weather.setLocation(location);
        weather.setCurrent(current);

        AttireResponse response = weatherService.getAttireRecommendation(weather, "53704");

        assertEquals(Collections.emptyList(), response.getRecommendedGear());
    }
}
