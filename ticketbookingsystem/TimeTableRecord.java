package com.ticketbookingsystem;

import java.time.LocalTime;

public class TimeTableRecord{
    private int rowID;// specific to train
    private LocalTime arrival;
    private LocalTime departure;
    private int haltInMinutes;
    private int day;
    private int distancekm;

    private Station station;
    private Train train;

    TimeTableRecord(int rowID, Train train, Station station, LocalTime arrival, LocalTime departure, int haltInMinutes, int day, int distancekm){
        this.rowID = rowID;
        this.train = train;
        this.station = station;
        this.arrival = arrival;
        this.departure = departure;
        this.haltInMinutes = haltInMinutes;
        this.day = day;
        this.distancekm = distancekm;
    }

    int getRowID() {
        return rowID;
    }
    Train getTrain() {
        return train;
    }

    Station getStation() {
        return station;
    }

    LocalTime getArrival() {
        return arrival;
    }

    LocalTime getDeparture() {
        return departure;
    }

    int getHaltInMinutes() {
        return haltInMinutes;
    }

    int getDay() {
        return day;
    }

    int getDistancekm() {
        return distancekm;
    }

    void setRowID(int rowID) {
        this.rowID = rowID;
    }

    void setArrival(LocalTime arrival) {
        this.arrival = arrival;
    }

    void setDeparture(LocalTime departure) {
        this.departure = departure;
    }

    void setHaltInMinutes(int haltInMinutes) {
        this.haltInMinutes = haltInMinutes;
    }

    void setDay(int day) {
        this.day = day;
    }

    void setDistancekm(int distancekm) {
        this.distancekm = distancekm;
    }
}
