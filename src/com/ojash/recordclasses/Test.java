package com.ojash.recordclasses;

public class Test {
    public static void main(String[] args) {
        User user = new User("Ojashwa tripathi", 22);
        System.out.println(user);

        User.SubClassRecordUser subClassUser = new User.SubClassRecordUser("Ojashwa tripathi", 22);
        System.out.println(subClassUser.printNameAge(user));

        System.out.println(user.compareTo(new User("Ojashwa tripathi", 22)));

        User.SubClassStaticUser staticUser = new User.SubClassStaticUser();
        staticUser.printNameAge(user);

        User.SubClassNonStaticUser nonStaticUser = user.new SubClassNonStaticUser();
        nonStaticUser.printNameAge(user);
    }
}
