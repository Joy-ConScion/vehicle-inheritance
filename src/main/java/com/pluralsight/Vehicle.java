package com.pluralsight;

public class Vehicle {
    private String color;
    private int numberOfPassengars;
    private int cargoCapacity;
    private int fuelCapacity;

//    public Vehicle (){
//        String color = "";
//        int numberOfPassengars = 0;
//        int cargoCapacity = 0;
//        int fuelCapacity = 0;
//    }

    public Vehicle(String color, int numberOfPassengars, int cargoCapacity, int fuelCapacity) {
        this.color = color;
        this.numberOfPassengars = numberOfPassengars;
        this.cargoCapacity = cargoCapacity;
        this.fuelCapacity = fuelCapacity;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getNumberOfPassengars() {
        return numberOfPassengars;
    }

    public void setNumberOfPassengars(int numberOfPassengars) {
        this.numberOfPassengars = numberOfPassengars;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    public void setCargoCapacity(int cargoCapacity) {
        this.cargoCapacity = cargoCapacity;
    }

    public int getFuelCapacity() {
        return fuelCapacity;
    }

    public void setFuelCapacity(int fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }
}
