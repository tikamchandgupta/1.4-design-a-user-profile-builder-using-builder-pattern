package com.epam.campus;

public class UserDirector {
    UserBuilder userBuilder;
    public UserDirector(){
        userBuilder = new UserBuilder();
    }

    User construct(String name, int age, String address, String contact){
        userBuilder.addName(name);
        userBuilder.addAge(age);
        userBuilder.addAddress(address);
        userBuilder.addContact(contact);

        return userBuilder.build();
    }
}
