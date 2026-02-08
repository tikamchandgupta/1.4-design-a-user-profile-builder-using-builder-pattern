package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        User user = new User.Builder()
                .name("John Doe")
                .email("john.doe@example.com")
                .phone("+1-555-1234")
                .dateOfBirth(LocalDate.of(1998, 3, 15))
                .age(26)
                .address("221B Baker Street, London")
                .roles(Set.of("USER", "EDITOR"))
                .build();

    }
}
