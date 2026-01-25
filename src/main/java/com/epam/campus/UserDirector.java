package com.epam.campus;

public class UserDirector {
    UserBuilder userBuilder;
    public UserDirector(){
        userBuilder = new UserBuilder();
    }

    User construct(String name, int age, String address, String contact){
        return userBuilder.addName(name).addAge(age).addAddress(address).addContact(contact).build();
    }
}
