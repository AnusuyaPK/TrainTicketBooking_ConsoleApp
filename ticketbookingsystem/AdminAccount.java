package com.ticketbookingsystem;

import java.time.LocalDate;

public class AdminAccount extends Account{
    private int employeeID;
    static private int employeeIdGenerator = 0;
    AdminAccount (String emailID, String password, String name, LocalDate dateOfBirth, String phoneNumber, String address, int age, Gender gender){
        super(emailID, password, name, dateOfBirth, phoneNumber, address, age, gender);
        this.employeeID = ++employeeIdGenerator;
    //assume: verifies employment details while creating account
    }

    int getEmployeeID() {
        return employeeID;
    }
}
