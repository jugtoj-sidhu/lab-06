package com.example.listycitylab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city : This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return : Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This checks if the city is in the city list
     * @param city : This is the candidate city to check if it is in city list
     * @return : True if the city is in cities list and false if it is not
     */
    public Boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This checks if the city is present in the list. If it is then remove it from the list, if not the **throw an exception**
     * @param city : This is the candidate city to be deleted from the list (if it exists)
     */
    public void delete(City city) {
        if (cities.contains(city)) {
            cities.remove(city);
        } else {
            throw new IllegalArgumentException("Can't remove this city from list, as it isn't present in the list: " + city);
        }
    }

    /**
     * This returns how many cities are in the cities list
     * @return Integer representing amount of cities in cities list
     */
    public int countCities() {
        return cities.size();
    }
}
