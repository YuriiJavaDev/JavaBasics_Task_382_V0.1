package com.yurii.pavlenko.app;

import com.yurii.pavlenko.urban.models.City;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Main application for city data management.
 */
public class UrbanLauncherApp {

    public static void main(String[] args) {
        List<City> cities = new ArrayList<>();
        cities.add(new City("New York", 8400000));
        cities.add(new City("London", 8900000));
        cities.add(new City("Paris", 2100000));

        // Sort the list using the standard Collections utility
        Collections.sort(cities);

        // Print the sorted results
        for (City city : cities) {
            System.out.println(city);
        }
    }
}