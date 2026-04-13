package com.ticketbookingsystem;

import java.time.LocalDate;

public class UserAccount extends Account{
    private String occupation;
    private int userID;
    private int userIDGenerator = 0;

    UserAccount(String emailID, String password, String name, LocalDate dateOfBirth, String phoneNumber, String address, int age, Gender gender, String occupation ){
        super(emailID, password, name, dateOfBirth, phoneNumber, address, age, gender);
        this.occupation = occupation;
        this.userID = ++userIDGenerator;
        //consider id proofs are verified while creating account
    }

    String getOccupation() {
        return occupation;
    }

    int getUserID() {
        return userID;
    }
}
