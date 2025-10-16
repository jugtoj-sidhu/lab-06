package com.example.listycitylab6;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * Constructor for each city object
     * @param city : the name of the city
     * @param province : the name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return : city attribute for city object
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province
     * @return : province name of city object
     */
    String getProvinceName(){
        return this.province;
    }


    /**
     * This method compares cities based on city name field
     * @return : -1 if the caller is greater than the city name
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o; //typecasting
        return this.city.compareTo(city.getCityName());
    }

    /**
     * This is changing how we define if two city objects are equal, they are only equal if both city name and province attribute are equal
     * @param o : This is the object to compare to
     * @return : Returns true if the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * This is changing the hashcode such that it is consistent with equals
     * @return : the hash code for the city object
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }
}
