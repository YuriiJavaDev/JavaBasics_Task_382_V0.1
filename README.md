# Urban Planning: Automated Sorting (JavaBasics_Task_382_V0.1)

## 📖 Description
Urban data analytics require efficient ways to organize information. This project demonstrates how the **`Comparable<T>`** interface integrates with the **Java Collections Framework**. By defining a "natural order" based on population, we enable the `Collections.sort()` method to process a list of `City` objects automatically. This showcases the power of polymorphism and standardized interfaces in Java for solving real-world data organization tasks.

## 📋 Requirements Compliance
- **Data Modeling**: Created a `City` class with `name` and `population` fields.
- **Interface Implementation**: Realized the `Comparable<City>` interface for population-based comparison.
- **Ascending Order**: Implemented logic to sort from the smallest to the largest population.
- **Collection Integration**: Used `Collections.sort()` to demonstrate automated sorting.

## 🚀 Architectural Stack
- Java 8+ (Collections API, Comparable Interface)

## 🏗️ Implementation Details
- **City**: The domain model that "knows" how to compare itself with other cities.
- **UrbanLauncherApp**: The entry point that creates, sorts, and displays the urban data.

## 📋 Expected result
```text
City{name='Paris', population=2100000}
City{name='New York', population=8400000}
City{name='London', population=8900000}
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_382/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── UrbanLauncherApp.java
    │                 └── urban/
    │                     └── models/
    │                         └── City.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.urban.models.City;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UrbanLauncherApp {

    public static void main(String[] args) {
        List<City> cities = new ArrayList<>();
        cities.add(new City("New York", 8400000));
        cities.add(new City("London", 8900000));
        cities.add(new City("Paris", 2100000));

        Collections.sort(cities);

        for (City city : cities) {
            System.out.println(city);
        }
    }
}
```
```java
package com.yurii.pavlenko.urban.models;

public class City implements Comparable<City> {
    private final String name;
    private final int population;

    public City(String name, int population) {
        this.name = name;
        this.population = population;
    }

    @Override
    public int compareTo(City other) {
        return Integer.compare(this.population, other.population);
    }

    @Override
    public String toString() {
        return "City{name='" + name + "', population=" + population + "}";
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
