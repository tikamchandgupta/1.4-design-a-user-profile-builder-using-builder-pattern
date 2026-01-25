package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        UserDirector userDirector = new UserDirector();
        User user = userDirector.construct("Ram", 18, "Ayodhya", "Ram");
        System.out.println(user.getName());
    }
}
