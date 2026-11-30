package com.teamProj.entity;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Temperature bracket test.
 */
class TemperatureBracketTest {

    /**
     * Test freezing.
     */
    @Test
    void testFreezing() {
        assertEquals(TemperatureBracket.FREEZING, TemperatureBracket.fromTemperature(10.0));
        assertEquals(TemperatureBracket.FREEZING, TemperatureBracket.fromTemperature(31.9));
    }

    /**
     * Test cold.
     */
    @Test
    void testCold() {
        assertEquals(TemperatureBracket.COLD, TemperatureBracket.fromTemperature(32.0));
        assertEquals(TemperatureBracket.COLD, TemperatureBracket.fromTemperature(45.0));
    }

    /**
     * Test mild.
     */
    @Test
    void testMild() {
        assertEquals(TemperatureBracket.MILD, TemperatureBracket.fromTemperature(50.0));
        assertEquals(TemperatureBracket.MILD, TemperatureBracket.fromTemperature(60.0));
    }

    /**
     * Test warm.
     */
    @Test
    void testWarm() {
        assertEquals(TemperatureBracket.WARM, TemperatureBracket.fromTemperature(68.0));
        assertEquals(TemperatureBracket.WARM, TemperatureBracket.fromTemperature(75.0));
    }

    /**
     * Test hot.
     */
    @Test
    void testHot() {
        assertEquals(TemperatureBracket.HOT, TemperatureBracket.fromTemperature(82.0));
        assertEquals(TemperatureBracket.HOT, TemperatureBracket.fromTemperature(90.0));
    }

    /**
     * Test recommended items not empty.
     */
    @Test
    void testRecommendedItemsNotEmpty() {
        List<String> freezingItems = TemperatureBracket.FREEZING.getRecommendedItems();
        assertNotNull(freezingItems);
        assertFalse(freezingItems.isEmpty());
        assertTrue(freezingItems.contains("Heavy winter coat"));
    }
}