package com.epam.campus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Set;
import java.util.UUID;

public class User {

    private final UUID id;
    private final String name;
    private final String email;
    private final String phone;
    private final LocalDate dateOfBirth;
    private final int age;
    private final String address;
    private final Set<String> roles;
    private final boolean active;
    private final LocalDateTime createdAt;

    private User(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.dateOfBirth = builder.dateOfBirth;
        this.age = builder.age;
        this.address = builder.address;
        this.roles = Collections.unmodifiableSet(builder.roles);
        this.active = builder.active;
        this.createdAt = builder.createdAt;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public int getAge() { return age; }
    public String getAddress() { return address; }
    public Set<String> getRoles() { return roles; }
    public boolean isActive() { return active; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public static class Builder {
        private UUID id = UUID.randomUUID();
        private String name;
        private String email;
        private String phone;
        private LocalDate dateOfBirth;
        private int age;
        private String address;
        private Set<String> roles = Set.of("USER");
        private boolean active = true;
        private LocalDateTime createdAt = LocalDateTime.now();

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder dateOfBirth(LocalDate dob) {
            this.dateOfBirth = dob;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder roles(Set<String> roles) {
            this.roles = roles;
            return this;
        }

        public Builder active(boolean active) {
            this.active = active;
            return this;
        }

        public User build() {
            if (name == null || name.isBlank()) {
                throw new IllegalStateException("Name is required");
            }
            if (email == null || !email.contains("@")) {
                throw new IllegalStateException("Valid email is required");
            }
            if (age < 0) {
                throw new IllegalStateException("Age cannot be negative");
            }

            return new User(this);
        }
    }
}
