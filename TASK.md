### As an urban planner, you collect data about cities and need to automatically sort it by population for reporting and analytics.

#### Create a City class with name (string) and population (integer) fields. Implement the Comparable<City> interface for this class so that cities are sorted by population from lowest to highest. Create a list of three different cities with their populations (e.g., "New York" 8.4M, "London" 8.9M, "Paris" 2.1M). Then use the standard Collections.sort method to sort this list and display the sorted list to confirm the correct order.

```java
public class UrbanLauncherApp {
    public static void main(String[] args) {
        // Create a list of cities with different populations
        List<City> cities = new ArrayList<>();
        cities.add(new City("New York", 8400000)); // 8.4 million
        cities.add(new City("London", 8900000)); // 8.9 million
        cities.add(new City("Paris", 2100000)); // 2.1 million
        
        // Sort the list using the standard Collections.sort method
        // The order will be by ascending population thanks to compareTo in City
        Collections.sort(cities);
        
        // Print the sorted list
        for (City city : cities) {
        System.out.println(city);
        }
    }
}
```
