package com.ojash.patternmatching;

public sealed interface Vehicle permits Car, Bike{
    void drive();
}
