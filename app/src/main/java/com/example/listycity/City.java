package com.example.listycity;

import java.util.Objects;

/**
 * Represents a city identified by a city name and a province name.
 * This class supports sorting by city name.
 */
public class City implements Comparable<City> {

    /** City name (e.g., Edmonton). */
    private final String city;

    /** Province name (e.g., Alberta). */
    private final String province;

    /**
     * Creates a City object with a city name and a province name.
     *
     * @param city the city name
     * @param province the province name
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     *
     * @return the city name
     */
    public String getCityName() {
        return city;
    }

    /**
     * Gets the province name.
     *
     * @return the province name
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * Compares two City objects by their city name (lexicographic order).
     *
     * @param other another City object
     * @return negative/zero/positive if this city name is less/equal/greater
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Two City objects are equal if both city and province are equal.
     *
     * @param o the other object
     * @return true if equal; false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Hash code consistent with equals().
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
