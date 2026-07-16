package com.ojash.recordclasses;

public record User(String name, int age) implements Comparable<User> {
    public User {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }

    record SubClassRecordUser() {
        public SubClassRecordUser(String name, int age) {
            this();
        }

        public String printNameAge(User user) {
            return user.name() + " " + user.age();
        }
    }

    static class SubClassStaticUser {
        public void printNameAge(User user) {
            System.out.println("From static class: " + user.name() + " " + user.age());
        }
    }

     class SubClassNonStaticUser {
        public void printNameAge(User user) {
            System.out.println("From non-static class: " + user.name() + " " + user.age());
        }
    }

    @Override
    public int compareTo(User o) {
        if (this.equals(o)) return 0;
        else if (this.age < o.age) return -1;
        else return 1;
    }
}
