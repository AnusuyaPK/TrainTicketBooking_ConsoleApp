package com.ticketbookingsystem;

import java.util.ArrayList;

public class FirstClassCoach extends Coach{

    private ArrayList<FirstClassSeat> seats;

    private float totalUBPercent = 50.0f;
    FirstClassCoach(String coachName, int noOfSeats, float generalPercent) {
        super(coachName, noOfSeats, CoachClass.FIRSTCLASS, generalPercent);
        this.seats = new ArrayList<>();
        this.setSeatDetails();
    }
    private void setSeatDetails() {
        int seatNumber = 1;

        //Upper Birth
        int totalUBCount = Math.round(totalUBPercent * noOfSeats / 100);
        int generalCount = Math.round(generalPercent * totalUBCount / 100);
        int tatkalCount = totalUBCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new FirstClassSeat(FirstClassSeat.SeatType.UB, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new FirstClassSeat(FirstClassSeat.SeatType.UB, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

        //Lower Birth
        int totalLBCount = noOfSeats - totalUBCount;
        generalCount = Math.round(generalPercent * totalLBCount / 100);
        tatkalCount = totalLBCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new FirstClassSeat(FirstClassSeat.SeatType.LB, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new FirstClassSeat(FirstClassSeat.SeatType.LB, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }
    }

    ArrayList<FirstClassSeat> getSeats() {
        return seats;
    }

    float getTotalUBPercent() {
        return totalUBPercent;
    }
}
