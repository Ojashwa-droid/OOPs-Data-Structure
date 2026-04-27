package com.ojash;

public class main {
    public static void main(String[] args) {
        // Three different daa types for a  student


        Student ojas = new Student();

        System.out.println(ojas.rNo);
        System.out.println(ojas.name);
        System.out.println(ojas.marks);

        ojas.greeting();

        Student random = new Student(ojas);
        Student random2 = new Student();
        System.out.println(random2.name);

        // making a reference variable to point to the same object
        Student one = new Student();
        Student two = one;

        one.name = "Something Something";
        System.out.println(two.name);
        two.name = "Kuch kuch";
        System.out.println(one.name);

    }
}
// Creating a class for a student that contains all the
// properties of student -> name, roll number and marks
 class Student {
    int rNo;
    String name;
    float marks;

    // we need a way to add the values of the above properties
    // object by object
    // we need one word to access every object

    Student () {
        // this is how to call another constructor within a constructor
        // internally:  new Student(13, "default person", 100.34f);
        this (13, "default person", 100.34f);
    }

    // Student arpit = new Student(23, "Arpit", 67.8f);
    // here, 'this' will be replaced by arpit
    // we can  create as many as objects as we want
    Student (int rNo, String name, float marks) {
        this.rNo = rNo;
        this.name = name;
        this.marks = marks;
    }

    Student (Student other) {
        this.name = other.name;
        this.rNo = other.rNo;
        this.marks = other.marks;
    }



    void greeting () {
        System.out.println("Hello "  + name);
    }

    void changeName (String newName) {
        this.name = newName;
    }
}
