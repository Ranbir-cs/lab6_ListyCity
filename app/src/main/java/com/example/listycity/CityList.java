package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects.
 */
public class CityList {
    /**
     * Internal list to hold City objects.
     */
    private final List<City> cities = new ArrayList<>();

    /**
     * Constructs an empty CityList.
     */
    public CityList() {
        // Default constructor
    }

    /**
     * This adds a city to the list if the city does not exist.
     *
     * @param city This is a candidate city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        addCity(city);
    }

    /**
     * Adds a City to the list. Rejects duplicates based on equality.
     *
     * @param city the City to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void addCity(City city) {
        if (hasCity(city)) {
            throw new IllegalArgumentException("City already exists: " + city);
        }
        cities.add(city);
    }

    /**
     * Checks whether a given City exists in the list.
     *
     * @param city the City to check
     * @return true if present, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a City from the list.
     *
     * @param city the City to delete
     * @throws IllegalArgumentException if the city does not exist
     */
    public void deleteCity(City city) {
        if (!cities.remove(city)) {
            throw new IllegalArgumentException("City does not exist: " + city);
        }
    }

    /**
     * Alias for deleteCity(City). Removes the given city from the list.
     *
     * @param city the City to delete
     * @throws IllegalArgumentException if the city does not exist in the list
     */
    public void delete(City city) {
        deleteCity(city);
    }

    /**
     * This returns a sorted list of cities by name. The returned list is unmodifiable.
     *
     * @return Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return Collections.unmodifiableList(list);
    }

    /**
     * Returns the number of cities in the list.
     *
     * @return the size of the list
     */
    public int count() {
        return cities.size();
    }

    /**
     * Alias for count(). Returns how many cities are in the list.
     *
     * @return the number of cities in the list
     */
    public int countCities() {
        return count();
    }
}
