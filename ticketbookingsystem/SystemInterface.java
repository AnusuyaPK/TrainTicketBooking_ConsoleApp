package com.ticketbookingsystem;


import java.util.List;

public interface SystemInterface {
    List<Object> login(String emailID, String password);
    boolean logout(Account account);
}
