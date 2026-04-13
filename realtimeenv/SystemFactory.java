package com.realtimeenv;

import com.ticketbookingsystem.AdminSystem;
import com.ticketbookingsystem.AdminSystemInterface;
import com.ticketbookingsystem.UserSystem;
import com.ticketbookingsystem.UserSystemInterface;

class SystemFactory {
    static AdminSystemInterface createAdminSystem(){
        return new AdminSystem();
    }
    static UserSystemInterface createUserSystem(){
        return new UserSystem();
    }
}
