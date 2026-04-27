package com.ojash.staticExample;

public class Main {
    public static void main(String[] args) {
//      Human ojas = new Human(20, "Ojashwa Tripathi", 10000, 6.01f, false);
//      Human kunal = new Human(31, "Rahul", 18000, 5.10f, true);
//      Human arpit = new Human(31, "Arpit", 18000, 5.10f, true);
//
//        System.out.println(Human.population);
//        System.out.println(Human.population);
//        System.out.println(Human.population);
//        greetings();



    }
    static void fun(){
       // greetings(); // you can not use this in a static method as this requires
        // an instance
        // But, the function you are using it in doesn't need an instance as it is static


        // you cannot access non-static stuff without referencing their instance in
        // a static method

        // here, i'm referencing the greetings method in an object
        Main obj = new Main();
        obj.greetings();

    }


    // sth that is noy static belongs to an object
    void greetings(){
        System.out.println("Hello");
    }

}
