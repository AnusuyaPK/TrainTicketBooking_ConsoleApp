package com.ticketbookingsystem;

public class SecondSittingSeat extends Seat{
    public enum SeatType{
        AISLE, MIDDLE, WINDOW;
    }
    private SeatType seatType;
    SecondSittingSeat(SeatType seatType, int seatNumber, Quota quota){
        super(seatNumber,quota);
        this.seatType = seatType;
    }

    SeatType getSeatType() {
        return seatType;
    }
}
