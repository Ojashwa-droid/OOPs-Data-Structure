package com.ojash.properties.inheritence;

public class BoxWeight extends Box{
    double weight;

    public BoxWeight() {
        super();
        this.weight = -1;
    }

    BoxWeight (BoxWeight other) {
        super(other);
        weight = other.weight;
    }

    public BoxWeight(double length, double height, double width, double weight) {
        super(length, height, width); // what is this?
        // call the parent class constructor
        // used to initialize values present in parent class

        System.out.println(super.height); // to directly access the variables of the super-class


        this.weight = weight;
    }
}
