package com.epam.campus;

public class UserBuilder {
    User user;
    public UserBuilder(){
        user = new User();
    }

    UserBuilder addName(String name){
        user.setName(name);
        return this;
    }
    UserBuilder addContact(String contact){
        user.setContact(contact);
        return this;
    }
    UserBuilder addAddress(String address){
        user.setAddress(address);
        return this;
    }
    UserBuilder addAge(int age){
        user.setAge(age);
        return this;
    }
    User build(){
        return user;
    }
}
