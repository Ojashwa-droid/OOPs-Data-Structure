package com.ojash;

public class VehicleDemo {
    public static void main(String[] args) {
        // Creating an instance of the class Vehicle
        Vehicle maruti = new Vehicle();
        maruti.passanger = 4;
        maruti.fuelCapacity = 50;
        maruti.mpg = 55;

        // The class variables an functions can be accessed through (.) and be assigned values

        int range = maruti.fuelCapacity * maruti.mpg;
        System.out.println("Maruti can have " + maruti.passanger + " passengers with range of " + range);
    }
}
