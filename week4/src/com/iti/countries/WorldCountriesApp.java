package com.iti.countries;

import java.util.*;
import java.util.stream.Collectors;

/**
 * City class representing a city in a country
 */
class City {
    private int id;
    private String name;
    private int population;
    private String countryCode;

    public City(int id, String name, int population, String countryCode) {
        this.id = id;
        this.name = name;
        this.population = population;
        this.countryCode = countryCode;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPopulation() { return population; }
    public String getCountryCode() { return countryCode; }

    @Override
    public String toString() {
        return String.format("City{id=%d, name='%s', population=%d, countryCode='%s'}", 
                           id, name, population, countryCode);
    }
}

/**
 * Country class representing a country with its cities
 */
class Country {
    private String code;
    private String name;
    private String continent;
    private double surfaceArea;
    private int population;
    private double gnp;
    private int capital;
    private List<City> cities;

    public Country(String code, String name, String continent, double surfaceArea, 
                   int population, double gnp, int capital) {
        this.code = code;
        this.name = name;
        this.continent = continent;
        this.surfaceArea = surfaceArea;
        this.population = population;
        this.gnp = gnp;
        this.capital = capital;
        this.cities = new ArrayList<>();
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getContinent() { return continent; }
    public double getSurfaceArea() { return surfaceArea; }
    public int getPopulation() { return population; }
    public double getGnp() { return gnp; }
    public int getCapital() { return capital; }
    public List<City> getCities() { return cities; }

    public void addCity(City city) {
        cities.add(city);
    }

    /**
     * Find the highest populated city in this country
     * @return the city with highest population, or null if no cities
     */
    public City getHighestPopulatedCity() {
        if (cities.isEmpty()) {
            return null;
        }
        return cities.stream()
                .max(Comparator.comparingInt(City::getPopulation))
                .orElse(null);
    }

    @Override
    public String toString() {
        return String.format("Country{code='%s', name='%s', continent='%s', population=%d}", 
                           code, name, continent, population);
    }
}

/**
 * World Countries Application
 * Analyzes countries and cities data to find:
 * - Highest populated city of each country
 * - Most populated city of each continent
 * - Highest populated capital city
 */
public class WorldCountriesApp {

    private List<Country> countries;
    private Map<String, Country> countryByCode;

    public WorldCountriesApp() {
        countries = new ArrayList<>();
        countryByCode = new HashMap<>();
    }

    public void addCountry(Country country) {
        countries.add(country);
        countryByCode.put(country.getCode(), country);
    }

    public void addCityToCountry(String countryCode, City city) {
        Country country = countryByCode.get(countryCode);
        if (country != null) {
            country.addCity(city);
        }
    }

    /**
     * Find the highest populated city of each country
     * @return map of country name to its highest populated city
     */
    public Map<String, City> findHighestPopulatedCityOfEachCountry() {
        return countries.stream()
                .filter(c -> !c.getCities().isEmpty())
                .collect(Collectors.toMap(
                        Country::getName,
                        Country::getHighestPopulatedCity
                ));
    }

    /**
     * Find the most populated city of each continent
     * @return map of continent to its most populated city
     */
    public Map<String, City> findMostPopulatedCityOfEachContinent() {
        Map<String, City> result = new HashMap<>();
        
        // Group countries by continent
        Map<String, List<Country>> countriesByContinent = countries.stream()
                .collect(Collectors.groupingBy(Country::getContinent));
        
        // For each continent, find the city with maximum population
        for (Map.Entry<String, List<Country>> entry : countriesByContinent.entrySet()) {
            String continent = entry.getKey();
            List<Country> continentCountries = entry.getValue();
            
            Optional<City> maxCity = continentCountries.stream()
                    .flatMap(c -> c.getCities().stream())
                    .max(Comparator.comparingInt(City::getPopulation));
            
            maxCity.ifPresent(city -> result.put(continent, city));
        }
        
        return result;
    }

    /**
     * Find the highest populated capital city
     * Note: This assumes we have information about which city is the capital
     * For this implementation, we'll check if a city's ID matches the country's capital field
     * @return the capital city with highest population, or null if none found
     */
    public City findHighestPopulatedCapitalCity() {
        List<City> capitalCities = new ArrayList<>();
        
        for (Country country : countries) {
            int capitalId = country.getCapital();
            if (capitalId > 0) { // Assuming capital ID > 0 means it exists
                for (City city : country.getCities()) {
                    if (city.getId() == capitalId) {
                        capitalCities.add(city);
                        break;
                    }
                }
            }
        }
        
        if (capitalCities.isEmpty()) {
            return null;
        }
        
        return capitalCities.stream()
                .max(Comparator.comparingInt(City::getPopulation))
                .orElse(null);
    }

    /**
     * Print all analysis results
     */
    public void printAnalysis() {
        System.out.println("=== WORLD COUNTRIES ANALYSIS ===\n");
        
        // 1. Highest populated city of each country
        System.out.println("--- Highest Populated City of Each Country ---");
        Map<String, City> highestByCountry = findHighestPopulatedCityOfEachCountry();
        for (Map.Entry<String, City> entry : highestByCountry.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().getName() 
                             + " (Population: " + entry.getValue().getPopulation() + ")");
        }
        System.out.println();
        
        // 2. Most populated city of each continent
        System.out.println("--- Most Populated City of Each Continent ---");
        Map<String, City> highestByContinent = findMostPopulatedCityOfEachContinent();
        for (Map.Entry<String, City> entry : highestByContinent.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().getName() 
                             + " (Population: " + entry.getValue().getPopulation() + ")");
        }
        System.out.println();
        
        // 3. Highest populated capital city
        System.out.println("--- Highest Populated Capital City ---");
        City highestCapital = findHighestPopulatedCapitalCity();
        if (highestCapital != null) {
            System.out.println(highestCapital.getName() + " (Population: " 
                             + highestCapital.getPopulation() + ")");
        } else {
            System.out.println("No capital city data available.");
        }
    }

    /**
     * Main method with sample data
     */
    public static void main(String[] args) {
        WorldCountriesApp app = new WorldCountriesApp();

        // Create sample countries
        Country egypt = new Country("EGY", "Egypt", "Africa", 1001450, 102334000, 361.8, 1);
        Country usa = new Country("USA", "United States", "North America", 9372610, 331002000, 21427.7, 2);
        Country uk = new Country("GBR", "United Kingdom", "Europe", 242900, 67886000, 2827.1, 3);
        Country japan = new Country("JPN", "Japan", "Asia", 377975, 126476000, 5081.8, 4);
        Country brazil = new Country("BRA", "Brazil", "South America", 8515767, 212559000, 1839.8, 5);

        app.addCountry(egypt);
        app.addCountry(usa);
        app.addCountry(uk);
        app.addCountry(japan);
        app.addCountry(brazil);

        // Add cities to Egypt
        app.addCityToCountry("EGY", new City(1, "Cairo", 9500000, "EGY"));
        app.addCityToCountry("EGY", new City(2, "Alexandria", 5200000, "EGY"));
        app.addCityToCountry("EGY", new City(3, "Giza", 4000000, "EGY"));

        // Add cities to USA
        app.addCityToCountry("USA", new City(4, "New York", 8336000, "USA"));
        app.addCityToCountry("USA", new City(5, "Los Angeles", 3979000, "USA"));
        app.addCityToCountry("USA", new City(6, "Chicago", 2693000, "USA"));
        app.addCityToCountry("USA", new City(7, "Washington D.C.", 705000, "USA"));

        // Add cities to UK
        app.addCityToCountry("GBR", new City(8, "London", 8982000, "GBR"));
        app.addCityToCountry("GBR", new City(9, "Birmingham", 1141000, "GBR"));
        app.addCityToCountry("GBR", new City(10, "Manchester", 547600, "GBR"));

        // Add cities to Japan
        app.addCityToCountry("JPN", new City(11, "Tokyo", 13960000, "JPN"));
        app.addCityToCountry("JPN", new City(12, "Osaka", 2725000, "JPN"));
        app.addCityToCountry("JPN", new City(13, "Kyoto", 1475000, "JPN"));

        // Add cities to Brazil
        app.addCityToCountry("BRA", new City(14, "Sao Paulo", 12325000, "BRA"));
        app.addCityToCountry("BRA", new City(15, "Rio de Janeiro", 6747000, "BRA"));
        app.addCityToCountry("BRA", new City(16, "Brasilia", 3055000, "BRA"));

        // Run analysis
        app.printAnalysis();
    }
}
