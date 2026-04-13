package com.ticketbookingsystem;

import java.util.ArrayList;

public class SleeperCoach extends Coach{

    private ArrayList<SleeperSeat> seats;
    private float totalUBPercent = 25.0f;
    private float totalLBPercent = 25.0f;
    private float totalMBPercent = 25.0f;
    private float totalSUPercent = 12.5f;
    SleeperCoach(String coachName, int noOfSeats, float generalPercent) {
        super(coachName, noOfSeats, CoachClass.SLEEPER, generalPercent);
        this.seats = new ArrayList<>();
        this.setSeatDetails();
    }
    private void setSeatDetails() {
        int seatNumber = 1;

        //Upper Birth
        int totalUBCount = Math.round (totalUBPercent*noOfSeats/100);
        int generalCount = Math.round(generalPercent * totalUBCount / 100);
        int tatkalCount = totalUBCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.UB, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.UB, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

        //Lower Birth
        int totalLBCount = Math.round (totalLBPercent*noOfSeats/100);
        generalCount = Math.round(generalPercent * totalLBCount / 100);
        tatkalCount = totalLBCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.LB, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.LB, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

        //Middle Birth
        int totalMBCount = Math.round (totalMBPercent*noOfSeats/100);
        generalCount = Math.round(generalPercent * totalMBCount / 100);
        tatkalCount = totalMBCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.MB, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.MB, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

        //Side Upper
        int totalSUCount = Math.round (totalSUPercent*noOfSeats/100);
        generalCount = Math.round(generalPercent * totalSUCount / 100);
        tatkalCount = totalSUCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.SU, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.SU, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

        //Side Lower
        int totalSLCount = noOfSeats - (totalUBCount + totalMBCount + totalLBCount + totalSUCount);
        generalCount = Math.round(generalPercent * totalSLCount / 100);
        tatkalCount = totalSLCount - generalCount;
        for (int count = 1; count <= generalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.SL, seatNumber, Seat.Quota.GENERAL));
            seatNumber++;
        }
        for (int count = 1; count <= tatkalCount; count++) {
            seats.add(new SleeperSeat(SleeperSeat.SeatType.SL, seatNumber, Seat.Quota.TATKAL));
            seatNumber++;
        }

    }

    ArrayList<SleeperSeat> getSeats() {
        return seats;
    }

    float getTotalUBPercent() {
        return totalUBPercent;
    }

    float getTotalLBPercent() {
        return totalLBPercent;
    }

    float getTotalMBPercent() {
        return totalMBPercent;
    }

    float getTotalSUPercent() {
        return totalSUPercent;
    }
}
