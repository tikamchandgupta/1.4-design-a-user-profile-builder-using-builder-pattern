package com.epam.campus;

public class UserBuilder {
    User user;
    public UserBuilder(){
        user = new User();
    }

    void addName(String name){
        user.setName(name);
    }
    void addContact(String contact){
        user.setContact(contact);
    }
    void addAddress(String address){
        user.setAddress(address);
    }
    void addAge(int age){
        user.setAge(age);
    }
    User build(){
        return user;
    }
}
