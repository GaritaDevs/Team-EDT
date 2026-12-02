package com.teamProj.restfulNews;

import com.teamProj.entity.AttireResponse;
import com.teamProj.entity.Condition;
import com.teamProj.entity.Current;
import com.teamProj.entity.CurrentWeather;
import com.teamProj.entity.Location;
import com.teamProj.entity.TemperatureBracket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Weather service test.
 */
class WeatherServiceTest {

    private WeatherService weatherService;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        weatherService = new WeatherService();
    }

    /**
     * Test uses location name and feels like temp.
     */
    @Test
    void testUsesLocationNameAndFeelsLikeTemp() {
        Location location = new Location();
        location.setName("Madison");

        Condition condition = new Condition();
        condition.setText("Clear");

        Current current = new Current();
        current.setTempF(40.0);
        current.setFeelslikeF(28.0);
        current.setCondition(condition);

        CurrentWeather weather = new CurrentWeather();
        weather.setLocation(location);
        weather.setCurrent(current);

        AttireResponse response = weatherService.getAttireRecommendation(weather, "53704");

        assertNotNull(response);
        assertEquals("Madison", response.getLocation());
        assertEquals(40.0, response.getTempF());
        assertEquals("Clear", response.getCondition());
        assertEquals(TemperatureBracket.FREEZING, response.getTemperatureTier());
        assertFalse(response.getRecommendedClothing().isEmpty());
        System.out.println("Rec gear: " + response.getRecommendedGear());
    }

    /**
     * Test falls back to zip code when location missing.
     */
    @Test
    void testFallsBackToZipCodeWhenLocationMissing() {
        Condition condition = new Condition();
        condition.setText("Rain");

        Current current = new Current();
        current.setTempF(55.0);
        current.setFeelslikeF(null);
        current.setCondition(condition);

        CurrentWeather weather = new CurrentWeather();
        weather.setLocation(null);
        weather.setCurrent(current);

        AttireResponse response = weatherService.getAttireRecommendation(weather, "53704");

        assertEquals("53704", response.getLocation());
        assertEquals(TemperatureBracket.MILD, response.getTemperatureTier());
        assertNotNull(response.getRecommendedGear());
    }

    /**
     * Test defaults when condition are null.
     */
    @Test
    void testDefaultsWhenConditionAreNull() {
        Location location = new Location();
        location.setName(null);

        Current current = new Current();
        current.setTempF(null);
        current.setFeelslikeF(null);
        current.setCondition(null);

        CurrentWeather weather = new CurrentWeather();
        weather.setLocation(location);
        weather.setCurrent(current);

        AttireResponse response = weatherService.getAttireRecommendation(weather, "53704");

        assertEquals("53704", response.getLocation());
        assertEquals("Unknown", response.getCondition());
        assertEquals(TemperatureBracket.MILD, response.getTemperatureTier());
    }
}