package com.ticketbookingsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Ticket {

    static private int childAgeLimit = 12;
    static private int maxPassengerCount = 6;

    public enum PaymentStatus{
        PAID, UNPAID;
    }

    private long pnrNumber;// consider a unique number


    private LocalDateTime dateTimeOfBooking;
    private LocalDate dateOfBoarding;
    private LocalDateTime scheduledDeparture;
    private LocalDateTime scheduledArrival;
    private int adultCount;
    private int childCount;
    private String passengerMobileNo;
    private int travelDistance;
    protected int ticketFare;

    private PaymentStatus paymentStatus;
    protected Seat.Quota quota;

    private Coach.CoachClass coachClass;
    private Station fromStation;
    private Station toStation;
    private Train train;

    private ArrayList<PassengerDetails> passengerList;
    static private int pnrNumberGenerator = 0;
    Ticket(Train train, Seat.Quota quota, Coach.CoachClass coachClass, Station fromStation,
                     Station toStation, LocalDate dateOfBoarding, String passengerMobileNo,
                     LocalDateTime scheduledDeparture, LocalDateTime scheduledArrival, int travelDistance){
        this.train = train;
        this.quota = quota;
        this.dateTimeOfBooking = LocalDateTime.now();
        this.coachClass = coachClass;
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.dateOfBoarding = dateOfBoarding;
        this.scheduledDeparture = scheduledDeparture;
        this.scheduledArrival = scheduledArrival;
        this.passengerMobileNo = passengerMobileNo;
        this.travelDistance = travelDistance;
        this.ticketFare = 0;
        this.pnrNumber = ++pnrNumberGenerator;
        this.passengerList = new ArrayList<>();
        this.adultCount = 0;
        this.childCount = 0;
        this.paymentStatus = PaymentStatus.UNPAID;
    }
    boolean addPassengerDetails(PassengerDetails passengerDetails){
        if(passengerList.size() < maxPassengerCount){
            passengerList.add(passengerDetails);
            if(passengerDetails.getAge() < childAgeLimit){
                this.childCount++;
            }
            else{
                this.adultCount++;
            }
            return true;
        }
        return false;
    }

    static int getMaxPassengerCount() {
        return maxPassengerCount;
    }

    long getPnrNumber() {
        return pnrNumber;
    }

    Train getTrain() {
        return train;
    }

    Seat.Quota getQuota() {
        return quota;
    }

    LocalDateTime getDateTimeOfBooking() {
        return dateTimeOfBooking;
    }

    Coach.CoachClass getCoachClass() {
        return coachClass;
    }

    Station getFromStation() {
        return fromStation;
    }

    Station getToStation() {
        return toStation;
    }

    LocalDate getDateOfBoarding() {
        return dateOfBoarding;
    }

    LocalDateTime getScheduledDeparture() {
        return scheduledDeparture;
    }

    LocalDateTime getScheduledArrival() {
        return scheduledArrival;
    }

    String getPassengerMobileNo() {
        return passengerMobileNo;
    }

    int getTravelDistance() {
        return travelDistance;
    }

    ArrayList<PassengerDetails> getPassengerList() {
        return passengerList;
    }

    int getTicketFare() {
        return ticketFare;
    }
    void setPaymentStatus(PaymentStatus paymentStatus){
        this.paymentStatus = paymentStatus;
    }

    void setTicketFare(int ticketFare) {
        this.ticketFare = ticketFare;
    }

    int getAdultCount() {
        return adultCount;
    }

    int getChildCount() {
        return childCount;
    }

    static int getChildAgeLimit() {
        return childAgeLimit;
    }
}
