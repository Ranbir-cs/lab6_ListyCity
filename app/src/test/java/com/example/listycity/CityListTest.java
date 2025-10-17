package com.example.listycity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link CityList} using JUnit 5 (Jupiter).
 */
class CityListTest {

    private CityList cityList;

    @BeforeEach
    void setUp() {
        cityList = new CityList();
    }

    // Private helper to create a mock City
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    // Lab step 21: test for add() placed under mockCity()
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    // New: test duplicate add throws IllegalArgumentException
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    // Private helper to create a CityList with one mock city added
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    // New: test getCities ordering and positions
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // First city should be the mock city initially
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // Add a city that sorts before the mock city (Charlottetown < Edmonton)
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the newly added city should be at position 0, and the mock city at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void addCity_increasesCount_andIsPresent() {
        City edm = mockCity();
        assertEquals(0, cityList.count());

        cityList.addCity(edm);

        assertEquals(1, cityList.count());
        assertTrue(cityList.hasCity(edm));
    }

    @Test
    void addCity_duplicate_throws() {
        City edm = mockCity();
        cityList.addCity(edm);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> cityList.addCity(new City("Edmonton", "Alberta"))
        );
        assertTrue(ex.getMessage().contains("City"));
    }

    @Test
    void deleteCity_removes_andDecreasesCount() {
        City cal = new City("Calgary", "Alberta");
        cityList.addCity(cal);
        assertTrue(cityList.hasCity(cal));

        cityList.deleteCity(cal);

        assertFalse(cityList.hasCity(cal));
        assertEquals(0, cityList.count());
    }

    @Test
    void deleteCity_missing_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> cityList.deleteCity(new City("Vancouver", "British Columbia"))
        );
    }

    @Test
    void getCities_returnsSnapshot() {
        City tor = new City("Toronto", "Ontario");
        cityList.addCity(tor);

        List<City> snapshot = cityList.getCities();
        assertEquals(1, snapshot.size());

        // Modifying snapshot must not affect internal list
        assertThrows(UnsupportedOperationException.class,
                () -> snapshot.add(new City("Montreal", "Quebec"))
        );
        assertEquals(1, cityList.count());
    }

    @Test
    void getCities_sortedByName() {
        // Add in unsorted order
        City van = new City("Vancouver", "British Columbia");
        City cal = new City("Calgary", "Alberta");
        City edm = new City("Edmonton", "Alberta");
        cityList.addCity(van);
        cityList.addCity(cal);
        cityList.addCity(edm);

        List<City> sorted = cityList.getCities();
        assertEquals(3, sorted.size());
        assertEquals("Calgary", sorted.get(0).getCityName());
        assertEquals("Edmonton", sorted.get(1).getCityName());
        assertEquals("Vancouver", sorted.get(2).getCityName());
    }

    @Test
    void add_aliasBehavesLikeAddCity_andDuplicateCheck() {
        City mon = new City("Montreal", "Quebec");
        assertEquals(0, cityList.count());

        // Use the add(City) method
        cityList.add(mon);
        assertEquals(1, cityList.count());
        assertTrue(cityList.hasCity(mon));

        assertThrows(IllegalArgumentException.class,
                () -> cityList.add(new City("Montreal", "Quebec"))
        );
        assertEquals(1, cityList.count());
    }

    @Test
    void mockHelpers_workAsExpected() {
        CityList preloaded = mockCityList();
        assertEquals(1, preloaded.count());
        assertTrue(preloaded.hasCity(new City("Edmonton", "Alberta")));
    }

    // New explicit tests for the assignment API

    @Test
    void hasCity_returnsTrueWhenPresent_falseWhenAbsent() {
        City edm = mockCity();
        City cal = new City("Calgary", "Alberta");
        assertFalse(cityList.hasCity(edm));
        cityList.addCity(edm);
        assertTrue(cityList.hasCity(edm));
        assertFalse(cityList.hasCity(cal));
    }

    @Test
    void delete_alias_removesAndThrowsWhenMissing() {
        City vic = new City("Victoria", "British Columbia");
        cityList.addCity(vic);
        assertTrue(cityList.hasCity(vic));
        assertEquals(1, cityList.count());

        // Use alias delete(City)
        cityList.delete(vic);
        assertFalse(cityList.hasCity(vic));
        assertEquals(0, cityList.count());

        // Deleting a missing city should throw
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(vic));
    }

    @Test
    void countCities_matchesCount() {
        assertEquals(0, cityList.countCities());
        cityList.addCity(new City("Halifax", "Nova Scotia"));
        cityList.addCity(new City("Saskatoon", "Saskatchewan"));
        assertEquals(2, cityList.countCities());
        assertEquals(2, cityList.count());
    }
}
