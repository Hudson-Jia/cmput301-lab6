package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Maintains a list of City objects.
 */
public class CityList {

    /** Internal list that stores cities. */
    private final List<City> cities = new ArrayList<>();
    /**
     * Creates an empty CityList.
     */
    public CityList() {
        // default constructor
    }

    /**
     * Adds a city if it does not already exist in the list.
     *
     * @param city the candidate city to add
     * @throws IllegalArgumentException if the city already exists
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns a sorted view of the cities (sorted by city name).
     *
     * @return sorted list of cities
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether a city exists in the list.
     *
     * @param city the city to check
     * @return true if the city exists; false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list.
     *
     * @param city the city to delete
     * @throws IllegalArgumentException if the city does not exist
     */
    public void delete(City city) {
        boolean removed = cities.remove(city);
        if (!removed) {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Returns the number of cities in the list.
     *
     * @return number of cities
     */
    public int countCities() {
        return cities.size();
    }
}
