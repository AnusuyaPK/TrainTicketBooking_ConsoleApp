package com.ticketbookingsystem;

public class FirstClassSeat extends Seat{
    public enum SeatType{
        UB, LB;
    }
    private SeatType seatType;
    FirstClassSeat(SeatType seatType, int seatNumber, Quota quota){
        super(seatNumber, quota);
        this.seatType = seatType;
    }

    SeatType getSeatType() {
        return seatType;
    }
}
