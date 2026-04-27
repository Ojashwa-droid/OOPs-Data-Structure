package com.ojash.properties.encapsulation;

public class Student {
    private String name;
    private int age;
    private double rollNo;


//    public String getName() {
//        return name;
//    }
//
//
//    public void setName(String name) {
//        this.name = name;
//    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0){
            System.out.println("Invaild Age");
        } else {
            this.age = age;
        }
    }

    public double getRollNo() {
        return rollNo;
    }

    public void setRollNo(double rollNo) {
        this.rollNo = rollNo;
    }

    public void sayHello(){
        System.out.println("Hello how ya doing!");
    }
}
