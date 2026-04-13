package com.ticketbookingsystem;

public class SleeperSeat extends Seat{
    public enum SeatType{
        UB, LB, MB, SU, SL;
    }
    private SeatType seatType;
    SleeperSeat(SeatType seatType, int seatNumber, Quota quota) {
        super(seatNumber, quota);
        this.seatType = seatType;
    }

    SeatType getSeatType() {
        return seatType;
    }
}
