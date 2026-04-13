package com.ticketbookingsystem;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;

public class Validation {
    public enum Error{
        INVALID_EMAIL_ID,
        EMAIL_ID_ALREADY_REGISTERED,
        INVALID_PHONE_NUMBER,
        INVALID_DATE,
        INVALID_AGE,
        EMAIL_ID_NOT_REGISTERED,
        INVALID_PASSWORD,
        NOT_LOGGED_IN,
        DATE_OF_TRAVEL_IN_PAST,
        PASSENGER_COUNT_EXCEEDED_MAXIMUM_PASSENGER_COUNT,
        INVALID_AMOUNT,
        INVALID_PASSENGER_NUMBER,
        TICKET_CANCELLED_ALREADY,
        STATION_CODE_ALREADY_USED,
        DUPLICATE_SERVICE_DAYS_PRESENT,
        STATION_ALREADY_PRESENT,
        INVALID_DISTANCE,
        PREVIOUS_STATION_NOT_PRESENT,
        INVALID_DISTANCE_TO_NEXT_STATION,
        EMPTY_TRAIN_TIMETABLE,
        STATION_NOT_PRESENT,
        STATION_NOT_IN_MIDDLE,
        SINGLE_RECORD_PRESENT_IN_TIMETABLE;
    }

    private ArrayList<Error> errorList;
    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    Validation(){
        this.errorList = new ArrayList<>();
    }
    //account creation
    void userEmailIDValidation(String emailID){
        String pattern = "^[a-zA-Z0-9]+@([a-zA-Z0-9]+.)(com)$"; //xyz@zohocorp.com
        if(!emailID.matches(pattern)){
            this.errorList.add(Error.INVALID_EMAIL_ID);
        }
    }
    void adminEmailIDValidation(String emailID){
        String pattern = "^[a-zA-Z0-9]+@((irctc)+.)(com)$"; //xyz@irctc.com
        if(!emailID.matches(pattern)){
            this.errorList.add(Error.INVALID_EMAIL_ID);
        }
    }
    void checkEmailIDPresenceUserLogin(String emailID){ // login - shd present
        UserSystem userSystem = new UserSystem();
        if(!userSystem.checkEmailIDPresence(emailID)){
            this.errorList.add(Error.EMAIL_ID_NOT_REGISTERED);
        }
    }
    void checkEmailIDPresenceAdminLogin(String emailID){
        AdminSystem adminSystem = new AdminSystem();
        if(!adminSystem.checkEmailIDPresence(emailID)){
            this.errorList.add(Error.EMAIL_ID_NOT_REGISTERED);
        }
    }
    void checkEmailIDPresenceUserAccountCreation(String emailID){ // acc creation - shd not be present
        UserSystem userSystem = new UserSystem();
        if(userSystem.checkEmailIDPresence(emailID)){
            this.errorList.add(Error.EMAIL_ID_ALREADY_REGISTERED);
        }
    }
    void checkEmailIDPresenceAdminAccountCreation(String emailID){
        AdminSystem adminSystem = new AdminSystem();
        if(adminSystem.checkEmailIDPresence(emailID)){
            this.errorList.add(Error.EMAIL_ID_ALREADY_REGISTERED);
        }
    }
    boolean checkDate(String date) {
        String pattern = "(0?[1-9]|[12][0-9]|3[01])\\/(0?[1-9]|1[0-2])\\/([0-9]{4})";
        return date.matches(pattern);
    }
     void dateValidation(String date){
        if (checkDate(date)) {
            dateFormat.setLenient(false);//see
            try {
                Date dateVar =  dateFormat.parse(date);
            } catch (Exception e) {
                this.errorList.add(Error.INVALID_DATE);
            }
        }
        else{
            this.errorList.add(Error.INVALID_DATE);
        }
    }
    void mobileNumberValidation(String mobileNumber){
        String pattern = "^[0-9]{10}$";
        if(!mobileNumber.matches(pattern)){
            this.errorList.add(Error.INVALID_PHONE_NUMBER);
        }

    }
    void accountCreationAgeValidation(int age){
        if(age < Account.getAgeLimitAccountCreation()) {
            this.errorList.add(Error.INVALID_AGE);
        }
    }
    //login
    void passwordValidation(Account account, String password){
        if(!account.checkPassword(password)){
            this.errorList.add(Error.INVALID_PASSWORD);
        }
    }
    //user functions
    //logged in ?
    void loginValidation(Account account){
        if(!account.isSessionActive()){
            this.errorList.add(Error.NOT_LOGGED_IN);
        }
    }
    //date in future
    void dateInFutureValidation(LocalDate dateOfTravel){
        if(!dateOfTravel.isAfter(LocalDate.now())) {
            this.errorList.add(Error.DATE_OF_TRAVEL_IN_PAST);
        }
    }
    //book train
    //passenger count
    void passengerCountValidation( UserAccount userAccount, int passengerCount){
        UserSystem userSystem = new UserSystem();
        if(passengerCount > userSystem.getMaxPassengerCount(userAccount)){
            this.errorList.add(Error.PASSENGER_COUNT_EXCEEDED_MAXIMUM_PASSENGER_COUNT);
        }
    }
    //fare
    void fareValidation(int fare, Ticket ticket){
        if(fare != ticket.getTicketFare()){
            this.errorList.add(Error.INVALID_AMOUNT);
        }
    }
    //cancel details
    //already cancelled
    void cancellationValidation(PassengerDetails passengerDetails){//if cancelled already
        if(passengerDetails.getPnrStatus() == PassengerDetails.PNRStatus.CAN){
            this.errorList.add(Error.TICKET_CANCELLED_ALREADY);
        }
    }
    //passenger check
    void passengerPresenceValidation(Ticket ticket, int passengerNumber){
        for(PassengerDetails passengerDetails: ticket.getPassengerList()){
            if(passengerNumber == passengerDetails.getPassengerNumber()){
                return;
            }
        }
        this.errorList.add(Error.INVALID_PASSENGER_NUMBER);

    }
    //admin system
    void stationCodeValidation(String stationCode){
        AdminSystem adminSystem = new AdminSystem();
        for(Station station: adminSystem.getStationList()){
            if(Objects.equals(station.getStationCode(), stationCode)){
                this.errorList.add(Error.STATION_CODE_ALREADY_USED);
                return;
            }
        }
    }
    //service days
    void serviceDaysValidation(ArrayList<DayOfWeek> serviceDaysList){

        for(int i = 0; i < serviceDaysList.size(); i++){
            for(int j = 0; (j < serviceDaysList.size() && j != i); j++){
                if(serviceDaysList.get(i) == serviceDaysList.get(j)){
                    this.errorList.add(Error.DUPLICATE_SERVICE_DAYS_PRESENT);
                    return;
                }
            }
        }
    }
    //hour and minute validation
    //editing time table
    //insert last
    //station presence
     void stationToInsertPresence(Station station, ArrayList<TimeTableRecord> timeTable){ // shd not be present
        for(TimeTableRecord record : timeTable){
            if(record.getStation() == station){
                this.errorList.add(Error.STATION_ALREADY_PRESENT);
                return;
            }
        }
    }
    void stationToDeleteAbsence(Station station, ArrayList<TimeTableRecord> timeTable){ // shd be present
        for(TimeTableRecord record : timeTable){
            if(record.getStation() == station){
                return;
            }
        }
        this.errorList.add(Error.STATION_NOT_PRESENT);
    }
    void prevStationPresence(Station station, ArrayList<TimeTableRecord> timeTable){ // shd be present
        for(TimeTableRecord record : timeTable){
            if(record.getStation() == station){
                return;
            }
        }
        this.errorList.add(Error.PREVIOUS_STATION_NOT_PRESENT);
    }
    //distance
    void distanceToNewStationValidation(int distance1, int distance2) {
        if(!(distance2 > distance1)){
            this.errorList.add(Error.INVALID_DISTANCE);
        }
    }
    void distanceToNextStationValidation(int distance1, int distance2) {
        if (!(distance2 > distance1)){
            this.errorList.add(Error.INVALID_DISTANCE_TO_NEXT_STATION);
        }
    }
    void trainTimeTableValidation(ArrayList<TimeTableRecord> trainTimeTable){
        if(trainTimeTable.size() == 0){
            this.errorList.add(Error.EMPTY_TRAIN_TIMETABLE);
        }
    }
    void middleStationToDeleteValidation(ArrayList<TimeTableRecord> trainTimeTable, Station station){
        if(trainTimeTable.get(0).getStation() == station || trainTimeTable.get(trainTimeTable.size()-1).getStation() == station){
            this.errorList.add(Error.STATION_NOT_IN_MIDDLE);
        }
    }
    void singleRecordValidation(ArrayList<TimeTableRecord> trainTimeTable){
        if(trainTimeTable.size() == 1){
            this.errorList.add(Error.SINGLE_RECORD_PRESENT_IN_TIMETABLE);
        }
    }
    //getters
    ArrayList<Error> getErrorList() {
        return errorList;
    }
}
