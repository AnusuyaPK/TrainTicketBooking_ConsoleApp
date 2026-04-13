package com.ticketbookingsystem;

public class PassengerDetails {
    public enum PNRStatus{
        CNF, WL, CAN;
    }
    private String name;
    private int age;
    private int passengerNumber;
    private Gender gender;
    private Coach coach;
    private Seat seat;
    private PNRStatus pnrStatus;

    PassengerDetails(int passengerNumber, String name, int age, Gender gender, Coach coach, Seat seat, PNRStatus pnrStatus){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.coach = coach;
        this.seat = seat;
        this.pnrStatus = pnrStatus;
        this.passengerNumber = passengerNumber;
    }

    void setPnrStatus(PNRStatus pnrStatus) {
        this.pnrStatus = pnrStatus;
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    Gender getGender() {
        return gender;
    }

    Coach getCoach() {
        return coach;
    }

    Seat getSeat() {
        return seat;
    }

    PNRStatus getPnrStatus() {
        return pnrStatus;
    }

    int getPassengerNumber() {
        return passengerNumber;
    }

    void setCoach(Coach coach) {
        this.coach = coach;
    }

    void setSeat(Seat seat) {
        this.seat = seat;
    }
}
