2package com.ticketbookingsystem;

import java.util.ArrayList;

public class Station {
    public enum StationType{
        CENTRAL, JUNCTION, TERMINAL;
    }
    private String stationName;
    private String stationCode;
    private String address;
    private StationType stationType;

    private ArrayList<TimeTableRecord> stationTimeTable;

    Station(String stationName, String stationCode, String address, StationType stationType){
        this.stationName = stationName;
        this.stationCode = stationCode;
        this.address = address;
        this.stationType = stationType;
        this.stationTimeTable = new ArrayList<>();
    }
    void linkTimeTable(ArrayList<TimeTableRecord> timeTable){
        stationTimeTable = timeTable;
    }

    String getStationName() {
        return stationName;
    }

    String getStationCode() {
        return stationCode;
    }

    String getAddress() {
        return address;
    }

    StationType getStationType() {
        return stationType;
    }

    ArrayList<TimeTableRecord> getStationTimeTable() {
        return stationTimeTable;
    }
}
