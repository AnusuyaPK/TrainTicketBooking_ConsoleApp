package com.ticketbookingsystem;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;

public class Train {

    private String trainName;
    private int trainNumber;// say a uniq no
    private int noOfCoaches;
    protected int speed;
    private int firstClassWLCount;
    private int sleeperWLCount;
    private int secondSittingWLCount;

    private int farePerKmFirstClass;
    private int farePerKmSleeper;
    private int farePerKmSecondSitting;
    private int tatkalPercent;

    private ArrayList<Ticket> wlTicketsList;
    private ArrayList<DayOfWeek> serviceDays;
    private ArrayList<FirstClassCoach> firstClassCoaches;
    private ArrayList<SleeperCoach> sleeperCoaches;
    private ArrayList<SecondSittingCoach> secondSittingCoaches;
    private ArrayList<TimeTableRecord> trainTimeTable;

    static private int trainNumberGenerator = 0;
    Train(String trainName, int speed, int firstClassWLCount, int sleeperWLCount, int secondSittingWLCount,
                    int farePerKmFirstClass, int farePerKmSleeper, int farePerKmSecondSitting, int tatkalPercent){
        this.trainName = trainName;
        this.speed = speed;
        this.firstClassWLCount = firstClassWLCount;
        this.sleeperWLCount = sleeperWLCount;
        this.secondSittingWLCount = secondSittingWLCount;
        this.trainNumber = ++trainNumberGenerator;

        this.trainTimeTable = new ArrayList<>();
        this.firstClassCoaches = new ArrayList<>();
        this.sleeperCoaches = new ArrayList<>();
        this.secondSittingCoaches = new ArrayList<>();
        this.wlTicketsList = new ArrayList<>();
        this.farePerKmFirstClass = farePerKmFirstClass;
        this.farePerKmSleeper = farePerKmSleeper;
        this.farePerKmSecondSitting = farePerKmSecondSitting;
        this.tatkalPercent = tatkalPercent;// fare - extra percent from general
    }
    void addCoachDetails(int firstClassCount, int firstClassNoOfSeats, float firstClassGeneralPercent, int sleeperCount,
                                      int sleeperNoOfSeats, float sleeperGeneralPercent, int secondSittingCount, int secondSittingNoOfSeats,
                                      float secondSittingGeneralPercent){
        for(int count = 1; count <= firstClassCount; count++ ){
            FirstClassCoach coachDetails = new FirstClassCoach("A"+Integer.toString(count),firstClassNoOfSeats, firstClassGeneralPercent);
            firstClassCoaches.add(coachDetails);
        }
        for(int count = 1; count <= sleeperCount; count++ ){
            SleeperCoach coachDetails = new SleeperCoach("S"+Integer.toString(count),sleeperNoOfSeats, sleeperGeneralPercent);
            sleeperCoaches.add(coachDetails);
        }
        for(int count = 1; count <= secondSittingCount; count++ ){
            SecondSittingCoach coachDetails = new SecondSittingCoach("D"+Integer.toString(count),secondSittingNoOfSeats, secondSittingGeneralPercent);
            secondSittingCoaches.add(coachDetails);
        }
        noOfCoaches = firstClassCoaches.size() + sleeperCoaches.size() + secondSittingCoaches.size();
    }
    void setServiceDays(ArrayList<DayOfWeek> serviceDays){
        this.serviceDays = serviceDays;
    }
    boolean linkTimeTable(ArrayList<TimeTableRecord> timeTable){
        trainTimeTable = timeTable;
        return true;
    }

    String getTrainName() {
        return trainName;
    }

    int getTrainNumber() {
        return trainNumber;
    }

    ArrayList<DayOfWeek> getServiceDays() {
        return serviceDays;
    }

    ArrayList<FirstClassCoach> getFirstClassCoaches() {
        return firstClassCoaches;
    }

    ArrayList<SleeperCoach> getSleeperCoaches() {
        return sleeperCoaches;
    }

    ArrayList<SecondSittingCoach> getSecondSittingCoaches() {
        return secondSittingCoaches;
    }

    ArrayList<TimeTableRecord> getTrainTimeTable() {
        return trainTimeTable;
    }


    LocalTime getDepartureTime(Station station){
        for (TimeTableRecord record: trainTimeTable){
            if(record.getStation() == station){
                return record.getDeparture();
            }
        }
        return null;
    }
    LocalTime getArrivalTime(Station station){
        for (TimeTableRecord record: trainTimeTable){
            if(record.getStation() == station){
                return record.getArrival();
            }
        }
        return null;
    }
    int getDay(Station station){
        for (TimeTableRecord record: trainTimeTable){
            if(record.getStation() == station){
                return record.getDay();
            }
        }
        return -1;
    }
    int getHaltInMinute(Station station){
        for (TimeTableRecord record: trainTimeTable){
            if(record.getStation() == station){
                return record.getHaltInMinutes();
            }
        }
        return -1;
    }
    int getDistance(Station station){
        for (TimeTableRecord record: trainTimeTable){
            if(record.getStation() == station){
                return record.getDistancekm();
            }
        }
        return -1;
    }

    ArrayList<Ticket> getWlTicketsList() {
        return wlTicketsList;
    }

    int getFirstClassWLCount() {
        return firstClassWLCount;
    }

    int getSleeperWLCount() {
        return sleeperWLCount;
    }

    int getSecondSittingWLCount() {
        return secondSittingWLCount;
    }

    int getFarePerKmFirstClass() {
        return farePerKmFirstClass;
    }

    int getFarePerKmSleeper() {
        return farePerKmSleeper;
    }

    int getFarePerKmSecondSitting() {
        return farePerKmSecondSitting;
    }

    int getTatkalPercent() {
        return tatkalPercent;
    }

    void addToWLTickets(Ticket ticket){
        wlTicketsList.add(ticket);
    }
    int getNoOfCoaches() {
        return noOfCoaches;
    }

    int getSpeed() {
        return speed;
    }
}
