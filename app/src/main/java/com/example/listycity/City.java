package com.example.listycity;

import androidx.annotation.NonNull;

/**
 * This is a class that defines a City.
 * <p>
 * A City has a name and the province it belongs to.
 */
public class City implements Comparable<City> {
    /**
     * The name of the city.
     */
    private final String city;

    /**
     * The name of the province the city belongs to.
     */
    private final String province;

    /**
     * Constructs a City with a name and a province.
     *
     * @param city     the city name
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
        return this.city;
    }

    /**
     * Gets the province name.
     *
     * @return the province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Two City objects are equal if both city and province match.
     *
     * @param o the other object
     * @return true if equal, otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * Hash code based on city and province.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }

    /**
     * String representation of the City.
     *
     * @return a string with city and province
     */
    @NonNull
    @Override
    public String toString() {
        return city + ", " + province;
    }

    /**
     * Compares this City with the specified City for order based on the city name.
     *
     * @param other the City to be compared
     * @return a negative integer, zero, or a positive integer as this city's name
     * is less than, equal to, or greater than the specified city's name
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }
}
