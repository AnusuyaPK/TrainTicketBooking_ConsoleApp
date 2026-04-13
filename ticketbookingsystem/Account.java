package com.ticketbookingsystem;

import java.time.LocalDate;
import java.util.Objects;

public class Account {
    enum SessionStatus{
        ACTIVE, CLOSED;
    }
    private String name;
    private LocalDate dateOfBirth;
    private String phoneNumber;
    private String address;
    private int age;
    private Gender gender;
    private SessionStatus sessionStatus;
    private String emailID;
    private String password;
    private final static int ageLimitAccountCreation = 18;
    Account(String emailID, String password, String name, LocalDate dateOfBirth, String phoneNumber, String address, int age, Gender gender){
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.age = age;
        this.gender = gender;
        this.sessionStatus = SessionStatus.CLOSED;
        this.emailID = emailID;
        this.password = password;
    }
    void activateSession() {
        this.sessionStatus = SessionStatus.ACTIVE;
    }
    void closeSession() {
        this.sessionStatus = SessionStatus.CLOSED;
    }
    boolean isSessionActive(){
        return sessionStatus == SessionStatus.ACTIVE;
    }

    String getPhoneNumber() {
        return phoneNumber;
    }
    String getEmailID() {
        return emailID;
    }
    boolean checkPassword(String passwordToCheck){
        return (Objects.equals(passwordToCheck, password));
    }

    String getName() {
        return name;
    }
    LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    String getAddress() {
        return address;
    }
    int getAge() {
        return age;
    }
    Gender getGender() {
        return gender;
    }
    SessionStatus getSessionStatus() {
        return sessionStatus;
    }
    static int getAgeLimitAccountCreation() {
        return ageLimitAccountCreation;
    }
}
