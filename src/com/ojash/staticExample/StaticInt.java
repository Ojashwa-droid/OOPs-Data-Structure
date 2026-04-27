package com.ojash.staticExample;

// this is a demo to show initialization of static variables
public class StaticInt {
    static int a = 4;
    static int b;
    // will run only once, when the first obj is created i.e. when the class in loaded for the first time
    static {
        System.out.println("I am in static block");
        b = a * 5;
    }
    public static void main(String[] args) {
        StaticInt obj = new StaticInt();
        System.out.println(StaticInt.a +" "+ StaticInt.b);

        StaticInt.b += 3;

        StaticInt obj2 = new StaticInt();
        System.out.println(StaticInt.a +" "+ StaticInt.b);

    }
}
