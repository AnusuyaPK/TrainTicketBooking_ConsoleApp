package com.ticketbookingsystem;

import java.time.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static java.time.temporal.TemporalAdjusters.previous;

public class UserSystem implements UserSystemInterface {
    static private ArrayList<UserAccount> userAccountsList = new ArrayList<>();
    static private ArrayList<Ticket> ticketsList = new ArrayList<>();
    public Validation createUserAccount(String emailID, String password, String name, String dateString, String phoneNumber, String address, Gender gender, String occupation){
        Validation validation = new Validation();

        validation.userEmailIDValidation(emailID);
        validation.checkEmailIDPresenceUserAccountCreation(emailID);
        validation.dateValidation(dateString);
        validation.mobileNumberValidation(phoneNumber);

        if(validation.getErrorList().isEmpty()){

            String[] dateComponents = dateString.split("/");
            LocalDate dateOfBirth = LocalDate.of(Integer.parseInt(dateComponents[2]), Integer.parseInt(dateComponents[1]), Integer.parseInt(dateComponents[0]) );
            int age = Period.between(dateOfBirth, LocalDate.now()).getYears();
            validation.accountCreationAgeValidation(age);

            if(validation.getErrorList().isEmpty()){
                UserAccount userAccount = new UserAccount(emailID, password, name, dateOfBirth, phoneNumber, address, age, gender, occupation);
                userAccountsList.add(userAccount);
            }
        }
        return validation;
    }
    public List<Object> login(String emailID, String password){
        List<Object> returnList = new ArrayList<>(); // 1. validation 2. account
        Validation validation = new Validation();
        returnList.add(null);returnList.add(null);
        returnList.set(0,validation);

        validation.userEmailIDValidation(emailID);
        if(validation.getErrorList().isEmpty()){
            validation.checkEmailIDPresenceUserLogin(emailID);
            if(validation.getErrorList().isEmpty()){
                for(UserAccount account: userAccountsList){
                    validation.passwordValidation(account, password);
                    if(Objects.equals(account.getEmailID(), emailID) && validation.getErrorList().isEmpty() ){
                        account.activateSession();

                        returnList.set(1,account);
                        return returnList;
                    }
                }
            }
        }
        return returnList;
    }
    public List<Object> bookTrain(UserAccount userAccount, Train train, Seat.Quota quota, Coach.CoachClass coachClass, Station fromStation,
                                  Station toStation, LocalDate dateOfBoarding, String passengerMobileNo){
        Validation validation = new Validation();
        validation.loginValidation(userAccount);
        List<Object> returnList = new ArrayList<>();
        returnList.add(null); returnList.add(null);
        returnList.set(0,validation);

        if(validation.getErrorList().isEmpty()){
            if(!checkAvailability(userAccount, train, coachClass, quota)){
                return returnList; // seats not available
            };
            LocalDate dateTrainStarts = dateOfBoarding.minusDays(train.getDay(fromStation));
            int minutesUntilDeparture = ( train.getDay(fromStation) * 24 * 60 ) +
                    ( train.getArrivalTime(fromStation).getHour() * 60 ) +
                    ( train.getArrivalTime(fromStation).getMinute() ) +
                    (train.getHaltInMinute(fromStation));
            int departureDay = (int) Math.floor( (double) (minutesUntilDeparture ) / (24*60) ) ;
            LocalDateTime scheduledDeparture = LocalDateTime.of(dateTrainStarts.plusDays(departureDay), train.getDepartureTime(fromStation));
            LocalDateTime scheduledArrival = LocalDateTime.of(dateTrainStarts.plusDays(train.getDay(toStation)), train.getArrivalTime(toStation));;
            int travelDistance = train.getDistance(toStation) - train.getDistance(fromStation);
            Ticket ticket = new Ticket(train, quota, coachClass, fromStation, toStation, dateOfBoarding, passengerMobileNo,
                    scheduledDeparture, scheduledArrival, travelDistance);
            ticketsList.add(ticket);
            returnList.set(1,ticket);
        }
        return returnList;
    }
    public List<Object> addPassenger(UserAccount userAccount, Ticket ticket, int passengerNumber, String name, int age, Gender gender){

        Validation validation = new Validation();
        validation.loginValidation(userAccount); // 1
        List<Object> returnList = new ArrayList<>();
        returnList.add(null); returnList.add(null);
        returnList.set(0,validation);

        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        validation.passengerCountValidation(userAccount, passengerNumber );
        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        //search for ticket availability provided the seat type, coach class, general, tatkal..
        PassengerDetails passengerDetails;
        if(ticket.getCoachClass() == Coach.CoachClass.FIRSTCLASS){
            for(FirstClassCoach coach: ticket.getTrain().getFirstClassCoaches()){
                for(FirstClassSeat seat: coach.getSeats()){
                    if(seat.getBookingStatus() == Seat.BookingStatus.AVAILABLE && seat.getQuota() == ticket.quota ){
                        seat.setBookingStatus(Seat.BookingStatus.BOOKED);
                        passengerDetails = new PassengerDetails(passengerNumber, name, age, gender, coach, seat, PassengerDetails.PNRStatus.CNF );
                        int newFare = getNewTicketFare(ticket);
                        ticket.setTicketFare(newFare);
                        returnList.set(1, ticket.addPassengerDetails(passengerDetails));
                        return returnList;
                    }
                }
            }
            if(wlBookedSeats(ticket.getTrain(), ticket.getCoachClass()) < ticket.getTrain().getFirstClassWLCount()){
                passengerDetails = new PassengerDetails(passengerNumber, name, age, gender, null, null, PassengerDetails.PNRStatus.WL );
                int newFare = getNewTicketFare(ticket);
                ticket.setTicketFare(newFare);
                if(!ticket.getTrain().getWlTicketsList().contains(ticket)){
                    ticket.getTrain().getWlTicketsList().add(ticket);
                }
                returnList.set(1, ticket.addPassengerDetails(passengerDetails));
                return returnList;
            }
            returnList.set(1,false);
            return returnList; // no seats
        }
        else if(ticket.getCoachClass() == Coach.CoachClass.SLEEPER){
            for(SleeperCoach coach: ticket.getTrain().getSleeperCoaches()){
                for(SleeperSeat seat: coach.getSeats()){
                    if(seat.getBookingStatus() == Seat.BookingStatus.AVAILABLE && seat.getQuota() == ticket.getQuota() ){
                        seat.setBookingStatus(Seat.BookingStatus.BOOKED);
                        passengerDetails = new PassengerDetails(passengerNumber, name, age, gender, coach, seat, PassengerDetails.PNRStatus.CNF );
                        int newFare = getNewTicketFare(ticket);
                        ticket.setTicketFare(newFare);
                        returnList.set(1, ticket.addPassengerDetails(passengerDetails));
                        return returnList;
                    }
                }
            }
            if(wlBookedSeats(ticket.getTrain(), ticket.getCoachClass()) < ticket.getTrain().getSleeperWLCount()){
                passengerDetails = new PassengerDetails(passengerNumber, name, age, gender, null, null, PassengerDetails.PNRStatus.WL );
                int newFare = getNewTicketFare(ticket);
                ticket.setTicketFare(newFare);
                if(!ticket.getTrain().getWlTicketsList().contains(ticket)){
                    ticket.getTrain().getWlTicketsList().add(ticket);
                }
                returnList.set(1, ticket.addPassengerDetails(passengerDetails));
                return returnList;
            }
            returnList.set(1,false);
            return returnList;
        }
        else{
            for(SecondSittingCoach coach: ticket.getTrain().getSecondSittingCoaches()){
                for(SecondSittingSeat seat: coach.getSeats()){
                    if(seat.getBookingStatus() == Seat.BookingStatus.AVAILABLE && seat.getQuota() == ticket.getQuota() ){
                        seat.setBookingStatus(Seat.BookingStatus.BOOKED);
                        passengerDetails = new PassengerDetails(passengerNumber, name, age, gender, coach, seat, PassengerDetails.PNRStatus.CNF );
                        int newFare = getNewTicketFare(ticket);
                        ticket.setTicketFare(newFare);
                        returnList.set(1, ticket.addPassengerDetails(passengerDetails));
                        return returnList;
                    }
                }
            }
            if(wlBookedSeats(ticket.getTrain(), ticket.getCoachClass()) < ticket.getTrain().getSecondSittingWLCount()){
                passengerDetails = new PassengerDetails(passengerNumber, name, age, gender, null, null, PassengerDetails.PNRStatus.WL );
                int newFare = getNewTicketFare(ticket);
                ticket.setTicketFare(newFare);
                if(!ticket.getTrain().getWlTicketsList().contains(ticket)){
                    ticket.getTrain().getWlTicketsList().add(ticket);
                }
                returnList.set(1, ticket.addPassengerDetails(passengerDetails));
                return returnList;
            }
            returnList.set(1,false);
            return returnList;
        }
    }
    public Validation payTicket(UserAccount userAccount, Ticket ticket, int money){
        Validation validation = new Validation();
        validation.loginValidation(userAccount);
        validation.fareValidation(money, ticket);

        if(validation.getErrorList().isEmpty()){
            ticket.setPaymentStatus(Ticket.PaymentStatus.PAID);
        }
        return validation;
    }
    public List<Object> cancelTicket(UserAccount userAccount, Ticket ticket, int passengerNumber){
        Validation validation = new Validation();
        validation.loginValidation(userAccount); // logged in?
        List<Object> returnList = new ArrayList<>();
        returnList.add(null); returnList.add(null);
        returnList.set(0,validation);
        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        validation.passengerPresenceValidation(ticket, passengerNumber); // passenger present?
        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }

        // search for that passenger in the given ticket
        int bookedCount = 0;
        for(PassengerDetails passengerDetails: ticket.getPassengerList()){
            if(passengerDetails.getPassengerNumber() == passengerNumber){
                validation.cancellationValidation(passengerDetails);// already cancelled
                if(!validation.getErrorList().isEmpty()){
                    return returnList;
                }
            }
            if(!(passengerDetails.getPnrStatus() == PassengerDetails.PNRStatus.CAN)){
                bookedCount+=1;
            }
        }
        int fareToReturn = 0;
        if(bookedCount != 0){
            fareToReturn = ticket.getTicketFare()/(bookedCount);
            for(PassengerDetails passengerDetails: ticket.getPassengerList()){
                if(passengerDetails.getPassengerNumber() == passengerNumber){
                    //already cancelled ticket
                    validation.cancellationValidation(passengerDetails);// already cancelled
                    if(!validation.getErrorList().isEmpty()){
                        return returnList;
                    }

                    //already booked ticked
                    if(passengerDetails.getPnrStatus() == PassengerDetails.PNRStatus.CNF){
                        passengerDetails.setPnrStatus(PassengerDetails.PNRStatus.CAN);

                        Seat seatMadeAvailable = passengerDetails.getSeat();
                        Coach coach = passengerDetails.getCoach();
                        seatMadeAvailable.setBookingStatus(Seat.BookingStatus.AVAILABLE);

                        //allowing the earliest wl to book this seat
                        if(ticket.getTrain().getWlTicketsList().size() != 0){
                            //wllist - 1. general tickets, 2. tatkal tickets
                            for(Ticket wlTicket: ticket.getTrain().getWlTicketsList()){
                                //cancelled seat van be given to same class, same quota wl
                                if(wlTicket.getCoachClass() == ticket.getCoachClass() && wlTicket.getQuota() == ticket.getQuota()) {
                                    for (PassengerDetails passengerDetails1 : wlTicket.getPassengerList()) {
                                        if (passengerDetails1.getPnrStatus() == PassengerDetails.PNRStatus.WL) {
                                            passengerDetails1.setPnrStatus(PassengerDetails.PNRStatus.CNF);
                                            seatMadeAvailable.setBookingStatus(Seat.BookingStatus.BOOKED);
                                            passengerDetails1.setSeat(seatMadeAvailable);
                                            passengerDetails1.setCoach(coach);
                                            break;
                                        }
                                    }
                                    int wlCount = 0;
                                    for (PassengerDetails passengerDetails1 : wlTicket.getPassengerList()) {
                                        if (passengerDetails1.getPnrStatus() == PassengerDetails.PNRStatus.WL) {
                                            wlCount += 1;
                                        }
                                    }
                                    if (wlCount == 0) {
                                        ticket.getTrain().getWlTicketsList().remove(0);
                                    }
                                    break;}}}}
                    //cancelling wl ticket
                    if(passengerDetails.getPnrStatus() == PassengerDetails.PNRStatus.WL){
                        passengerDetails.setPnrStatus(PassengerDetails.PNRStatus.CAN);
                        //removing the wl list ticket from wl list
                        if(ticket.getTrain().getWlTicketsList().size() != 0){
                            for(Ticket wlTicket: ticket.getTrain().getWlTicketsList()){
                                if(wlTicket == ticket){
                                    int wlCount = 0;
                                    for (PassengerDetails passengerDetails1 : wlTicket.getPassengerList()) {
                                        if (passengerDetails1.getPnrStatus() == PassengerDetails.PNRStatus.WL) {
                                            wlCount += 1;
                                        }
                                    }
                                    if (wlCount == 0) {
                                        ticket.getTrain().getWlTicketsList().remove(0);
                                    }
                                    break;
                                }}}}
                    break;}}
        }

        ticket.setTicketFare(ticket.ticketFare - fareToReturn);
        returnList.set(1, fareToReturn);

        return returnList;

    }

    public List<Object> checkRunningStatus(UserAccount userAccount, Train train){
        Validation validation = new Validation();
        validation.loginValidation(userAccount);// 1
        List<Object> returnList = new ArrayList<>();
        returnList.add(null);returnList.add(null);
        returnList.set(0,validation);
        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        LocalDateTime interestedDateTime = LocalDateTime.now();
        ArrayList<TimeTableRecord> trainTimeTable = getTrainTimeTable(userAccount, train);
        RunningStatus runningStatus;
        //finding the nearest start date of the train
        for(int i = 0; i < 7; i++){
            LocalDateTime startDateTime = interestedDateTime.minusDays(i);
            boolean startDayFlag = false;

            for(DayOfWeek startDay : getServiceDays(userAccount, train)){
                if(startDateTime.getDayOfWeek() == startDay){
                    //found start day
                    //2 cases before start time , after start time
                    //1 after start time
                    if(startDateTime.toLocalTime().compareTo( getArrival(userAccount, trainTimeTable.get(0))) >= 0 ){
                        //look at day 0 that time
                        LocalDate startDate = startDateTime.toLocalDate();
                        LocalDateTime prevDeparture;
                        for(int index = 0; index < trainTimeTable.size(); index++){
                            TimeTableRecord record = getTrainTimeTable(userAccount, train).get(index);
                            LocalDateTime arrivalDateTime = LocalDateTime.of(startDate.plusDays(getDay(userAccount, record)), getArrival(userAccount, record));
                            LocalDateTime departureDateTime = LocalDateTime.of(startDate.plusDays(getDay(userAccount, record)), getDeparture(userAccount, record));
                            if(interestedDateTime.compareTo(arrivalDateTime) == 0){
                                runningStatus = RunningStatus.ARRIVED_STATION;
                                runningStatus.setToStation(getStation(userAccount, record));
                                returnList.set(1,runningStatus);
                                return returnList;
                            }
                            if(interestedDateTime.compareTo(departureDateTime) == 0){
                                runningStatus = RunningStatus.DEPARTED_FROM_STATION;
                                runningStatus.setFromStation(getStation(userAccount, record));
                                returnList.set(1,runningStatus);
                                return returnList;
                            }
                            if(interestedDateTime.compareTo(arrivalDateTime) > 0 && interestedDateTime.compareTo(departureDateTime) < 0){
                                runningStatus = RunningStatus.HALT_AT_STATION;
                                runningStatus.setHaltAtStation(getStation(userAccount, record));
                                returnList.set(1,runningStatus);
                                return returnList;
                            }
                            if(index > 0){
                                TimeTableRecord prevrecored = trainTimeTable.get(index-1);
                                prevDeparture = LocalDateTime.of(startDate.plusDays( getDay(userAccount, prevrecored)), getDeparture(userAccount, prevrecored));
                                if(interestedDateTime.compareTo(prevDeparture) > 0 && interestedDateTime.compareTo(arrivalDateTime) < 0){
                                    runningStatus = RunningStatus.BETWEEN_TWO_STATIONS;
                                    runningStatus.setFromStation(getStation(userAccount, trainTimeTable.get(index-1)));
                                    runningStatus.setToStation(getStation(userAccount, record));
                                    returnList.set(1,runningStatus);
                                    return returnList;
                                }
                            }
                        }
                    }
                    //2 before start time
                    else{
                        //find any trains end on that day
                        int endDay = getDay(userAccount, trainTimeTable.get( trainTimeTable.size()-1));
                        for(DayOfWeek startDay1: getServiceDays(userAccount, train)){
                            //new start of the train that ends on that day
                            if(startDay1.plus(endDay) == startDay){
                                LocalDateTime newStartDateTime = startDateTime.with(previous(startDay1));
                                LocalDate newStartDate = newStartDateTime.toLocalDate();
                                LocalDateTime prevDeparture;
                                for(int index = 0; index < trainTimeTable.size(); index++){
                                    TimeTableRecord record = getTrainTimeTable(userAccount, train).get(index);
                                    if(getDay(userAccount, record) == endDay){
                                        LocalDateTime arrivalDateTime = LocalDateTime.of(newStartDate.plusDays(getDay(userAccount, record)), getArrival(userAccount, record));
                                        LocalDateTime departureDateTime = LocalDateTime.of(newStartDate.plusDays(getDay(userAccount, record)), getDeparture(userAccount, record));
                                        if(interestedDateTime.compareTo(arrivalDateTime) == 0){
                                            runningStatus = RunningStatus.ARRIVED_STATION;
                                            runningStatus.setToStation(getStation(userAccount, record));
                                            returnList.set(1,runningStatus);
                                            return returnList;
                                        }
                                        if(interestedDateTime.compareTo(departureDateTime) == 0){
                                            runningStatus = RunningStatus.DEPARTED_FROM_STATION;
                                            runningStatus.setFromStation(getStation(userAccount, record));
                                            returnList.set(1,runningStatus);
                                            return returnList;
                                        }
                                        if(interestedDateTime.compareTo(arrivalDateTime) > 0 && interestedDateTime.compareTo(departureDateTime) < 0){
                                            runningStatus = RunningStatus.HALT_AT_STATION;
                                            runningStatus.setHaltAtStation(getStation(userAccount, record));
                                            returnList.set(1,runningStatus);
                                            return returnList;
                                        }
                                        if(index > 0){
                                            TimeTableRecord prevrecored = trainTimeTable.get(index-1);
                                            prevDeparture = LocalDateTime.of(newStartDate.plusDays( getDay(userAccount, prevrecored)), getDeparture(userAccount, prevrecored));
                                            if(interestedDateTime.compareTo(prevDeparture) > 0 && interestedDateTime.compareTo(arrivalDateTime) < 0){
                                                runningStatus = RunningStatus.BETWEEN_TWO_STATIONS;
                                                runningStatus.setFromStation(getStation(userAccount, trainTimeTable.get(index-1)));
                                                runningStatus.setToStation(getStation(userAccount, record));
                                                returnList.set(1,runningStatus);
                                                return returnList;
                                            }
                                        }
                                    }

                                }

                            }
                        }
                    }
                    startDayFlag = true;
                    break;
                }
            }
            if(startDayFlag){
                break;
            }
        }
        runningStatus = RunningStatus.NOT_STARTED;
        returnList.set(1,runningStatus);
        return returnList;
    }
    public boolean logout(Account userAccount){
        if(!userAccount.isSessionActive()){
            return false;
        }
        userAccount.closeSession();
        return true;
    }

    public List<Object> getTicket(UserAccount userAccount, int pnrNumber){

        Validation validation = new Validation();
        validation.loginValidation(userAccount);// 1
        List<Object> returnList = new ArrayList<>();
        returnList.add(null);returnList.add(null);
        returnList.set(0,validation);
        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        for(Ticket ticket: ticketsList){
            if(ticket.getPnrNumber() == pnrNumber){
                returnList.set(1,ticket);
                return returnList;
            }
        }
        return returnList; // no ticket
    }
    public List<Object> searchTrain(UserAccount userAccount, Station fromStation, Station toStation, String travelDateString ){

        Validation validation = new Validation();
        validation.loginValidation(userAccount); // 1
        List<Object> returnList = new ArrayList<>();
        returnList.add(null); returnList.add(null);
        returnList.set(0,validation);

        if(validation.getErrorList().isEmpty()){
            validation.dateValidation(travelDateString); // 2

            if(validation.getErrorList().isEmpty()){
                String[] dateComponents = travelDateString.split("/");
                LocalDate travelDate = LocalDate.of(Integer.parseInt(dateComponents[2]), Integer.parseInt(dateComponents[1]), Integer.parseInt(dateComponents[0]) );
                validation.dateInFutureValidation(travelDate); // 3

                boolean fromStationPresence = false;
                boolean toStationPresence = false;
                ArrayList<Train> listOfTrains = new ArrayList<>();

                for(Train train: AdminSystem.trainsList){
                    for(TimeTableRecord record: AdminSystem.trainToTimeTableMap.get(train)){
                        if(record.getStation() == fromStation){
                            fromStationPresence = checkTrainOnDate(train, travelDate, record.getDay());
                        }
                        if(record.getStation() == toStation){
                            toStationPresence = true;
                        }
                    }
                    if(fromStationPresence && toStationPresence && (train.getDistance(fromStation) < train.getDistance(toStation) )  ){
                        listOfTrains.add(train);
                    }
                    fromStationPresence = false;
                    toStationPresence = false;
                }
                returnList.set(1,listOfTrains);
                return returnList;
            }
        }
        return returnList;
    }
    private boolean checkTrainOnDate(Train train, LocalDate travelDate, int sumDayReachingStation){
        int indexOfDayOfTravel = travelDate.getDayOfWeek().getValue() - 1;
        for (DayOfWeek dayTrainStarts : train.getServiceDays()){
            int indexOfDayTrainStarts = dayTrainStarts.getValue() - 1;
            int indexOfDayReachingStation = (indexOfDayTrainStarts + sumDayReachingStation)%7;
            if(indexOfDayReachingStation == indexOfDayOfTravel){
                return true;
            }
        }
        return false;
    }
    private int wlBookedSeats(Train train, Coach.CoachClass coachClass){
        int bookedSeats = 0;
        for(Ticket ticket: train.getWlTicketsList()){
            if(ticket.getCoachClass() == coachClass) {
                for (PassengerDetails passengerDetails : ticket.getPassengerList()) {
                    if (passengerDetails.getPnrStatus() == PassengerDetails.PNRStatus.WL) {
                        bookedSeats += 1;
                    }
                }
            }
        }
        return bookedSeats;
    }
    private boolean checkAvailability(UserAccount userAccount, Train train, Coach.CoachClass coachClass, Seat.Quota quota){

        //search for ticket availability provided the seat type, coach class, general, tatkal..
        if(coachClass == Coach.CoachClass.FIRSTCLASS){
            for(FirstClassCoach coach: train.getFirstClassCoaches()){
                for(FirstClassSeat seat: coach.getSeats()){
                    if(seat.getBookingStatus() == Seat.BookingStatus.AVAILABLE && seat.getQuota() == quota ){
                        return true;
                    }
                }
            }
            if(wlBookedSeats(train, coachClass) < train.getFirstClassWLCount()){
                return true;
            }
            return false;
        }
        else if(coachClass == Coach.CoachClass.SLEEPER){
            for(SleeperCoach coach: train.getSleeperCoaches()){
                for(SleeperSeat seat: coach.getSeats()){
                    if(seat.getBookingStatus() == Seat.BookingStatus.AVAILABLE && seat.getQuota() == quota ){
                        return true;
                    }
                }
            }
            if(wlBookedSeats(train, coachClass) < train.getSleeperWLCount()){
                return true;
            }
            return false;
        }
        else {
            for(SecondSittingCoach coach: train.getSecondSittingCoaches()){
                for(SecondSittingSeat seat: coach.getSeats()){
                    if(seat.getBookingStatus() == Seat.BookingStatus.AVAILABLE && seat.getQuota() == quota ){
                        return true;
                    }
                }
            }
            if(wlBookedSeats(train, coachClass) < train.getSecondSittingWLCount()){
                return true;
            }
            return false;
        }
    }
    private int getNewTicketFare(Ticket ticket){
        int farePerKm;
        if(ticket.getCoachClass() == Coach.CoachClass.FIRSTCLASS){
            farePerKm = ticket.getTrain().getFarePerKmFirstClass();
        }
        else if(ticket.getCoachClass() == Coach.CoachClass.SLEEPER){
            farePerKm = ticket.getTrain().getFarePerKmSleeper();
        }
        else{
            farePerKm = ticket.getTrain().getFarePerKmSecondSitting();
        }
        int newFare;
        if(ticket.getQuota() == Seat.Quota.GENERAL){
            newFare = ticket.getTicketFare() + (farePerKm * ticket.getTravelDistance());
        }
        else{
            int generalTicketFare = farePerKm * ticket.getTravelDistance();
            int extraFare = (int) Math.ceil( (float) (ticket.getTrain().getTatkalPercent() * generalTicketFare)/ 100.0f);
            newFare = ticket.getTicketFare() + (generalTicketFare + extraFare);
        }
        return newFare;
    }
    public boolean checkEmailIDPresence(String emailID){
    for(UserAccount account: userAccountsList){
        if(Objects.equals(account.getEmailID(), emailID)){
            return true;
        }
    }
    return false;
    }
    //get values:
    //account
    public String getPhoneNumber(UserAccount userAccount) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return userAccount.getPhoneNumber();
    }
    //coach and seat
    public String getCoachName(UserAccount userAccount, Coach coach) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return coach.getCoachName();
    }
    public FirstClassSeat.SeatType getSeatType(UserAccount userAccount, FirstClassSeat firstClassSeat) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return firstClassSeat.getSeatType();
    }
    public SecondSittingSeat.SeatType getSeatType(UserAccount userAccount, SecondSittingSeat secondSittingSeat) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return secondSittingSeat.getSeatType();
    }
    public SleeperSeat.SeatType getSeatType(UserAccount userAccount, SleeperSeat sleeperSeat) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return sleeperSeat.getSeatType();
    }

    public int getSeatNumber(UserAccount userAccount, Seat seat) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return seat.getSeatNumber();
    }

    //passenger details
    public String getName(UserAccount userAccount, PassengerDetails passengerDetails) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return passengerDetails.getName();
    }

    public int getAge(UserAccount userAccount, PassengerDetails passengerDetails) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return passengerDetails.getAge();
    }

    public Gender getGender(UserAccount userAccount, PassengerDetails passengerDetails) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return passengerDetails.getGender();
    }

    public Coach getCoach(UserAccount userAccount, PassengerDetails passengerDetails) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return passengerDetails.getCoach();
    }

    public Seat getSeat(UserAccount userAccount, PassengerDetails passengerDetails) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return passengerDetails.getSeat();
    }

    public PassengerDetails.PNRStatus getPnrStatus(UserAccount userAccount, PassengerDetails passengerDetails) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return passengerDetails.getPnrStatus();
    }

    public int getPassengerNumber(UserAccount userAccount, PassengerDetails passengerDetails) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return passengerDetails.getPassengerNumber();
    }

    //ticket
    public int getMaxPassengerCount(UserAccount userAccount) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return Ticket.getMaxPassengerCount();
    }

    public long getPnrNumber(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return ticket.getPnrNumber();
    }

    public Train getTrain(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getTrain();
    }

    public Seat.Quota getQuota(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getQuota();
    }

    public LocalDateTime getDateTimeOfBooking(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getDateTimeOfBooking();
    }

    public Coach.CoachClass getCoachClass(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getCoachClass();
    }

    public Station getFromStation(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getFromStation();
    }

    public Station getToStation(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getToStation();
    }

    public LocalDate getDateOfBoarding(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getDateOfBoarding();
    }

    public LocalDateTime getScheduledDeparture(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getScheduledDeparture();
    }

    public LocalDateTime getScheduledArrival(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getScheduledArrival();
    }

    public String getPassengerMobileNo(UserAccount userAccount,Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getPassengerMobileNo();
    }

    public int getTravelDistance(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return ticket.getTravelDistance();
    }

    public ArrayList<PassengerDetails> getPassengerList(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return ticket.getPassengerList();
    }

    public int getTicketFare(UserAccount userAccount, Ticket ticket) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return ticket.getTicketFare();
    }
    //time table record
    public Station getStation(UserAccount userAccount, TimeTableRecord timeTableRecord) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return timeTableRecord.getStation();
    }

    public LocalTime getArrival(UserAccount userAccount, TimeTableRecord timeTableRecord) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return timeTableRecord.getArrival();
    }

    public LocalTime getDeparture(UserAccount userAccount, TimeTableRecord timeTableRecord) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return timeTableRecord.getDeparture();
    }


    public int getDay(UserAccount userAccount, TimeTableRecord timeTableRecord) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return timeTableRecord.getDay();
    }

    //train
    public String getTrainName(UserAccount userAccount, Train train) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return train.getTrainName();
    }

    public int getTrainNumber(UserAccount userAccount, Train train) {
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return train.getTrainNumber();
    }

    public ArrayList<DayOfWeek> getServiceDays(UserAccount userAccount, Train train) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return train.getServiceDays();
    }


    public ArrayList<TimeTableRecord> getTrainTimeTable(UserAccount userAccount, Train train) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return train.getTrainTimeTable();
    }

    public LocalTime getDepartureTime(UserAccount userAccount, Train train, Station station){
        if(!userAccount.isSessionActive()){
            return null;
        }
        return train.getDepartureTime(station);
    }
    public LocalTime getArrivalTime(UserAccount userAccount, Train train, Station station){
        if(!userAccount.isSessionActive()){
            return null;
        }
        return train.getArrivalTime(station);
    }
    public int getDay(UserAccount userAccount, Train train, Station station){
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return train.getDay(station);
    }
    public int getHaltInMinute(UserAccount userAccount, Train train, Station station){
        if(!userAccount.isSessionActive()){
            return -1;
        }
        return train.getHaltInMinute(station);
    }
//    station
    public String getStationName(UserAccount userAccount, Station station) {
        if(!userAccount.isSessionActive()){
            return null;
        }
        return station.getStationName();
    }
    public ArrayList<Validation.Error> getErrorList(Validation validation){
        return validation.getErrorList();
    }



}
