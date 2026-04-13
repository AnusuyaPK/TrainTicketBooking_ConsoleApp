package com.ticketbookingsystem;

public class Seat {
    public enum BookingStatus{
        BOOKED, AVAILABLE;
    }
    public enum Quota {
        GENERAL, TATKAL;
    }
    private BookingStatus bookingStatus;
    private int seatNumber;
    private Quota quota;
    Seat(int seatNumber, Quota quota){
        this.bookingStatus = BookingStatus.AVAILABLE;
        this.seatNumber = seatNumber;
        this.quota = quota;
    }
    void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    int getSeatNumber() {
        return seatNumber;
    }

    Quota getQuota() {
        return quota;
    }
}
