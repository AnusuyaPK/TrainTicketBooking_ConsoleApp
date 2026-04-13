package com.ticketbookingsystem;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public interface UserSystemInterface extends SystemInterface{
    Validation createUserAccount(String emailID, String password, String name, String dateString, String phoneNumber, String address, Gender gender, String occupation);
    List<Object> searchTrain(UserAccount userAccount, Station fromStation, Station toStation, String travelDateString );
    List<Object> bookTrain(UserAccount userAccount, Train train, Seat.Quota quota, Coach.CoachClass coachClass, Station fromStation,
                                  Station toStation, LocalDate dateOfBoarding, String passengerMobileNo);
    List<Object> addPassenger(UserAccount userAccount, Ticket ticket, int passengerNumber, String name, int age, Gender gender);
    Validation payTicket(UserAccount userAccount, Ticket ticket, int money);
    List<Object> cancelTicket(UserAccount userAccount, Ticket ticket, int passengerNumber);
    List<Object> getTicket(UserAccount userAccount, int pnrNumber);
    List<Object> checkRunningStatus(UserAccount userAccount, Train train);

    String getPhoneNumber(UserAccount userAccount);
    String getCoachName(UserAccount userAccount, Coach coach);
    FirstClassSeat.SeatType getSeatType(UserAccount userAccount, FirstClassSeat firstClassSeat);
    SecondSittingSeat.SeatType getSeatType(UserAccount userAccount, SecondSittingSeat secondSittingSeat);
    SleeperSeat.SeatType getSeatType(UserAccount userAccount, SleeperSeat sleeperSeat);
    int getSeatNumber(UserAccount userAccount, Seat seat);
    String getName(UserAccount userAccount, PassengerDetails passengerDetails);
    int getAge(UserAccount userAccount, PassengerDetails passengerDetails);
    Gender getGender(UserAccount userAccount, PassengerDetails passengerDetails);
    Coach getCoach(UserAccount userAccount, PassengerDetails passengerDetails) ;
    Seat getSeat(UserAccount userAccount, PassengerDetails passengerDetails);
    PassengerDetails.PNRStatus getPnrStatus(UserAccount userAccount, PassengerDetails passengerDetails);
    int getPassengerNumber(UserAccount userAccount, PassengerDetails passengerDetails) ;
    int getMaxPassengerCount(UserAccount userAccount);
    long getPnrNumber(UserAccount userAccount, Ticket ticket);
    Train getTrain(UserAccount userAccount, Ticket ticket);
    Seat.Quota getQuota(UserAccount userAccount, Ticket ticket);
    LocalDateTime getDateTimeOfBooking(UserAccount userAccount, Ticket ticket);
    Coach.CoachClass getCoachClass(UserAccount userAccount, Ticket ticket);
    Station getFromStation(UserAccount userAccount, Ticket ticket);
    Station getToStation(UserAccount userAccount, Ticket ticket);
    LocalDate getDateOfBoarding(UserAccount userAccount, Ticket ticket);
    LocalDateTime getScheduledDeparture(UserAccount userAccount, Ticket ticket);
    LocalDateTime getScheduledArrival(UserAccount userAccount, Ticket ticket);
    String getPassengerMobileNo(UserAccount userAccount,Ticket ticket);
    int getTravelDistance(UserAccount userAccount, Ticket ticket);
    ArrayList<PassengerDetails> getPassengerList(UserAccount userAccount, Ticket ticket);
    int getTicketFare(UserAccount userAccount, Ticket ticket);
    Station getStation(UserAccount userAccount, TimeTableRecord timeTableRecord);
    LocalTime getArrival(UserAccount userAccount, TimeTableRecord timeTableRecord);
    LocalTime getDeparture(UserAccount userAccount, TimeTableRecord timeTableRecord);
    int getDay(UserAccount userAccount, TimeTableRecord timeTableRecord);
    String getTrainName(UserAccount userAccount, Train train);
    int getTrainNumber(UserAccount userAccount, Train train);
    ArrayList<DayOfWeek> getServiceDays(UserAccount userAccount, Train train);
    ArrayList<TimeTableRecord> getTrainTimeTable(UserAccount userAccount, Train train);
    LocalTime getDepartureTime(UserAccount userAccount, Train train, Station station);
    LocalTime getArrivalTime(UserAccount userAccount, Train train, Station station);
    int getDay(UserAccount userAccount, Train train, Station station);
    int getHaltInMinute(UserAccount userAccount, Train train, Station station);
    String getStationName(UserAccount userAccount, Station station);
    ArrayList<Validation.Error> getErrorList(Validation validation);

}
