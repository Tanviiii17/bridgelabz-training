package com.capgemini.training.builtinfunctions.datetime;

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class TimeZoneDisplay {

    public static void displayTime(String zoneName, String zoneId) {
        ZonedDateTime currentTime = ZonedDateTime.now(ZoneId.of(zoneId));

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println(zoneName + ": "
                + currentTime.format(formatter));
    }

    public static void main(String[] args) {
        System.out.println("Current Time in Different Time Zones");

        displayTime("GMT", "GMT");
        displayTime("IST", "Asia/Kolkata");
        displayTime("PST/Pacific Time", "America/Los_Angeles");
    }
}