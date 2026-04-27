package com.ojash.staticExample;

public class Human {
    int age;
    String name;
    int salary;
    float height;
    boolean marrried;
    static long population;




    static void message(){
        System.out.println("Hello world");
    }
    public Human(int age, String name, int salary, float height, boolean marrried) {
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.height = height;
        this.marrried = marrried;
        Human.population += 1;

        Human.message();
    }


}
