package com.teamProj.restfulNews;

import com.teamProj.entity.AttireResponse;
import com.teamProj.entity.Condition;
import com.teamProj.entity.Current;
import com.teamProj.entity.CurrentWeather;
import com.teamProj.entity.Location;
import com.teamProj.entity.TemperatureResponse;
import com.teamProj.entity.WindResponse;
import com.teamProj.persistence.WeatherDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.*;

class WeatherTest {

    private Weather weatherResource;
    private CurrentWeather sampleData;
    private WeatherDao stubDao;

    @BeforeEach
    void setUp() {
        Location location = new Location();
        location.setName("Madison");
        location.setRegion("Wisconsin");

        Condition condition = new Condition();
        condition.setText("Sunny");

        Current current = new Current();
        current.setTempF(72.0);
        current.setCondition(condition);

        sampleData = new CurrentWeather();
        sampleData.setLocation(location);
        sampleData.setCurrent(current);

        stubDao = new WeatherDao() {
            @Override
            public CurrentWeather getWeather(String zip) {
                if ("00000".equals(zip)) {
                    return null;
                }
                return sampleData;
            }
        };

        weatherResource = new Weather(stubDao, new WeatherService(), "53704");
    }

    @Test
    void testGetWeather() {
        Response response = weatherResource.getWeather();
        assertEquals(200, response.getStatus());
        assertEquals(sampleData, response.getEntity());
    }

    @Test
    void testGetLocationOnly() {
        Response response = weatherResource.getLocationOnly();
        assertEquals(200, response.getStatus());
        assertEquals(sampleData.getLocation(), response.getEntity());
    }

    @Test
    void testGetTemperatureOnly() {
        Response response = weatherResource.getTemperatureOnly();
        assertEquals(200, response.getStatus());
        assertTrue(response.getEntity() instanceof TemperatureResponse);
    }

    @Test
    void testGetWindOnly() {
        Response response = weatherResource.getWindOnly();
        assertEquals(200, response.getStatus());
        assertTrue(response.getEntity() instanceof WindResponse);
    }

    @Test
    void testGetAttire() {
        Response response = weatherResource.getAttire();
        assertEquals(200, response.getStatus());
        assertTrue(response.getEntity() instanceof AttireResponse);
    }

    @Test
    void testNotFoundZipCode() {
        Weather invalidZipResource = new Weather(stubDao, new WeatherService(), "00000");
        assertThrows(WebApplicationException.class, () -> invalidZipResource.getWeather());
    }

    @Test
    void testMissingLocationThrows404() {
        sampleData.setLocation(null);
        assertThrows(WebApplicationException.class, () -> weatherResource.getLocationOnly());
    }
}