package com.ticketbookingsystem;

public enum RunningStatus {
    DEPARTED_FROM_STATION, ARRIVED_STATION, BETWEEN_TWO_STATIONS, HALT_AT_STATION, NOT_STARTED;
    private Station fromStation;
    private Station toStation;
    private Station haltAtStation;

    void setFromStation(Station fromStation) {
        this.fromStation = fromStation;
    }

    void setToStation(Station toStation) {
        this.toStation = toStation;
    }

    void setHaltAtStation(Station haltAtStation) {
        this.haltAtStation = haltAtStation;
    }

    public Station getFromStation() {
        return fromStation;
    }

    public Station getToStation() {
        return toStation;
    }

    public Station getHaltAtStation() {
        return haltAtStation;
    }
}
