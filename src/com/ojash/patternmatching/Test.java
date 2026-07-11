package com.ojash.patternmatching;

public class Test {
    public static void main(String[] args) {
        Object object = new Car();

//        if (object instanceof Car) {
//            Car car = (Car) object;
//            car.drive();
//        } else if (object instanceof Bike bike) {
//            bike.drive();
//        }

        if (object instanceof Vehicle vehicleObj) {
            vehicleObj.drive();
        }
    }
}
