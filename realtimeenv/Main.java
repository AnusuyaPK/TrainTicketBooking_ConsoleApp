package com.realtimeenv;

import com.ticketbookingsystem.*;
import java.time.*;
import java.util.*;

public class Main{
    //admin
    private static AdminSystemInterface adminSystem = SystemFactory.createAdminSystem();
    //user
    private static UserSystemInterface userSystem =  SystemFactory.createUserSystem();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        //initializing
        initializer();
        //main system
        char continueStatus;
        int option;
        do {
            System.out.println("-----Welcome to XYZ Ticket Booking System!!-----");
            System.out.println("1.Account Creation");
            System.out.println("2.User Login");
            System.out.println("3.Admin Login");
            System.out.println("4.Exit");
            System.out.print("Enter your Option: ");
            option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1 -> accountCreation();
                case 2 -> userLogin();
                case 3 -> adminLogin();
                case 4 -> {
                    System.out.println("-----EXIT-----");
                    System.out.println("Thanks for using our Services");
                    System.out.println("Have a nice day");
                }
                default -> System.out.println("Invalid Option");
            }
            if(option==4){
                break;
            }
            System.out.print("Return to Home page? y/n: ");
            continueStatus = sc.nextLine().charAt(0);
            if(continueStatus == 'n' || continueStatus == 'N'){
                System.out.println("Thanks for using our Services");
                System.out.println("Have a nice day");
            }
        }while(continueStatus == 'y' || continueStatus == 'Y');

    }
    //case 1 Account creation
    private static void accountCreation(){
        System.out.println("-----Account Creation-----");
        System.out.println("1.User Account");
        System.out.println("2.Admin Account");
        System.out.print("Enter your Option: ");
        int option1 = sc.nextInt();
        sc.nextLine();
        switch (option1) {
            case 1 -> {
                System.out.println("-----User Account Creation-----");
                //user Account creation
                userAccountCreation();
            }
            case 2 -> {
                System.out.println("-----Admin Account Creation-----");
                adminAccountCreation();
            }
            default -> System.out.println("Invalid option");
        }
    }
    private static void userAccountCreation(){
        System.out.println("Please provide the following details");
        System.out.print("Email ID: ");
        String emailID = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.println("Date Of Birth: ");
        String dateString = getDate();

        System.out.print("PhoneNumber: ");
        String phoneNumber = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.println("Gender: ");
        Gender gender = getGender();

        System.out.print("Occupation: ");
        String occupation = sc.nextLine();

        //user Account creation
        Validation validation = userSystem.createUserAccount(emailID, password, name, dateString, phoneNumber, address, gender, occupation);
        if(userSystem.getErrorList(validation).size() == 0){
            System.out.println("User Account is created successfully");
            System.out.println("Login using email ID and password to access the services");
        }
        else{
            //possible errors: emailID 2, dateString 1, ph no 1, age 1
            System.out.println("-----User Account Creation is not successful-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please Try again-----");
        }
    }
    private static void adminAccountCreation(){
        System.out.println("Please provide the following details");
        System.out.print("Email ID: ");
        String emailID = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.println("Date Of Birth: ");
        String dateString = getDate();

        System.out.print("PhoneNumber: ");
        String phoneNumber = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.println("Gender: ");
        Gender gender = getGender();

        Validation validation = adminSystem.createAdminAccount(emailID, password, name, dateString, phoneNumber, address, gender);
        if(adminSystem.getErrorList(validation).size() == 0){
            System.out.println("Admin Account is created successfully");
            System.out.println("Login using email ID and password to access the services");
        }
        else{
            //possible errors: emailID 2, dateString 1, ph no 1, age 1
            System.out.println("-----Admin Account Creation is not successful-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please Try again-----");
        }
    }
    // case 2: user login
    private static void userLogin(){
        //login
        System.out.println("-----User Login-----");
        System.out.println("Please provide the following details");
        System.out.print("EmailID: ");
        String emailID = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();
        List<Object> objectList = userSystem.login(emailID,password);
        Validation validation = (Validation) objectList.get(0);
        UserAccount userAccount = (UserAccount) objectList.get(1);
        if(userSystem.getErrorList(validation).size() == 0){
            System.out.println("User Account Login is successful");
            //user services
            userFunctions(userAccount);
        }
        else{
            System.out.println("-----User Account Login is not successful-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please Try again-----");
        }
    }
    private static void userFunctions(UserAccount userAccount){
        char continueStatus = 'y';
        do {
            System.out.println("-----User Services-----");
            System.out.println("1.Search Train");
            System.out.println("2.Book Train");
            System.out.println("3.Cancel Ticket");
            System.out.println("4.Check Booking Status");
            System.out.println("5.Check Train Running status");
            System.out.println("6.Log out");
            System.out.print("Enter your Option: ");
            int option1 = sc.nextInt();
            sc.nextLine();
            switch (option1) {
                case 1 -> {
                    System.out.println("-----Search Train-----");
                    searchTrain(userAccount);
                }
                case 2 -> {
                    System.out.println("-----Book Train-----");
                    bookTrain(userAccount);
                }
                case 3 -> {
                    System.out.println("-----Cancel Ticket-----");
                    cancelTicket(userAccount);
                }
                case 4 -> {
                    System.out.println("-----Check Booking Status-----");
                    checkTicketBookingStatus(userAccount);
                }
                case 5 -> {
                    System.out.println("-----Check Train Running Status-----");
                    checkTrainRunningStatus(userAccount);
                }
                case 6 -> {
                    boolean status = userSystem.logout(userAccount);
                    if (!status) {
                        System.out.println("Account is already logged out");
                        return;
                    }
                    System.out.println("Logging out!!");
                    System.out.println("Your account is logged out successfully");
                    return;
                }
                default -> System.out.println("Invalid Option");
            }
            System.out.print("Do you want to continue using user services? y/n: ");
            continueStatus = sc.nextLine().charAt(0);
        }while (continueStatus == 'y' || continueStatus == 'Y');
        boolean status = userSystem.logout(userAccount);
        System.out.println("Your User Account is automatically logged out");
    }
    //user functions 1. search train
    private static List<Object> searchTrain(UserAccount userAccount){
        //inputs
        List<Object> searchResults = new ArrayList<>();
        System.out.println("Please provide the following details");

        System.out.println("-----From Station-----");
        Station fromStation = getStation(userAccount);
        System.out.println("-----To Station----- ");
        Station toStation = getStation(userAccount);

        System.out.println("Date Of Travel: ");
        String dateString = getDate();

        //search
        List<Object> objectList = userSystem.searchTrain(userAccount, fromStation, toStation, dateString);
        Validation validation = (Validation) objectList.get(0);
        ArrayList<Train> listOfTrains = (ArrayList<Train>) objectList.get(1);
        if(userSystem.getErrorList(validation).size() == 0){
            if(listOfTrains.size()==0){
                System.out.println("No trains are available");
                return null;
            }
            String[] dateComponents = dateString.split("/");
            LocalDate dateOfTravel = LocalDate.of(Integer.parseInt(dateComponents[2]), Integer.parseInt(dateComponents[1]), Integer.parseInt(dateComponents[0]) );
            printTrain(userAccount, listOfTrains, fromStation, toStation, dateOfTravel);
            searchResults.add(fromStation);
            searchResults.add(toStation);
            searchResults.add(dateOfTravel);
            searchResults.add(listOfTrains);
            return searchResults;
        }
        else{
            System.out.println("-----Search results failed-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please Try Again-----");
            return null;
        }
    }
    //user functions 2. Book Train
    private static void bookTrain(UserAccount userAccount){

        List<Object> searchResult = searchTrain(userAccount);
        if(searchResult == null){
            return;
        }
        Station fromStation = (Station) searchResult.get(0);
        Station toStation = (Station) searchResult.get(1);
        LocalDate dateOfTravel = (LocalDate) searchResult.get(2);
        ArrayList<Train> listOfTrains = (ArrayList<Train>) searchResult.get(3);
        //-------
        Ticket ticket = createTicket(userAccount, fromStation, toStation, dateOfTravel, listOfTrains);
        if(ticket == null){
            return;
        }
        System.out.println("-----Add Passengers-----");
        addPassengers(userAccount, ticket);

        System.out.println("-----Payment Gateway-----");
        paymentGateway(userAccount, ticket);

        System.out.println("Ticket is booked successfully");
        printTicket(ticket, userAccount);
    }
    private static Ticket createTicket(UserAccount userAccount, Station fromStation, Station toStation, LocalDate dateOfTravel, ArrayList<Train> listOfTrains){

        System.out.println("Train:");
        Train train = getTrain(listOfTrains, userAccount);

        System.out.println("Quota: ");
        Seat.Quota quota = getQuota();

        System.out.println("Class: ");
        Coach.CoachClass coachClass = getCoachClass();

        List<Object> objectList = userSystem.bookTrain(userAccount, train, quota, coachClass, fromStation, toStation,
                dateOfTravel, userSystem.getPhoneNumber(userAccount));
        Validation validation = (Validation) objectList.get(0);
        Ticket ticket = (Ticket) objectList.get(1);
        if(userSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Ticket cannot be booked-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please Try again-----");
            return null;
        }
        if(ticket == null){
            System.out.println("Tickets are completely booked");
            return null;
        }
        return ticket;
    }
    private static void addPassengers(UserAccount userAccount, Ticket ticket){
        char continueFlag;
        int passengerCount = 0;
        do{
            passengerCount+=1;
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.println("Gender: ");
            Gender gender = getGender();

            List<Object> objectList = userSystem.addPassenger(userAccount, ticket, passengerCount, name, age, gender);
            Validation validation = (Validation) objectList.get(0);
            Boolean status = (Boolean) objectList.get(1);
            if(userSystem.getErrorList(validation).size() != 0){
                System.out.println("-----Passenger cannot be added-----");
                validationResult(userSystem.getErrorList(validation));
                System.out.println("-----Please try again-----");
                break;
            }
            if(!status){
                System.out.println("Tickets are completely booked");
                break;
            }
            System.out.print("Do you want to add more passengers? y/n: ");
            continueFlag = sc.nextLine().charAt(0);
        }while (continueFlag == 'y' || continueFlag == 'Y');

    }
    private static void paymentGateway(UserAccount userAccount, Ticket ticket){
        Validation validation;
        do {
            System.out.println("Amount To Be Paid: " + userSystem.getTicketFare(userAccount, ticket));
            System.out.print("Enter fare: ");
            int fare = sc.nextInt();
            sc.nextLine();
            validation = userSystem.payTicket(userAccount, ticket, fare);
            if(userSystem.getErrorList(validation).size() != 0){
                System.out.println("-----Fare cannot be paid-----");
                validationResult(userSystem.getErrorList(validation));
            }
        }while (userSystem.getErrorList(validation).size() != 0);
    }
    //user function 3. Cancel Ticket
    private static void cancelTicket(UserAccount userAccount){
        System.out.print("Enter PNR number: ");
        int pnrNumber = sc.nextInt();
        sc.nextLine();
        List<Object> objectList = userSystem.getTicket(userAccount, pnrNumber);
        Validation validation = (Validation) objectList.get(0);
        Ticket ticket = (Ticket) objectList.get(1);
        if(userSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Ticket cannot be cancelled-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return;
        }
        if(ticket == null){
            System.out.println("The ticket does not exit");
            return;
        }
        printTicket(ticket, userAccount);
        System.out.print("Enter passenger number: ");
        int passengerNumber = sc.nextInt();
        sc.nextLine();
        objectList = userSystem.cancelTicket(userAccount, ticket, passengerNumber);
        validation = (Validation) objectList.get(0);
        Integer returnAmount = (Integer) objectList.get(1);

        if(userSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Ticket cannot be cancelled-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please Try Again-----");
            return;
        }
        System.out.println("Ticket is successfully cancelled");
        System.out.println("Please find the return money: "+returnAmount);
    }
    //user function 4. checkTicketBookingStatus
    private static void checkTicketBookingStatus(UserAccount userAccount){
        System.out.print("Enter PNR number: ");
        int pnrNumber = sc.nextInt(); sc.nextLine();
        List<Object> objectList = userSystem.getTicket(userAccount, pnrNumber);
        Validation validation = (Validation) objectList.get(0);
        Ticket ticket = (Ticket) objectList.get(1);
        if(userSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Booking status cannot be checked-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
        }
        if(ticket == null){
            System.out.println("The ticket does not exit");
            return;
        }
        printTicket(ticket, userAccount);
    }
    //user functions 5. checkTrainRunningStatus
    private static void checkTrainRunningStatus(UserAccount userAccount){
        ArrayList<Train> listOfTrains = adminSystem.getTrainsList();
        System.out.println("Train:");
        Train train = getTrain(listOfTrains, userAccount);

        List<Object> objectList = userSystem.checkRunningStatus(userAccount, train);
        Validation validation = (Validation) objectList.get(0);
        RunningStatus runningStatus = (RunningStatus) objectList.get(1);
        if(userSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Train Running Status cannot be checked-----");
            validationResult(userSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
        }
        if(runningStatus == RunningStatus.ARRIVED_STATION){
            System.out.println("Train arrived station "+ userSystem.getStationName(userAccount, runningStatus.getToStation()));
        }
        if(runningStatus == RunningStatus.DEPARTED_FROM_STATION){
            System.out.println("Train departed from "+ userSystem.getStationName(userAccount, runningStatus.getToStation()));
        }
        if(runningStatus == RunningStatus.HALT_AT_STATION){
            System.out.println("Train halt at "+ userSystem.getStationName(userAccount, runningStatus.getHaltAtStation()));
        }
        if(runningStatus == RunningStatus.BETWEEN_TWO_STATIONS){
            System.out.printf("Train is between %s and %s\n",
                    userSystem.getStationName(userAccount, runningStatus.getFromStation()) ,
                    userSystem.getStationName(userAccount, runningStatus.getToStation()) );
        }
        if(runningStatus == RunningStatus.NOT_STARTED){
            System.out.println("The train is not started");
        }
    }
    //case 3: admin login
    private static void adminLogin(){
        System.out.println("-----Admin Login-----");
        System.out.println("Please provide the following details");
        System.out.print("EmailID: ");
        String emailID = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        List<Object> objectList = adminSystem.login(emailID,password);
        Validation validation = (Validation) objectList.get(0);
        AdminAccount adminAccount = (AdminAccount) objectList.get(1);
        if(adminSystem.getErrorList(validation).size() == 0){
            System.out.println("Admin Account Login is successful");
            //admin services
            adminFunctions(adminAccount);
        }
        else{
            System.out.println("-----Admin Account Login is not successful-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please Try again-----");
        }
    }
    //admin functions
    private static void adminFunctions(AdminAccount adminAccount){
        char continueStatus = 'y';
        do {
            System.out.println("-----Admin Services-----");
            System.out.println("1.Create Station");
            System.out.println("2.Create Train");
            System.out.println("3.Edit Time Table");
            System.out.println("4.Log out");
            System.out.print("Enter your Option: ");
            int option1 = sc.nextInt();
            sc.nextLine();
            switch(option1){
                case 1:
                    System.out.println("-----Create Station-----");
                    createStation(adminAccount);
                    break;
                case 2:
                    System.out.println("-----Create Train-----");
                    Train train = createTrain(adminAccount);
                    if(train == null){
                        break;
                    }
                    System.out.println("-----Create Coaches-----");
                    boolean status = createCoach(adminAccount, train);
                    if(!status){
                        break;
                    }
                    System.out.println("-----Service Days-----");
                    status = setServiceDays(adminAccount, train);
                    if(!status){
                        break;
                    }
                    System.out.println("-----Time Table Creation-----");
                    status = createTrainTimeTable(adminAccount, train);
                    if(!status){
                        break;
                    }
                    break;
                case 3:
                    editTimeTable(adminAccount);
                    break;
                case 4:
                    status = adminSystem.logout(adminAccount);
                    if(!status){
                        System.out.println("Your account is already logged out");
                        return;
                    }
                    System.out.println("Logging out!!");
                    System.out.println("Your account is logged out successfully");
                    return;
                default:
                    System.out.println("Invalid Option");
                    break;
            }
            System.out.print("Do you want to continue using admin services? y/n: ");
            continueStatus = sc.nextLine().charAt(0);
        }while (continueStatus == 'y' || continueStatus == 'Y');
        boolean status = adminSystem.logout(adminAccount);
        System.out.println("Your Admin Account is automatically logged out");
    }
    //admin function 1. create station
    private static void createStation(AdminAccount adminAccount){
        System.out.println("Please provide the following details");
        System.out.print("Station Name: ");
        String stationName = sc.nextLine();
        System.out.print("Station Code: ");
        String stationCode = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        System.out.println("Station Types:");
        Station.StationType stationType = getStationType();

        List<Object> objectList = adminSystem.createStation(adminAccount, stationName,stationCode,address, stationType);
        Validation validation = (Validation) objectList.get(0);
        Station station = (Station) objectList.get(1);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Station cannot be created-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return;
        }
        System.out.println("Station is created successfully!!");
    }
    //admin function 2. create Train
    private static Train createTrain(AdminAccount adminAccount){
        System.out.println("Please provide the following details");
        System.out.print("Train Name: ");
        String trainName = sc.nextLine();
        System.out.print("Speed(km/hr): ");
        int speed = sc.nextInt(); sc.nextLine();
        System.out.print("First Class WL Seats Limit: ");

        int firstClassWLCount = sc.nextInt(); sc.nextLine();
        System.out.print("Sleeper WL Seats Limit: ");
        int sleeperWLCount = sc.nextInt(); sc.nextLine();
        System.out.print("Second Sitting WL Seats Limit: ");
        int secondSittingWLCount = sc.nextInt(); sc.nextLine();

        System.out.println("General Quota fare:");
        System.out.print("First Class Fare Per km: ");
        int farePerKmFirstClass = sc.nextInt(); sc.nextLine();
        System.out.print("Sleeper Fare Per km: ");
        int farePerKmSleeper = sc.nextInt(); sc.nextLine();
        System.out.print("Second Sitting Fare Per km: ");
        int farePerKmSecondSitting = sc.nextInt(); sc.nextLine();
        System.out.print("Percentage Increase [Tatkal Quota]: ");
        int tatkalPercent = sc.nextInt(); sc.nextLine();
        //train
        List<Object> objectList = adminSystem.createTrain(adminAccount,trainName, 50, firstClassWLCount,sleeperWLCount,
                secondSittingWLCount, farePerKmFirstClass,farePerKmSleeper,farePerKmSecondSitting,tatkalPercent);
        Validation validation = (Validation) objectList.get(0);
        Train train = (Train) objectList.get(1);
        if(adminSystem.getErrorList(validation).size() != 0) {
            System.out.println("Train cannot be created");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return null;
        }
        return train;
    }
    private static boolean createCoach(AdminAccount adminAccount, Train train){
        System.out.print("No of First Class Coaches: ");
        int firstClassCount = sc.nextInt(); sc.nextLine();
        System.out.print("No of Seats in First Class Coach: ");
        int firstClassNoOfSeats = sc.nextInt(); sc.nextLine();
        System.out.print("Percentage of First Class Seats allotted to General Quota: ");
        float firstClassGeneralPercent = sc.nextInt(); sc.nextLine();
        System.out.print("No of Sleeper Coaches: ");
        int sleeperCount = sc.nextInt(); sc.nextLine();
        System.out.print("No of Seats in Sleeper Coach: ");
        int sleeperNoOfSeats = sc.nextInt(); sc.nextLine();
        System.out.print("Percentage of Sleeper Seats allotted to General Quota: ");
        float sleeperGeneralPercent = sc.nextInt(); sc.nextLine();
        System.out.print("No of Second Sitting Coaches: ");
        int secondSittingCount = sc.nextInt(); sc.nextLine();
        System.out.print("No of Seats in Second Sitting Coach: ");
        int secondSittingNoOfSeats = sc.nextInt(); sc.nextLine();
        System.out.print("Percentage of Second Sitting Seats allotted to General Quota: ");
        float secondSittingGeneralPercent = sc.nextInt(); sc.nextLine();
        //coach
        Validation validation = adminSystem.createCoachDetails(adminAccount,train,firstClassCount,firstClassNoOfSeats,firstClassGeneralPercent,sleeperCount,
                sleeperNoOfSeats,sleeperGeneralPercent,secondSittingCount,secondSittingNoOfSeats,secondSittingGeneralPercent);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("Coaches cannot be created");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return false;
        }
        return true;
    }
    private static boolean setServiceDays(AdminAccount adminAccount, Train train){
        for(DayOfWeek dayOfWeek: DayOfWeek.values()){
            System.out.println(dayOfWeek.getValue()+ " " +dayOfWeek);
        }
        ArrayList<DayOfWeek> serviceDays = new ArrayList<>();
        char continueFlag = 'n';
        do{
            int option = 1;
            do{
                System.out.print("Enter your option: ");
                option = sc.nextInt();
                sc.nextLine();
                if(option < 1 || option > 7){
                    System.out.println("Invalid option");
                    System.out.println("Enter value within [1,7]");
                }
            }while (option < 1 || option > 7);

            DayOfWeek dayOfWeek = DayOfWeek.of(option);
            if(serviceDays.contains(dayOfWeek)){
                System.out.println("The day is already present");
            }
            else{
                serviceDays.add(dayOfWeek);
            }
            System.out.print("Do you want to add more service days? y/n: ");
            continueFlag = sc.nextLine().charAt(0);
        }while (continueFlag == 'y' || continueFlag == 'Y');
        //service days
        Validation validation = adminSystem.setServiceDays(adminAccount, train, serviceDays);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("Service days cannot be set");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return false;
        }
        return true;
    }
    private static boolean createTrainTimeTable(AdminAccount adminAccount, Train train){
        System.out.println("-----First Station-----");
        Station firstStation = getStation(adminAccount);

        System.out.println("Time of Arrival to first station:");
        LocalTime timeOfArrival = getTime();

        System.out.print("Halt in Minutes: ");
        int haltInMinutes = sc.nextInt(); sc.nextLine();
        Validation validation = adminSystem.initialInsertTimeTable(adminAccount, train, firstStation, timeOfArrival, haltInMinutes);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Record cannot be inserted-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return false;
        }
        System.out.println("Record inserted successfully");
        char insertionFlag = 'y';
        do{
            System.out.println("-----Next Station-----");
            Station nextStation = getStation(adminAccount);

            System.out.print("Halt in Minutes: ");
            haltInMinutes = sc.nextInt(); sc.nextLine();

            System.out.print("Distance to this station: ");
            int distance = sc.nextInt(); sc.nextLine();

            validation = adminSystem.insertLastTimeTable(adminAccount, train, nextStation,haltInMinutes, distance);
            if(adminSystem.getErrorList(validation).size() != 0){
                System.out.println("-----Record cannot be inserted-----");
                validationResult(adminSystem.getErrorList(validation));
                System.out.println("-----Please try again-----");
            }
            else{
                System.out.println("Record inserted successfully");
            }
            System.out.print("Add more records? y/n: ");
            insertionFlag = sc.nextLine().charAt(0);
        }while (insertionFlag == 'y' || insertionFlag == 'Y');
        System.out.println("Train, Coach, Service days and Time table are created successfully");
        System.out.println("Train Details are set and accessible to the users");
        System.out.println("------------------------------------------------------------------------------------");
        printTrainProperties(adminAccount, train);
        return true;
    }
    //admin function 3. edit timetable
    private static void editTimeTable(AdminAccount adminAccount){
        char editTimeTableFlag = 'y';
        do{
            System.out.println("-----Editing Time Table-----");
            System.out.println("1.Insert into time table");
            System.out.println("2.Delete from time table");
            System.out.print("Enter your option: ");
            int editingChoice = sc.nextInt(); sc.nextLine();
            switch (editingChoice) {
                case 1 -> {
                    System.out.println("-----Insertion-----");
                    insertTimeTable(adminAccount);
                }
                case 2 -> {
                    System.out.println("-----Deletion-----");
                    deleteTimeTable(adminAccount);
                }
                default -> System.out.println("Invalid Option");
            }
            System.out.print("Do you want to continue editing the time table (y/n): ");
            editTimeTableFlag = sc.nextLine().charAt(0);
        }while(editTimeTableFlag == 'y');//write

    }
    private static void insertTimeTable(AdminAccount adminAccount){
        System.out.println("-----Inserting into Time Table-----");
        System.out.println("1.Insert First");
        System.out.println("2.Insert Middle");
        System.out.println("3.Insert Last");
        System.out.print("Enter your option: ");
        int insertChoice = sc.nextInt(); sc.nextLine();
        switch (insertChoice) {
            case 1 -> { //insert first
                System.out.println("-----Initial Insert-----");
                insertFirst(adminAccount);
            }
            case 2 -> {//insert middle
                System.out.println("-----Insert Middle-----");
                insertMiddle(adminAccount);
            }
            case 3 -> {//insert last
                System.out.println("-----Insert Last-----");
                insertLast(adminAccount);
            }
            default -> System.out.println("Invalid Option");
        }
    }
    private static void insertFirst(AdminAccount adminAccount){
        //train
        System.out.println("Choose the train: ");
        ArrayList<Train> listOfTrains = adminSystem.getTrainsList();
        Train trainToInsert = getTrain(listOfTrains, adminAccount);

        //new station
        System.out.println("-----New Station-----");
        Station newStation = getStation(adminAccount);
        System.out.println("Time of arrival to first station: ");
        LocalTime timeOfArrivalNewStation = getTime();
        System.out.print("Halt in Minutes: ");
        int haltInMinutesNewStation = sc.nextInt(); sc.nextLine();
        System.out.print("Distance to next station: ");
        int distanceNextStation = sc.nextInt(); sc.nextLine();
        Validation validation = adminSystem.insertFirstTimeTable(adminAccount, trainToInsert, newStation, timeOfArrivalNewStation, haltInMinutesNewStation, distanceNextStation);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Record cannot be inserted-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("Record could not be inserted");
            System.out.println("-----Please try again-----");
            return;
        }
        System.out.println("Record inserted successfully");
        printTrainTimeTable(adminAccount, trainToInsert);
    }

    private static void insertMiddle(AdminAccount adminAccount){
        //train
        System.out.println("Choose the train: ");
        ArrayList<Train> listOfTrains = adminSystem.getTrainsList();
        Train trainToInsert = getTrain(listOfTrains, adminAccount);
        //new station
        System.out.println("-----New Station-----");
        Station newStation = getStation(adminAccount);

        System.out.print("Halt in Minutes: ");
        int haltInMinutesNewStation = sc.nextInt(); sc.nextLine();
        System.out.print("Distance to new station: ");
        int distanceNewStation = sc.nextInt(); sc.nextLine();

        //previous station name:
        System.out.println("-----Previous Station-----");
        Station prevStation = getStation(adminAccount);

        //distance to next station:
        System.out.print("Distance to next station: ");
        int distanceToNextStation = sc.nextInt(); sc.nextLine();
        Validation validation = adminSystem.insertMiddleTimeTable(adminAccount, trainToInsert, newStation, distanceNewStation, haltInMinutesNewStation, prevStation, distanceToNextStation);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Record cannot be inserted-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return;
        }
        System.out.println("Record inserted successfully");
        printTrainTimeTable(adminAccount, trainToInsert);
    }
    private static void insertLast(AdminAccount adminAccount){
        //train
        System.out.println("Choose the train: ");
        ArrayList<Train> listOfTrains = adminSystem.getTrainsList();
        Train trainToInsert = getTrain(listOfTrains, adminAccount);

        //new station
        System.out.println("-----New Station-----");
        Station newStation = getStation(adminAccount);

        //halt in minutes
        System.out.print("Halt in Minutes: ");
        int haltInMinutesNewStation = sc.nextInt(); sc.nextLine();

        //distance to new station
        System.out.print("Distance to new station: ");
        int distanceNewStation = sc.nextInt(); sc.nextLine();
        Validation validation = adminSystem.insertLastTimeTable(adminAccount, trainToInsert, newStation, haltInMinutesNewStation, distanceNewStation);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Record cannot be inserted-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return;
        }
        System.out.println("Record inserted successfully");
        printTrainTimeTable(adminAccount, trainToInsert);
    }
    private static void deleteTimeTable(AdminAccount adminAccount){
        System.out.println("-----Deleting from Time Table-----");
        System.out.println("1.Delete First");
        System.out.println("2.Delete Middle");
        System.out.println("3.Delete Last");
        System.out.print("Enter your option: ");
        int deleteChoice = sc.nextInt(); sc.nextLine();
        switch (deleteChoice) {
            case 1 -> { // delete 1st
                System.out.println("-----Delete First-----");
                deleteFirst(adminAccount);
            }
            case 2 -> { // delete middle
                System.out.println("-----Delete Middle-----");
                deleteMiddle(adminAccount);
            }
            case 3 -> { // delete last
                System.out.println("-----Delete Last-----");
                deleteLast(adminAccount);
            }
            default -> System.out.println("Invalid Option");
        }
    }
    private static void deleteFirst(AdminAccount adminAccount){
        //train
        System.out.println("Choose the train: ");
        ArrayList<Train> listOfTrains = adminSystem.getTrainsList();
        Train trainToDelete = getTrain(listOfTrains, adminAccount);

        //arrival time to next station
        System.out.println("Time of arrival to next station: ");
        LocalTime timeOfArrivalNextStation = getTime();

        //halt at next station
        System.out.print("Halt at next station - in Minutes: ");
        int haltInMinutesNextStation = sc.nextInt(); sc.nextLine();

        Validation validation = adminSystem.deleteFirstTimeTable(adminAccount, trainToDelete, timeOfArrivalNextStation, haltInMinutesNextStation);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Record cannot be deleted-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return;
        }
        System.out.println("Record deleted successfully");
        printTrainTimeTable(adminAccount, trainToDelete);
    }
    private static void deleteMiddle(AdminAccount adminAccount){
        //train
        System.out.println("Choose the train: ");
        ArrayList<Train> listOfTrains = adminSystem.getTrainsList();
        Train trainToDelete = getTrain(listOfTrains, adminAccount);

        //station to delete
        System.out.println("-----Station To delete-----");
        Station deleteStation = getStation(adminAccount);

        //distance to next station
        System.out.print("Distance to next station: ");
        int distanceToNextStation = sc.nextInt(); sc.nextLine();
        Validation validation = adminSystem.deleteMiddleTimeTable( adminAccount, trainToDelete, deleteStation, distanceToNextStation);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Record cannot be deleted-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return;
        }
        System.out.println("Record deleted successfully");
        printTrainTimeTable(adminAccount, trainToDelete);
    }
    private static void deleteLast(AdminAccount adminAccount){
        //train
        System.out.println("Choose the train: ");
        ArrayList<Train> listOfTrains = adminSystem.getTrainsList();
        Train trainToDelete = getTrain(listOfTrains, adminAccount);

        Validation validation = adminSystem.deleteLastTimeTable(adminAccount, trainToDelete);
        if(adminSystem.getErrorList(validation).size() != 0){
            System.out.println("-----Record cannot be deleted-----");
            validationResult(adminSystem.getErrorList(validation));
            System.out.println("-----Please try again-----");
            return;
        }
        System.out.println("Record deleted successfully");
        printTrainTimeTable(adminAccount, trainToDelete);
    }
    //getters
    private static String getDate(){
        System.out.print("Date: ");
        int date = sc.nextInt();
        System.out.print("Month: ");
        int month = sc.nextInt();
        System.out.print("Year: ");
        int year = sc.nextInt();
        sc.nextLine();
        return date + "/" + month + "/" + year;
    }
    private static Gender getGender(){
        Gender[] genderList = Gender.values();
        for(int index = 0; index < genderList.length; index++){
            System.out.println((index+1)+"."+genderList[index]);
        }
        System.out.print("Enter your Option: ");
        int option = sc.nextInt(); sc.nextLine();

        do{
            if(option > genderList.length){
                System.out.println("Invalid Option");
                System.out.println("Enter correct option [1,3]");
                System.out.print("Enter your Option: ");
                option = sc.nextInt(); sc.nextLine();
            }
        }while (option > genderList.length);

        return genderList[option-1];
    }
    private static Station getStation(Account account){
        System.out.println("Stations List: ");
        for (int index = 0; index < adminSystem.getStationList().size(); index++) {
            Station station = adminSystem.getStationList().get(index);
            String stationName;
            if(account instanceof UserAccount userAccount){
                stationName = userSystem.getStationName(userAccount, station);
            }
            else {
                AdminAccount adminAccount = (AdminAccount) account;
                stationName = adminSystem.getStationName(adminAccount,station);
            }
            System.out.println((index + 1) +" "+ stationName );
        }
        System.out.print("Enter your Option: ");
        int stationIndex = sc.nextInt(); sc.nextLine();
        do{
            if (stationIndex > adminSystem.getStationList().size()) {
                System.out.println("Invalid Option");
                System.out.println("Enter correct option");
                System.out.print("Enter your Option: ");
                stationIndex = sc.nextInt(); sc.nextLine();
            }
        }while (stationIndex > adminSystem.getStationList().size());
        return adminSystem.getStationList().get(stationIndex - 1);
    }
    private static Train getTrain(ArrayList<Train> listOfTrains, Account account){
        System.out.println("Trains List: ");
        for (int index = 0; index < listOfTrains.size(); index++ ){
            String trainName;
            if(account instanceof UserAccount userAccount){
                trainName = userSystem.getTrainName(userAccount, listOfTrains.get(index));
            }
            else {
                AdminAccount adminAccount = (AdminAccount) account;
                trainName = adminSystem.getTrainName(adminAccount, listOfTrains.get(index));
            }
            System.out.println((index+1)+" "+trainName);
        }
        System.out.print("Enter your Option: ");
        int option = sc.nextInt(); sc.nextLine();
        do{
            if (option > listOfTrains.size()) {
                System.out.println("Invalid Option");
                System.out.println("Enter Correct Option");
                System.out.print("Enter your Option: ");
                option = sc.nextInt(); sc.nextLine();
            }
        }while (option > listOfTrains.size());

        return listOfTrains.get(option-1);
    }
    private static Seat.Quota getQuota(){
        Seat.Quota[] quotas = Seat.Quota.values();
        for(int index = 0; index < quotas.length; index++){
            System.out.println((index+1)+"."+quotas[index]);
        }
        System.out.print("Enter your Option: ");
        int option = sc.nextInt(); sc.nextLine();
        do{
            if(option > quotas.length){
                System.out.println("Invalid Option");
                System.out.println("Enter Correct Option");
                System.out.print("Enter your Option: ");
                option = sc.nextInt(); sc.nextLine();
            }
        }while (option > quotas.length);

        return quotas[option-1];
    }
    private static Coach.CoachClass getCoachClass(){
        Coach.CoachClass[] coachClasses = Coach.CoachClass.values();
        for(int index = 0; index < coachClasses.length; index++){
            System.out.println((index+1)+"."+coachClasses[index]);
        }
        System.out.print("Enter your Option: ");
        int option = sc.nextInt(); sc.nextLine();

        do{
            if(option > coachClasses.length){
                System.out.println("Invalid Option");
                System.out.println("Enter Correct Option");
                System.out.print("Enter your Option: ");
                option = sc.nextInt(); sc.nextLine();
            }
        }while (option > coachClasses.length);

        return coachClasses[option-1];
    }
    private static Station.StationType getStationType(){
        Station.StationType[] stationTypes = Station.StationType.values();
        for(int index = 0; index < stationTypes.length; index++){
            System.out.println(index+1+" "+stationTypes[index]);
        }
        System.out.print("Enter your option: ");
        int option = sc.nextInt(); sc.nextLine();
        do{
            if(option > stationTypes.length){
                System.out.println("Invalid Option");
                System.out.println("Enter Correct Option");
                System.out.print("Enter your Option: ");
                option = sc.nextInt(); sc.nextLine();
            }
        }while (option > stationTypes.length);
        return stationTypes[option-1];
    }
    private static LocalTime getTime(){
        int hour = 0;
        do {
            System.out.print("Hour [0,23]: ");
            hour = sc.nextInt(); sc.nextLine();
            if(hour < 0 || hour > 23){
                System.out.println("Invalid Hour");
                System.out.println("Please enter correct value");
            }
        }while(hour < 0 || hour > 23);
        int minute = 0;
        do {
            System.out.print("Minute [0,59]: ");
            minute = sc.nextInt(); sc.nextLine();
            if(minute < 0 || minute > 59){
                System.out.println("Invalid minute");
                System.out.println("Please enter correct value");
            }
        }while(minute < 0 || minute > 59);

        return LocalTime.of(hour, minute);
    }
    private static void printTrainTimeTable(AdminAccount adminAccount, Train train){
        System.out.println("-----Train Time Table-----");
        ArrayList<TimeTableRecord> trainTimeTable = adminSystem.getTrainsTimeTable(train);
        System.out.printf("%25s %25s %25s %25s %25s %25s %25s\n", "Train Name","Halt in Minutes","Distance in km","Station code", "Arrival", "Departure", "Day");
        for (TimeTableRecord record: trainTimeTable){
            System.out.printf("%25s %25s %25s %25s %25s %25s %25s\n", adminSystem.getTrainName(adminAccount, train), adminSystem.getHaltInMinutes(adminAccount, record), adminSystem.getDistancekm(adminAccount, record), adminSystem.getStationCode(adminAccount, adminSystem.getStation(adminAccount, record)),
                    adminSystem.getArrival(adminAccount, record), adminSystem.getDeparture(adminAccount, record),   adminSystem.getDay(adminAccount, record) );
        }
        System.out.println();

    }
    private static void printTrain(UserAccount userAccount, ArrayList<Train> listOfTrains, Station fromStation, Station toStation, LocalDate dateOfTravel){
        System.out.println("-----Trains Details-----");
        System.out.printf("%35s %35s %35s %35s %35s\n", "Train Number", "Train Name", "Arrival to " + userSystem.getStationName(userAccount, fromStation), "Departure from " + userSystem.getStationName(userAccount, fromStation), "Arrival to " + userSystem.getStationName(userAccount, toStation) );

        for (Train train : listOfTrains) {
            LocalDate dateTrainStarts = dateOfTravel.minusDays(userSystem.getDay(userAccount, train, fromStation));
            DayOfWeek dayTrainStarts = dateTrainStarts.getDayOfWeek();
            int minutesUntilDeparture = (userSystem.getDay(userAccount, train, fromStation) * 24 * 60) +
                    (userSystem.getArrivalTime(userAccount, train, fromStation).getHour() * 60) +
                    (userSystem.getArrivalTime(userAccount, train, fromStation).getMinute()) +
                    (userSystem.getHaltInMinute(userAccount, train, fromStation));
            int departureDay = (int) Math.floor((double) (minutesUntilDeparture) / (24 * 60));
            System.out.printf("%35s %35s %35s %35s %35s\n", userSystem.getTrainNumber(userAccount, train), userSystem.getTrainName(userAccount, train),
                    userSystem.getArrivalTime(userAccount, train, fromStation) + " " + dateTrainStarts.plusDays(userSystem.getDay(userAccount, train, fromStation)) + " " + dayTrainStarts.plus(userSystem.getDay(userAccount, train, fromStation)),
                    userSystem.getDepartureTime(userAccount, train, fromStation) + " " + dateTrainStarts.plusDays(departureDay) + " " + dayTrainStarts.plus(departureDay),
                    userSystem.getArrivalTime(userAccount, train, toStation) + " " + dateTrainStarts.plusDays(userSystem.getDay(userAccount, train, toStation)) + " " + dayTrainStarts.plus(userSystem.getDay(userAccount, train, toStation)));//day
        }
    }
    private static void printTicket(Ticket ticket, UserAccount userAccount){
        System.out.println("-----Ticket Summary-----");
        System.out.printf("\n%35s %35s %35s %35s %35s\n", "pnrNumber", "Train Name", "Train Number", "Quota", "dateTimeOfBooking");
        Train train = userSystem.getTrain(userAccount, ticket);
        System.out.printf("%35s %35s %35s %35s %35s\n", userSystem.getPnrNumber(userAccount, ticket), userSystem.getTrainName(userAccount, train), userSystem.getTrainNumber(userAccount, train), userSystem.getQuota(userAccount, ticket), userSystem.getDateTimeOfBooking(userAccount, ticket));
        System.out.printf("\n%35s %35s %35s %35s %35s\n", "coachClass", "fromPlace", "toPlace", "dateOfBoarding", "scheduledDeparture");
        System.out.printf("%35s %35s %35s %35s %35s\n",userSystem.getCoachClass(userAccount, ticket), userSystem.getStationName(userAccount,userSystem.getFromStation(userAccount, ticket)), userSystem.getStationName(userAccount,userSystem.getToStation(userAccount, ticket)), userSystem.getDateOfBoarding(userAccount,ticket), userSystem.getScheduledDeparture(userAccount, ticket));
        System.out.printf("\n%35s %35s %35s %35s\n", "scheduledArrival","passengerMobileNo", "travelDistance", "ticketFare");
        System.out.printf("%35s %35s %35s %35s\n", userSystem.getScheduledArrival(userAccount, ticket), userSystem.getPassengerMobileNo(userAccount, ticket), userSystem.getTravelDistance(userAccount, ticket), userSystem.getTicketFare(userAccount, ticket));

        System.out.println("-----Passenger Details-----");
        for(PassengerDetails passengerDetails: userSystem.getPassengerList(userAccount, ticket)){
            System.out.printf("\n%35s %35s %35s %35s %35s %35s %35s %35s\n", "passengerNumber","Name", "Age", "Gender", "Coach Name", "Seat Number", "Seat Type", "PNR Status");
            if(userSystem.getSeat(userAccount, passengerDetails) instanceof FirstClassSeat seat){
                FirstClassCoach coach = (FirstClassCoach) userSystem.getCoach(userAccount, passengerDetails);
                System.out.printf("%35s %35s %35s %35s %35s %35s %35s %35s\n",userSystem.getPassengerNumber(userAccount, passengerDetails), userSystem.getName(userAccount, passengerDetails), userSystem.getAge(userAccount, passengerDetails), userSystem.getGender(userAccount, passengerDetails), userSystem.getCoachName(userAccount,coach), userSystem.getSeatNumber(userAccount, seat), userSystem.getSeatType(userAccount, seat), userSystem.getPnrStatus(userAccount, passengerDetails));
            }
            if(userSystem.getSeat(userAccount, passengerDetails) instanceof SleeperSeat seat){
                SleeperCoach coach = (SleeperCoach) userSystem.getCoach(userAccount, passengerDetails);
                System.out.printf("%35s %35s %35s %35s %35s %35s %35s %35s\n",userSystem.getPassengerNumber(userAccount, passengerDetails), userSystem.getName(userAccount, passengerDetails), userSystem.getAge(userAccount, passengerDetails), userSystem.getGender(userAccount, passengerDetails), userSystem.getCoachName(userAccount,coach), userSystem.getSeatNumber(userAccount, seat), userSystem.getSeatType(userAccount, seat), userSystem.getPnrStatus(userAccount, passengerDetails));
            }
            if(userSystem.getSeat(userAccount, passengerDetails) instanceof SecondSittingSeat seat){
                SecondSittingCoach coach = (SecondSittingCoach) userSystem.getCoach(userAccount, passengerDetails);
                System.out.printf("%35s %35s %35s %35s %35s %35s %35s %35s\n",userSystem.getPassengerNumber(userAccount, passengerDetails), userSystem.getName(userAccount, passengerDetails), userSystem.getAge(userAccount, passengerDetails), userSystem.getGender(userAccount, passengerDetails), userSystem.getCoachName(userAccount,coach), userSystem.getSeatNumber(userAccount, seat), userSystem.getSeatType(userAccount, seat), userSystem.getPnrStatus(userAccount, passengerDetails));
            }
            if(userSystem.getSeat(userAccount, passengerDetails) == null){
                System.out.printf("%35s %35s %35s %35s %35s %35s %35s %35s\n",userSystem.getPassengerNumber(userAccount, passengerDetails), userSystem.getName(userAccount, passengerDetails), userSystem.getAge(userAccount, passengerDetails), userSystem.getGender(userAccount, passengerDetails), "NA", "NA", "NA", userSystem.getPnrStatus(userAccount, passengerDetails));
            }
        }
    }
    private static void printTrainProperties(AdminAccount adminAccount, Train train){
        System.out.println("-----Train Properties Summary-----");
        ArrayList<TimeTableRecord> trainTimeTable = adminSystem.getTrainTimeTable(adminAccount, train);
        int coachCount = adminSystem.getFirstClassCoaches(adminAccount, train).size() +
        adminSystem.getSleeperCoaches(adminAccount, train).size() +
        adminSystem.getSecondSittingCoaches(adminAccount, train).size();
        System.out.printf("%35s %35s %35s %35s %35s\n","Train Number", "Train Name", "Speed(km/hr)", "Total Distance", "From Station");
        System.out.printf("%35s %35s %35s %35s %35s\n", adminSystem.getTrainNumber(adminAccount, train), adminSystem.getTrainName(adminAccount, train),
                adminSystem.getTrainSpeed(adminAccount, train), adminSystem.getDistancekm(adminAccount, trainTimeTable.get(trainTimeTable.size()-1)),
                adminSystem.getStationName(adminAccount, adminSystem.getStation(adminAccount, trainTimeTable.get(0)) ) );
        System.out.printf("%35s %35s %35s %35s %35s\n","To Station", "Coaches Count", "First Class Coach Count", "Sleeper Coach Count", "Second Sitting Coach Count");
        System.out.printf("%35s %35s %35s %35s %35s\n",
                adminSystem.getStationName(adminAccount, adminSystem.getStation(adminAccount, trainTimeTable.get(trainTimeTable.size()-1))),
                coachCount,
                adminSystem.getFirstClassCoaches(adminAccount, train).size(),
                adminSystem.getSleeperCoaches(adminAccount, train).size(),
                adminSystem.getSecondSittingCoaches(adminAccount, train).size());

        System.out.println("Service days: "+adminSystem.getServiceDays(adminAccount, train));
        printTrainTimeTable(adminAccount, train);

    }
    private static void validationResult(ArrayList<Validation.Error> errorList){
        for(Validation.Error error : errorList){
            System.out.println(error);
        }
    }
    private static void initializer(){
        //admin
        adminSystem.createAdminAccount("admin@irctc.com","admin", "Admin","23/10/1998", "9445687032", "xxx", Gender.FEMALE);
        List<Object> objectList = adminSystem.login("admin@irctc.com","admin");
        Validation validation = (Validation) objectList.get(0);
        AdminAccount adminAccount = (AdminAccount) objectList.get(1);
        validationResult(adminSystem.getErrorList(validation));
        if(adminSystem.getErrorList(validation).size() == 0){

            //create trains
            List<Object> kovaiExpressList = adminSystem.createTrain(adminAccount,"KOVAI EXPRESS", 50, 15,15,
                    15, 5,3,2,25);
            List<Object> yercaudExpressList = adminSystem.createTrain(adminAccount,"YERCAUD EXPRESS", 60,15,15,
                    15, 5,3,2,25);
            List<Object> westCoastExpressList = adminSystem.createTrain(adminAccount,"WEST COAST EXPRESS", 40,15, 15,
                    15, 5,3,2,25);

            Train kovaiExpress = (Train) kovaiExpressList.get(1);
            Train yercaudExpress = (Train) yercaudExpressList.get(1);
            Train westCoastExpress = (Train) westCoastExpressList.get(1);

            //stations
            List<Object> walajahRoadJunction = adminSystem.createStation(adminAccount, "Walajah Road Junction","WJR","xxx", Station.StationType.JUNCTION);
            List<Object> ambur = adminSystem.createStation(adminAccount, "Ambur","AB","xxx", Station.StationType.TERMINAL);
            List<Object> chennaiCentral = adminSystem.createStation(adminAccount, "Chennai Central","MAS","xxx", Station.StationType.CENTRAL);
            List<Object> arakkonam = adminSystem.createStation(adminAccount, "Arakkonam","AJJ","xxx", Station.StationType.TERMINAL);
            List<Object> katpadiJunction = adminSystem.createStation(adminAccount, "Katpadi Junction","KPD","xxx", Station.StationType.TERMINAL);

            List<Object> jolarpettai = adminSystem.createStation(adminAccount, "Jolarpettai","JTJ","xxx", Station.StationType.TERMINAL);
            List<Object> tirupatturJunction = adminSystem.createStation(adminAccount, "Tirupattur Junction","TPT","xxx", Station.StationType.JUNCTION);
            List<Object> morappur = adminSystem.createStation(adminAccount, "Morappur","MAP","xxx", Station.StationType.TERMINAL);
            List<Object> bommidi = adminSystem.createStation(adminAccount, "Bommidi","BQI","xxx", Station.StationType.TERMINAL);
            List<Object> salemJunction = adminSystem.createStation(adminAccount, "Salem Junction","SA","xxx", Station.StationType.JUNCTION);

            List<Object> erodeJunction = adminSystem.createStation(adminAccount, "Erode Junction","ED","xxx", Station.StationType.JUNCTION);
            List<Object> tiruppur = adminSystem.createStation(adminAccount, "Tiruppur","TUP","xxx", Station.StationType.TERMINAL);
            List<Object> coimbatoreJunction = adminSystem.createStation(adminAccount, "Coimbatore Junction","CBE","xxx", Station.StationType.JUNCTION);
            List<Object> podanurJunction = adminSystem.createStation(adminAccount, "Podanur Junction","PTJ","xxx", Station.StationType.JUNCTION);
            List<Object> palakkad = adminSystem.createStation(adminAccount, "Palakkad","PGT","xxx", Station.StationType.TERMINAL);

            List<Object> ottappalam = adminSystem.createStation(adminAccount, "Ottappalam","OTP","xxx", Station.StationType.TERMINAL);
            List<Object> shoranurJunction = adminSystem.createStation(adminAccount, "Shoranur Junction","SRR","xxx", Station.StationType.JUNCTION);
            List<Object> kuttippuram = adminSystem.createStation(adminAccount, "Kuttippuram","KTU","xxx", Station.StationType.TERMINAL);
            List<Object> tirur = adminSystem.createStation(adminAccount, "Tirur","TIR","xxx", Station.StationType.TERMINAL);
            List<Object> kozhikode = adminSystem.createStation(adminAccount, "Kozhikode","CLT","xxx", Station.StationType.TERMINAL);

            List<Object> vadakara = adminSystem.createStation(adminAccount, "Vadakara","BDJ","xxx", Station.StationType.TERMINAL);
            List<Object> thalassery = adminSystem.createStation(adminAccount, "Thalassery","TLY","xxx", Station.StationType.TERMINAL);
            List<Object> kannur = adminSystem.createStation(adminAccount, "Kannur","CAN","xxx", Station.StationType.TERMINAL);
            List<Object> kannapuram = adminSystem.createStation(adminAccount, "Kannapuram","KPQ","xxx", Station.StationType.TERMINAL);
            List<Object> payyanur = adminSystem.createStation(adminAccount, "Payyanur","PAY","xxx", Station.StationType.TERMINAL);

            List<Object> charvattur = adminSystem.createStation(adminAccount, "Charvattur","CHV","xxx", Station.StationType.TERMINAL);
            List<Object> nileshwar = adminSystem.createStation(adminAccount, "Nileshwar","NLE","xxx", Station.StationType.TERMINAL);
            List<Object> kanhangad = adminSystem.createStation(adminAccount, "Kanhangad","KZE","xxx", Station.StationType.TERMINAL);
            List<Object> kasaragod = adminSystem.createStation(adminAccount, "Kasaragod","KGQ","xxx", Station.StationType.TERMINAL);
            List<Object> mangaloreCentral = adminSystem.createStation(adminAccount, "Mangalore Central","MAQ","xxx", Station.StationType.CENTRAL);

            List<Object> perambur = adminSystem.createStation(adminAccount, "Perambur","PER","xxx", Station.StationType.TERMINAL);
            List<Object> trivellore = adminSystem.createStation(adminAccount, "Trivellore","TRL","xxx", Station.StationType.TERMINAL);
            List<Object> sholinghur = adminSystem.createStation(adminAccount, "Sholinghur","SHU","xxx", Station.StationType.TERMINAL);
            List<Object> gudiyattam = adminSystem.createStation(adminAccount, "Gudiyattam","GYM","xxx", Station.StationType.TERMINAL);
            List<Object> vaniyambadi = adminSystem.createStation(adminAccount, "Vaniyambadi","VN","xxx", Station.StationType.TERMINAL);

            List<Object> buddireddippati = adminSystem.createStation(adminAccount, "Buddireddippati","BDY","xxx", Station.StationType.TERMINAL);
            List<Object> sankaridrug = adminSystem.createStation(adminAccount, "Sankaridrug","SGE","xxx", Station.StationType.TERMINAL);

            //service days
            ArrayList<DayOfWeek> serviceDays = new ArrayList<>();
            serviceDays.add(DayOfWeek.MONDAY);
            serviceDays.add(DayOfWeek.TUESDAY);
            serviceDays.add(DayOfWeek.WEDNESDAY);
            serviceDays.add(DayOfWeek.THURSDAY);
            serviceDays.add(DayOfWeek.FRIDAY);
            serviceDays.add(DayOfWeek.SATURDAY);
            serviceDays.add(DayOfWeek.SUNDAY);
            adminSystem.setServiceDays(adminAccount, yercaudExpress, serviceDays);
            adminSystem.setServiceDays(adminAccount, kovaiExpress, serviceDays);
            adminSystem.setServiceDays(adminAccount, westCoastExpress, serviceDays);

            //timetable
            //yercaud
            adminSystem.initialInsertTimeTable(adminAccount, yercaudExpress, (Station) chennaiCentral.get(1), LocalTime.of(22,0),40);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)perambur.get(1),1, 6);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)trivellore.get(1),1, 42);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)arakkonam.get(1),2, 69);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)sholinghur.get(1),1, 90);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)walajahRoadJunction.get(1),1, 105);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)katpadiJunction.get(1),2, 130);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)gudiyattam.get(1),1, 155);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)ambur.get(1),1, 182);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)vaniyambadi.get(1),1, 198);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)jolarpettai.get(1),2, 214);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)tirupatturJunction.get(1),1, 221);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)morappur.get(1),1, 268);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)buddireddippati.get(1),1, 280);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)bommidi.get(1),1, 290);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)salemJunction.get(1),3, 334);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)sankaridrug.get(1),1, 375);
            adminSystem.insertLastTimeTable(adminAccount, yercaudExpress, (Station)erodeJunction.get(1),60, 396);

            //kovai
            adminSystem.initialInsertTimeTable(adminAccount, kovaiExpress, (Station)chennaiCentral.get(1), LocalTime.of(6,0),15);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)arakkonam.get(1),2, 69);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)walajahRoadJunction.get(1),1, 105);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)katpadiJunction.get(1),2, 130);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)ambur.get(1),1, 182);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)jolarpettai.get(1),2, 214);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)salemJunction.get(1),3, 334);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)erodeJunction.get(1),3, 396);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)tiruppur.get(1),2, 446);
            adminSystem.insertLastTimeTable(adminAccount, kovaiExpress, (Station)coimbatoreJunction.get(1),60, 496);

            //west coast
            adminSystem.initialInsertTimeTable(adminAccount, westCoastExpress, (Station)chennaiCentral.get(1), LocalTime.of(11,0),30);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)arakkonam.get(1),2, 69);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)katpadiJunction.get(1),2, 130);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)jolarpettai.get(1),2, 214);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)tirupatturJunction.get(1),1, 268);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)bommidi.get(1),1, 290);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)salemJunction.get(1),5, 334);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)erodeJunction.get(1),5, 396);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)tiruppur.get(1),2, 446);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)coimbatoreJunction.get(1),5, 497);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)podanurJunction.get(1),1, 503);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)palakkad.get(1),5, 551);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)ottappalam.get(1),1, 583);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)shoranurJunction.get(1),10, 595);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)kuttippuram.get(1),1, 625);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)tirur.get(1),1, 640);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)kozhikode.get(1),5, 681);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)vadakara.get(1),1, 728);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)thalassery.get(1),1, 728);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)kannur.get(1),5, 771);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)kannapuram.get(1),1, 785);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)payyanur.get(1),1, 804);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)charvattur.get(1),1, 819);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)nileshwar.get(1),1, 824);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)kanhangad.get(1),1, 833);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)kasaragod.get(1),1, 856);
            adminSystem.insertLastTimeTable(adminAccount, westCoastExpress, (Station)mangaloreCentral.get(1),60, 902);

            //coach details
            adminSystem.createCoachDetails(adminAccount,yercaudExpress,4,24,75.0f,12,
                    80,75.0f,2,108,75.0f);
            adminSystem.createCoachDetails(adminAccount,kovaiExpress,6,24,75.0f,12,
                    80,75.0f,2,108,75.0f);
            adminSystem.createCoachDetails(adminAccount,westCoastExpress,4,24,75.0f,14,
                    80,75.0f,4,108,75.0f);
            printTrainTimeTable(adminAccount, kovaiExpress);
            printTrainTimeTable(adminAccount, yercaudExpress);
            printTrainTimeTable(adminAccount, westCoastExpress);

            boolean status = adminSystem.logout(adminAccount);
        }
        //user
        validation = userSystem.createUserAccount("user@gmail.com","user","User","30/1/1999","9000090000","xxx", Gender.FEMALE,"it");
        validationResult(adminSystem.getErrorList(validation));
    }

}
