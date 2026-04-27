package com.ojash.properties.inheritence;

public class Main {
    public static void main(String[] args) {
//        Box box = new Box();
//        Box box2 = new Box(box);
//        System.out.println(box.length +" "+ box.height +" "+ box.width);
//        BoxWeight box3 = new BoxWeight();
//        System.out.println(box3.height +" "+ box3.weight);

        Box box5 = new BoxWeight(2, 3, 4, 6);

        // System.out.println(box5.weight);
        // above statement cannot be executed cause, the reference type is of parent class

        // there are many variables in both parent and child class
        // you are given access to variables that are in the ref type i.e. BoxWeight
        // hence, you should have access to weight variable
        // this also means that the ones you are trying to access should be initialized
        // but here, when the obj itself is of the type parent class, how will you call the constructor
        // this is why err in following line of code
        //  BoxWeight box6 = new Box(2, 3, 4);

       // BoxPrice box = new BoxPrice();
        BoxDesign box = new BoxDesign();
      //  System.out.println(box.);
    }
}
