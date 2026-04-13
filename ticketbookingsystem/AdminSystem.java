package com.ticketbookingsystem;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class AdminSystem implements AdminSystemInterface {
    static private ArrayList<AdminAccount> adminAccountsList = new ArrayList<>();
    static protected ArrayList<Train> trainsList = new ArrayList<>();
    static protected HashMap<Train, ArrayList<TimeTableRecord>> trainToTimeTableMap = new HashMap<>();
    static private HashMap<Station, ArrayList<TimeTableRecord>> stationToTimeTableMap = new HashMap<>();
    static private ArrayList<Station> stationsList = new ArrayList<>();
    public Validation createAdminAccount(String emailID, String password, String name, String dateString, String phoneNumber, String address, Gender gender){
        Validation validation = new Validation();

        validation.adminEmailIDValidation(emailID);
        validation.checkEmailIDPresenceAdminAccountCreation(emailID);
        validation.dateValidation(dateString);
        validation.mobileNumberValidation(phoneNumber);
        if(validation.getErrorList().isEmpty()){

            String[] dateComponents = dateString.split("/");
            LocalDate dateOfBirth = LocalDate.of(Integer.parseInt(dateComponents[2]), Integer.parseInt(dateComponents[1]), Integer.parseInt(dateComponents[0]) );
            int age = Period.between(dateOfBirth, LocalDate.now()).getYears();
            validation.accountCreationAgeValidation(age);

            if(validation.getErrorList().isEmpty()){
                AdminAccount adminAccount = new AdminAccount(emailID, password, name, dateOfBirth, phoneNumber,address, age, gender );
                adminAccountsList.add(adminAccount);
            }
        }
        return validation;
    }
    public List<Object> login(String emailID, String password){
        List<Object> returnList = new ArrayList<>(); // 1. validation 2. account
        Validation validation = new Validation();
        returnList.add(validation);

        validation.adminEmailIDValidation(emailID);
        if(validation.getErrorList().isEmpty()) {
            validation.checkEmailIDPresenceAdminLogin(emailID);
            if (validation.getErrorList().isEmpty()) {
                for (AdminAccount account : adminAccountsList) {
                    validation.passwordValidation(account, password);
                    if (Objects.equals(account.getEmailID(), emailID) && validation.getErrorList().isEmpty() ) {
                        account.activateSession();
                        returnList.add(account);
                        return returnList;
                    }
                }
            }
        }
        returnList.add(null);
        return returnList;
    }
    public List<Object> createStation(AdminAccount adminAccount, String stationName, String stationCode, String address, Station.StationType stationType){

        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        List<Object> returnList = new ArrayList<>();
        returnList.add(null); returnList.add(null);
        returnList.set(0,validation);
        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        validation.stationCodeValidation(stationCode);

        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        Station station = new Station(stationName, stationCode, address, stationType);
        stationsList.add(station);
        stationToTimeTableMap.put(station, new ArrayList<>());
        station.linkTimeTable(stationToTimeTableMap.get(station));
        returnList.set(1,station);
        return returnList;
    }
    public List<Object> createTrain(AdminAccount adminAccount, String trainName, int speed, int firstClassWLCount, int sleeperWLCount, int secondSittingWLCount,
                                    int farePerKmFirstClass, int farePerKmSleeper, int farePerKmSecondSitting, int tatkalPercent){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        List<Object> returnList = new ArrayList<>();
        returnList.add(null); returnList.add(null);
        returnList.set(0,validation);

        if(!validation.getErrorList().isEmpty()){
            return returnList;
        }
        Train train = new Train(trainName, speed , firstClassWLCount, sleeperWLCount, secondSittingWLCount, farePerKmFirstClass,
                farePerKmSleeper, farePerKmSecondSitting, tatkalPercent);
        trainsList.add(train);
        trainToTimeTableMap.put(train, new ArrayList<>());
        train.linkTimeTable(trainToTimeTableMap.get(train));
        returnList.set(1,train);
        return returnList;
    }
    public Validation createCoachDetails(AdminAccount adminAccount, Train train, int firstClassCount, int firstClassNoOfSeats,
                                         float firstClassGeneralPercent, int sleeperCount, int sleeperNoOfSeats, float sleeperGeneralPercent,
                                         int secondSittingCount, int secondSittingNoOfSeats, float secondSittingGeneralPercent){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        train.addCoachDetails(firstClassCount, firstClassNoOfSeats, firstClassGeneralPercent, sleeperCount, sleeperNoOfSeats,
                sleeperGeneralPercent, secondSittingCount, secondSittingNoOfSeats, secondSittingGeneralPercent);
        return validation;
    }
    public Validation setServiceDays(AdminAccount adminAccount, Train train, ArrayList<DayOfWeek> serviceDays){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        validation.serviceDaysValidation(serviceDays);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        train.setServiceDays(serviceDays);
        return validation;
    }
    public Validation initialInsertTimeTable(AdminAccount adminAccount, Train train, Station station, LocalTime arrivalTime, int haltInMinutes){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        ArrayList<TimeTableRecord> trainTimeTable = trainToTimeTableMap.get(train);
        TimeTableRecord timeTableRecord = new TimeTableRecord(0, train, station, arrivalTime, arrivalTime.plusMinutes(haltInMinutes), haltInMinutes, 0, 0);
        trainTimeTable.add(timeTableRecord);// shd look
        stationToTimeTableMap.get(station).add(timeTableRecord);
        return validation;
    }
    //insert in the beginning
    public Validation insertFirstTimeTable(AdminAccount adminAccount, Train train, Station newStation, LocalTime arrivalNewStation, int haltInMinutes,
                                           int distanceToNextStation){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        ArrayList<TimeTableRecord> trainTimeTable = trainToTimeTableMap.get(train);
        validation.stationToInsertPresence(newStation, trainTimeTable);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        TimeTableRecord timeTableRecord = new TimeTableRecord(0, train, newStation, arrivalNewStation, arrivalNewStation.plusMinutes(haltInMinutes),
                haltInMinutes, 0, 0);
        trainTimeTable.add(0,timeTableRecord);

        for(int index = 1 ; index < trainTimeTable.size(); index++ ) {

            trainTimeTable.get(index).setRowID(index);

            trainTimeTable.get(index).setDistancekm(trainTimeTable.get(index).getDistancekm() + distanceToNextStation);

            int trainTravelInMinutes = Math.round(((float) (trainTimeTable.get(index).getDistancekm() -  trainTimeTable.get(index-1).getDistancekm()) / (float) train.speed ) * 60.0f);
            LocalTime arrival = trainTimeTable.get(index - 1).getDeparture().plusMinutes(trainTravelInMinutes);
            LocalTime departure = arrival.plusMinutes(trainTimeTable.get(index).getHaltInMinutes());

            trainTimeTable.get(index).setArrival(arrival);
            trainTimeTable.get(index).setDeparture(departure);

            int day;
            int arrivalToPrevStationInMinutes = ((trainTimeTable.get(index - 1).getArrival().getHour() * 60) + trainTimeTable.get(index - 1).getArrival().getMinute())
                    + ((24*60)* (trainTimeTable.get(index - 1).getDay()));
            day = ((int) Math.floor( ( (double) (arrivalToPrevStationInMinutes + trainTimeTable.get(index - 1).getHaltInMinutes()) + (double) trainTravelInMinutes) / (24*60) ));
            trainTimeTable.get(index).setDay(day);

        }
        stationToTimeTableMap.get(newStation).add(timeTableRecord);
        return validation;
    }
    //insert in the middle after a specified station
    public Validation insertMiddleTimeTable(AdminAccount adminAccount, Train train, Station newStation, int distanceToNewStation, int haltNewStation,
                                            Station prevStation, int distanceToNextStation){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        ArrayList<TimeTableRecord> trainTimeTable = trainToTimeTableMap.get(train);
        validation.stationToInsertPresence(newStation, trainTimeTable);
        validation.prevStationPresence(prevStation, trainTimeTable);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        //search algo - search for station and insert after that

        for(int index = 0; index < trainTimeTable.size(); index++){
            if(trainTimeTable.get(index).getStation() == prevStation){
                validation.distanceToNewStationValidation(trainTimeTable.get(index).getDistancekm(), distanceToNewStation);
                validation.distanceToNextStationValidation(distanceToNewStation, distanceToNextStation);
                if(!validation.getErrorList().isEmpty()){
                    return validation;
                }

                // adding new station
                int rowID = index+1;

                int trainTravelInMinutes = Math.round(((float) (distanceToNewStation -  trainTimeTable.get(index).getDistancekm()) / (float) train.speed ) * 60.0f);
                LocalTime arrival = trainTimeTable.get(index).getDeparture().plusMinutes(trainTravelInMinutes);
                LocalTime departure = arrival.plusMinutes(haltNewStation);

                int day;
                int arrivalToPrevStationInMinutes = ((trainTimeTable.get(index).getArrival().getHour() * 60) + trainTimeTable.get(index).getArrival().getMinute())
                        + ((24*60)* (trainTimeTable.get(index).getDay()));
                day = ((int) Math.floor( ( (double) (arrivalToPrevStationInMinutes + trainTimeTable.get(index).getHaltInMinutes()) + (double) trainTravelInMinutes) / (24*60) ));

                TimeTableRecord timeTableRecord = new TimeTableRecord(rowID, train, newStation, arrival, departure,
                        haltNewStation, day, distanceToNewStation);
                trainTimeTable.add(index+1,timeTableRecord);
                stationToTimeTableMap.get(newStation).add(timeTableRecord);

                //editing next stations
                TimeTableRecord nextStationRecord = trainTimeTable.get(index+2);
                int differenceInDistance = distanceToNextStation - nextStationRecord.getDistancekm();
                for(int innerIndex = index+2; innerIndex < trainTimeTable.size(); innerIndex++ ) {//change name!

                    trainTimeTable.get(innerIndex).setRowID(innerIndex);

                    trainTimeTable.get(innerIndex).setDistancekm(trainTimeTable.get(innerIndex).getDistancekm() + differenceInDistance);

                    trainTravelInMinutes = Math.round(((float) (trainTimeTable.get(innerIndex).getDistancekm() -  trainTimeTable.get(innerIndex -1).getDistancekm()) / (float) train.speed ) * 60.0f);
                    arrival = trainTimeTable.get(innerIndex - 1).getDeparture().plusMinutes(trainTravelInMinutes);
                    departure = arrival.plusMinutes(trainTimeTable.get(innerIndex).getHaltInMinutes());

                    trainTimeTable.get(innerIndex).setArrival(arrival);
                    trainTimeTable.get(innerIndex).setDeparture(departure);

                    arrivalToPrevStationInMinutes = ((trainTimeTable.get(innerIndex - 1).getArrival().getHour() * 60) + trainTimeTable.get(innerIndex - 1).getArrival().getMinute())
                            + ((24*60)* (trainTimeTable.get(innerIndex - 1).getDay()));
                    day = ((int) Math.floor( ( (double) (arrivalToPrevStationInMinutes + trainTimeTable.get(innerIndex - 1).getHaltInMinutes()) + (double) trainTravelInMinutes) / (24*60) ));
                    trainTimeTable.get(innerIndex).setDay(day);
                }
                break;
            }
        }
        return validation;
    }
    //insert at last
    public Validation insertLastTimeTable(AdminAccount adminAccount, Train train, Station station, int haltInMinutes, int distanceKm){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        ArrayList<TimeTableRecord> trainTimeTable = trainToTimeTableMap.get(train);
        validation.stationToInsertPresence(station, trainTimeTable);
        validation.distanceToNewStationValidation(trainTimeTable.get(trainTimeTable.size() - 1).getDistancekm(),distanceKm);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }

        int trainTravelInMinutes = Math.round(((float) (distanceKm -  trainTimeTable.get(trainTimeTable.size() - 1).getDistancekm()) / (float) train.speed ) * 60.0f);
        LocalTime arrival = trainTimeTable.get(trainTimeTable.size() - 1).getDeparture().plusMinutes(trainTravelInMinutes);
        LocalTime departure = arrival.plusMinutes(haltInMinutes);

        int day;
        int arrivalToPrevStationInMinutes =
                (
                (trainTimeTable.get(trainTimeTable.size() - 1).getArrival().getHour() * 60)
                +
                trainTimeTable.get(trainTimeTable.size() - 1).getArrival().getMinute()
                )

                + (
                    (24*60)*
                    (trainTimeTable.get(trainTimeTable.size() - 1).getDay())
                );
        day = ((int)
                Math.floor(
                ( (double) (arrivalToPrevStationInMinutes + trainTimeTable.get(trainTimeTable.size() - 1).getHaltInMinutes()) + (double) trainTravelInMinutes)
                        / (24*60)
                )
                );

        TimeTableRecord timeTableRecord = new TimeTableRecord(trainTimeTable.size(), train, station, arrival, departure, haltInMinutes, day, distanceKm);
        trainTimeTable.add(timeTableRecord);// shd look
        stationToTimeTableMap.get(station).add(timeTableRecord);
        return validation;
    }

    //delete at start
    public Validation deleteFirstTimeTable(AdminAccount adminAccount, Train train, LocalTime arrivalNextStation, int haltNextStation){

        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        ArrayList<TimeTableRecord> trainTimeTable = trainToTimeTableMap.get(train);
        validation.trainTimeTableValidation(trainTimeTable);
        validation.singleRecordValidation(trainTimeTable);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        stationToTimeTableMap.get(trainTimeTable.get(0).getStation()).remove(trainTimeTable.get(0));
        trainTimeTable.remove(0);

        if(trainTimeTable.size() != 0) {
            TimeTableRecord nextStationRecord = trainTimeTable.get(0);
            int differenceInDistance = nextStationRecord.getDistancekm();
            nextStationRecord.setRowID(0);
            nextStationRecord.setDistancekm(0);
            nextStationRecord.setArrival(arrivalNextStation);
            nextStationRecord.setDeparture(arrivalNextStation.plusMinutes(haltNextStation));
            nextStationRecord.setDay(0);
            nextStationRecord.setHaltInMinutes(haltNextStation);

            for (int index = 1; index < trainTimeTable.size(); index++) {
                trainTimeTable.get(index).setRowID(index);

                trainTimeTable.get(index).setDistancekm(trainTimeTable.get(index).getDistancekm() - differenceInDistance);

                int trainTravelInMinutes = Math.round(((float) (trainTimeTable.get(index).getDistancekm() - trainTimeTable.get(index - 1).getDistancekm()) / (float) train.speed) * 60.0f);
                LocalTime arrival = trainTimeTable.get(index - 1).getDeparture().plusMinutes(trainTravelInMinutes);
                LocalTime departure = arrival.plusMinutes(trainTimeTable.get(index).getHaltInMinutes());

                trainTimeTable.get(index).setArrival(arrival);
                trainTimeTable.get(index).setDeparture(departure);

                int day;
                int arrivalToPrevStationInMinutes = ((trainTimeTable.get(index - 1).getArrival().getHour() * 60) + trainTimeTable.get(index - 1).getArrival().getMinute())
                        + ((24 * 60) * (trainTimeTable.get(index - 1).getDay()));
                day = ((int) Math.floor(((double) (arrivalToPrevStationInMinutes + trainTimeTable.get(index - 1).getHaltInMinutes()) + (double) trainTravelInMinutes) / (24 * 60)));
                trainTimeTable.get(index).setDay(day);

            }
        }
        return validation;
    }
    //delete in middle
    public Validation deleteMiddleTimeTable(AdminAccount adminAccount, Train train, Station station, int distanceToNextStation){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        ArrayList<TimeTableRecord> trainTimeTable = trainToTimeTableMap.get(train);
        validation.trainTimeTableValidation(trainTimeTable);
        validation.stationToDeleteAbsence(station, trainTimeTable);
        validation.middleStationToDeleteValidation(trainTimeTable, station);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        //search algo - search for station and insert after that
        for(int index = 0; index < trainTimeTable.size(); index++){
            if(trainTimeTable.get(index).getStation() == station){
                //checking distance
                validation.distanceToNextStationValidation(trainTimeTable.get(index-1).getDistancekm(), distanceToNextStation);
                if(!validation.getErrorList().isEmpty()){
                    return validation;
                }

                stationToTimeTableMap.get(trainTimeTable.get(index).getStation()).remove(trainTimeTable.get(index));
                trainTimeTable.remove(index);
                //editing next station - lies in deleted stations index
                TimeTableRecord nextStationRecord = trainTimeTable.get(index);


                int differenceInDistance = nextStationRecord.getDistancekm() - distanceToNextStation;
                for(int innerIndex = index; innerIndex < trainTimeTable.size(); innerIndex++ ) {//change name!!

                    trainTimeTable.get(innerIndex).setRowID(innerIndex);

                    trainTimeTable.get(innerIndex).setDistancekm(trainTimeTable.get(innerIndex).getDistancekm() - differenceInDistance);
                    int trainTravelInMinutes = Math.round(((float) (trainTimeTable.get(innerIndex).getDistancekm() -  trainTimeTable.get(innerIndex -1).getDistancekm()) / (float) train.speed ) * 60.0f);
                    LocalTime arrival = trainTimeTable.get(innerIndex - 1).getDeparture().plusMinutes(trainTravelInMinutes);
                    LocalTime departure = arrival.plusMinutes(trainTimeTable.get(innerIndex).getHaltInMinutes());

                    trainTimeTable.get(innerIndex).setArrival(arrival);
                    trainTimeTable.get(innerIndex).setDeparture(departure);

                    int arrivalToPrevStationInMinutes = ((trainTimeTable.get(innerIndex - 1).getArrival().getHour() * 60) + trainTimeTable.get(innerIndex - 1).getArrival().getMinute())
                            + ((24*60)* (trainTimeTable.get(innerIndex - 1).getDay()));
                    int day = ((int) Math.floor( ( (double) (arrivalToPrevStationInMinutes + trainTimeTable.get(innerIndex - 1).getHaltInMinutes()) + (double) trainTravelInMinutes) / (24*60) ));
                    trainTimeTable.get(innerIndex).setDay(day);
                }
                break;

            }
        }
        return validation;
    }
    //delete at last
    public Validation deleteLastTimeTable(AdminAccount adminAccount, Train train){
        Validation validation = new Validation();
        validation.loginValidation(adminAccount);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        ArrayList<TimeTableRecord> trainTimeTable = trainToTimeTableMap.get(train);
        validation.trainTimeTableValidation(trainTimeTable);
        validation.singleRecordValidation(trainTimeTable);
        if(!validation.getErrorList().isEmpty()){
            return validation;
        }
        int size = trainTimeTable.size();
        stationToTimeTableMap.get(trainTimeTable.get(size-1).getStation()).remove(trainTimeTable.get(size-1));
        trainTimeTable.remove(size-1);
        return validation;
    }

    public boolean logout(Account adminAccount){
        if(!adminAccount.isSessionActive()){
            return false;
        }
        adminAccount.closeSession();
        return true;
    }
    //anybody can get
    public ArrayList<Train> getTrainsList(){
        return trainsList;
    }
    public ArrayList<Station> getStationList(){
        return stationsList;
    }
    public ArrayList<TimeTableRecord> getTrainsTimeTable(Train train){
        return trainToTimeTableMap.get(train);
    }
    public boolean checkEmailIDPresence(String emailID){
        for(AdminAccount account: adminAccountsList){
            if(Objects.equals(account.getEmailID(), emailID)){
                return true;
            }
        }
        return false;
    }
    //get values:
    public String getPhoneNumber(AdminAccount adminAccount) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return adminAccount.getPhoneNumber();
    }
    public String getEmailID(AdminAccount adminAccount) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return adminAccount.getEmailID();
    }
    public boolean checkPassword(AdminAccount adminAccount, String passwordToCheck){
        if(!adminAccount.isSessionActive()){
            return false;
        }
        return adminAccount.checkPassword(passwordToCheck);
    }
    //get values
    //station
    public String getStationName(AdminAccount adminAccount, Station station) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return station.getStationName();
    }

    public String getStationCode(AdminAccount adminAccount, Station station) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return station.getStationCode();
    }
    //timetable
    public Station getStation(AdminAccount adminAccount, TimeTableRecord timeTableRecord) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return timeTableRecord.getStation();
    }

    public LocalTime getArrival(AdminAccount adminAccount, TimeTableRecord timeTableRecord) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return timeTableRecord.getArrival();
    }

    public LocalTime getDeparture(AdminAccount adminAccount, TimeTableRecord timeTableRecord) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return timeTableRecord.getDeparture();
    }

    public int getHaltInMinutes(AdminAccount adminAccount, TimeTableRecord timeTableRecord) {
        if(!adminAccount.isSessionActive()){
            return -1;
        }
        return timeTableRecord.getHaltInMinutes();
    }

    public int getDay(AdminAccount adminAccount, TimeTableRecord timeTableRecord) {
        if(!adminAccount.isSessionActive()){
            return -1;
        }
        return timeTableRecord.getDay();
    }

    public int getDistancekm(AdminAccount adminAccount, TimeTableRecord timeTableRecord) {
        if(!adminAccount.isSessionActive()){
            return -1;
        }
        return timeTableRecord.getDistancekm();
    }
    //train
    public String getTrainName(AdminAccount adminAccount, Train train) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getTrainName();
    }

    public int getTrainNumber(AdminAccount adminAccount, Train train) {
        if(!adminAccount.isSessionActive()){
            return -1;
        }
        return train.getTrainNumber();
    }
    public int getTrainSpeed(AdminAccount adminAccount, Train train){
        if(!adminAccount.isSessionActive()){
            return -1;
        }
        return train.getSpeed();
    }

    public ArrayList<DayOfWeek> getServiceDays(AdminAccount adminAccount, Train train) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getServiceDays();
    }


    public ArrayList<TimeTableRecord> getTrainTimeTable(AdminAccount adminAccount, Train train) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getTrainTimeTable();
    }

    public LocalTime getDepartureTime(AdminAccount adminAccount, Train train, Station station){
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getDepartureTime(station);
    }
    public LocalTime getArrivalTime(AdminAccount adminAccount, Train train, Station station){
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getArrivalTime(station);
    }
    public int getDay(AdminAccount adminAccount, Train train, Station station){
        if(!adminAccount.isSessionActive()){
            return -1;
        }
        return train.getDay(station);
    }
    public int getHaltInMinute(AdminAccount adminAccount, Train train, Station station){
        if(!adminAccount.isSessionActive()){
            return -1;
        }
        return train.getHaltInMinute(station);
    }

    public ArrayList<FirstClassCoach> getFirstClassCoaches(AdminAccount adminAccount, Train train) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getFirstClassCoaches();
    }

    public ArrayList<SleeperCoach> getSleeperCoaches(AdminAccount adminAccount, Train train) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getSleeperCoaches();
    }

    public ArrayList<SecondSittingCoach> getSecondSittingCoaches(AdminAccount adminAccount, Train train) {
        if(!adminAccount.isSessionActive()){
            return null;
        }
        return train.getSecondSittingCoaches();
    }
    public ArrayList<Validation.Error> getErrorList(Validation validation){
        return validation.getErrorList();
    }


}
