package com.ojash;

public class WrapperExample {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        Integer num = 43; // or Integer num = new Integer(43);


        final A ojas = new A("Ojashwa tripathi");
        ojas.name  = "Tripathi";
        // kunal = new A("New object");

        // when a non-primitve is final, you cannot reassign it,
        // although you can change the values and play aroud , you can not
        // reassign it to any other object


        A obj = new A("random name");
        System.out.println(obj);




    }

}

class A {
    final int num = 17;

    String name;

    public A(String name) {
        this.name = name;
    }
}

