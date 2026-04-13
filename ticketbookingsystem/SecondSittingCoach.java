package com.ticketbookingsystem;

import java.util.ArrayList;

public class SecondSittingCoach extends Coach{

    private ArrayList<SecondSittingSeat> seats;
    private float totalAislePercent = 100.0f/3.0f;
    private float totalMiddlePercent = 100.0f/3.0f;
    SecondSittingCoach(String coachName, int noOfSeats, float generalPercent) {
        super(coachName, noOfSeats, CoachClass.SECONDSITTING, generalPercent);
        this.seats = new ArrayList<>();
        this.setSeatDetails();
    }
    private void setSeatDetails() {
        int seatNumber = 1;

        //Aisle Seat
        int totalAisleCount = Math.round (totalAislePercent * noOfSeats / 100);
        int generalCount = Math.round(generalPercent * totalAisleCount / 100);
        int tatkalCount = totalAisleCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SecondSittingSeat(SecondSittingSeat.SeatType.AISLE, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SecondSittingSeat(SecondSittingSeat.SeatType.AISLE, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

        //Middle Seat
        int totalMiddleCount = Math.round (totalMiddlePercent * noOfSeats / 100);
        generalCount = Math.round(generalPercent * totalMiddleCount / 100);
        tatkalCount = totalMiddleCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SecondSittingSeat(SecondSittingSeat.SeatType.MIDDLE, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SecondSittingSeat(SecondSittingSeat.SeatType.MIDDLE, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

        //Window seat
        int totalWindowCount = noOfSeats - (totalAisleCount + totalMiddleCount);
        generalCount = Math.round(generalPercent * totalWindowCount / 100);
        tatkalCount = totalWindowCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SecondSittingSeat(SecondSittingSeat.SeatType.WINDOW, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SecondSittingSeat(SecondSittingSeat.SeatType.WINDOW, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }
    }

    ArrayList<SecondSittingSeat> getSeats() {
        return seats;
    }

    float getTotalAislePercent() {
        return totalAislePercent;
    }

    float getTotalMiddlePercent() {
        return totalMiddlePercent;
    }
}
