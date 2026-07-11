package com.ojash.switchcasejava14;

public class Test {
    private enum Day {
        MON, TUE, WED, THU, FRI, SAT, SUN;
    }

    public static void main(String[] args) {
        Day day = Day.MON;

        // feature 1: no break required
/*        switch (day) {
            case MON, TUE -> {
                System.out.println("hello");
            }
            case FRI -> System.out.println("World");
            default -> System.out.println("fuck off");
        }*/

        // feature 2: can be used as an expression to return some value
        int count = switch (day) {
            case MON, TUE -> {
                if (day == Day.SUN) {
                    throw new RuntimeException("Sunday is holiday");
                }
                System.out.println("hello");
                yield 2;
            }
            case WED -> 0;
            case THU -> 0;
            case FRI -> 1;
            case SAT -> 0;
            case SUN -> 0;
        }; // semicolon is required here, end of assignment
        System.out.println(count);


    }
}
