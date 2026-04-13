package com.ticketbookingsystem;

public class Coach {
    public enum CoachClass {
        FIRSTCLASS, SLEEPER, SECONDSITTING;
    }

    private String coachName;
    int noOfSeats;
    float generalPercent;
    private CoachClass coachClass;

    Coach(String coachName, int noOfSeats, CoachClass coachClass, float generalPercent){
        this.coachName = coachName;
        this.noOfSeats = noOfSeats;
        this.coachClass = coachClass;
        this.generalPercent = generalPercent;
    }

    String getCoachName() {
        return coachName;
    }

    int getNoOfSeats() {
        return noOfSeats;
    }

    float getGeneralPercent() {
        return generalPercent;
    }

    CoachClass getCoachClass() {
        return coachClass;
    }
}