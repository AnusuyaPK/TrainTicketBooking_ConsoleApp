package com.ticketbookingsystem;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public interface AdminSystemInterface extends SystemInterface {
    Validation createAdminAccount(String emailID, String password, String name, String dateString, String phoneNumber, String address, Gender gender);
    List<Object> createTrain(AdminAccount adminAccount, String trainName, int speed, int firstClassWLCount, int sleeperWLCount, int secondSittingWLCount,
                             int farePerKmFirstClass, int farePerKmSleeper, int farePerKmSecondSitting, int tatkalPercent);
    List<Object> createStation(AdminAccount adminAccount, String stationName, String stationCode, String address, Station.StationType stationType);
    Validation initialInsertTimeTable(AdminAccount adminAccount, Train train, Station station, LocalTime arrivalTime, int haltInMinutes);
    Validation insertLastTimeTable(AdminAccount adminAccount, Train train, Station station, int haltInMinutes, int distanceKm);
    Validation insertFirstTimeTable(AdminAccount adminAccount, Train train, Station newStation, LocalTime arrivalNewStation, int haltInMinutes, int distanceToNextStation);
    Validation insertMiddleTimeTable(AdminAccount adminAccount, Train train, Station newStation, int distanceToNewStation, int haltNewStation,
                                     Station prevStation, int distanceToNextStation);
    Validation setServiceDays(AdminAccount adminAccount, Train train, ArrayList<DayOfWeek> serviceDays);
    Validation deleteFirstTimeTable(AdminAccount adminAccount, Train train, LocalTime arrivalNextStation, int haltNextStation);
    Validation deleteMiddleTimeTable(AdminAccount adminAccount, Train train, Station station, int distanceToNextStation);
    Validation deleteLastTimeTable(AdminAccount adminAccount, Train train);
    Validation createCoachDetails(AdminAccount adminAccount, Train train, int firstClassCount, int firstClassNoOfSeats,
                                         float firstClassGeneralPercent, int sleeperCount, int sleeperNoOfSeats, float sleeperGeneralPercent,
                                         int secondSittingCount, int secondSittingNoOfSeats, float secondSittingGeneralPercent);
    String getStationName(AdminAccount adminAccount, Station station);
    String getStationCode(AdminAccount adminAccount, Station station);
    Station getStation(AdminAccount adminAccount, TimeTableRecord timeTableRecord);
    LocalTime getArrival(AdminAccount adminAccount, TimeTableRecord timeTableRecord);
    LocalTime getDeparture(AdminAccount adminAccount, TimeTableRecord timeTableRecord);
    int getHaltInMinutes(AdminAccount adminAccount, TimeTableRecord timeTableRecord);
    int getDay(AdminAccount adminAccount, TimeTableRecord timeTableRecord);
    int getDistancekm(AdminAccount adminAccount, TimeTableRecord timeTableRecord);
    String getTrainName(AdminAccount adminAccount, Train train);
    int getTrainNumber(AdminAccount adminAccount, Train train);
    int getTrainSpeed(AdminAccount adminAccount, Train train);
    ArrayList<DayOfWeek> getServiceDays(AdminAccount adminAccount, Train train);
    ArrayList<TimeTableRecord> getTrainTimeTable(AdminAccount adminAccount, Train train);
    LocalTime getDepartureTime(AdminAccount adminAccount, Train train, Station station);
    LocalTime getArrivalTime(AdminAccount adminAccount, Train train, Station station);
    int getDay(AdminAccount adminAccount, Train train, Station station);
    int getHaltInMinute(AdminAccount adminAccount, Train train, Station station);
    ArrayList<FirstClassCoach> getFirstClassCoaches(AdminAccount adminAccount, Train train);
    ArrayList<SleeperCoach> getSleeperCoaches(AdminAccount adminAccount, Train train);
    ArrayList<SecondSittingCoach> getSecondSittingCoaches(AdminAccount adminAccount, Train train);
    ArrayList<Train> getTrainsList();
    ArrayList<Station> getStationList();
    ArrayList<TimeTableRecord> getTrainsTimeTable(Train train);
    ArrayList<Validation.Error> getErrorList(Validation validation);


}
