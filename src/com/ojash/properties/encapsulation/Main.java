package com.ojash.properties.encapsulation;

public class Main {
    public static void main(String[] args) {
        Student student = new Student();
//        student.name = "Ojas";
//        System.out.println(student.name);

        student.setName("Ojas");
        System.out.println(student.getName());
        student.setAge(-39);


    }
}
