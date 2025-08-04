package labprograms;

import java.time.ZonedDateTime;
import java.time.ZoneId;

public class CurrentDateAndTime {
    public static void main(String[] args) {
        ZonedDateTime timeInIndia = ZonedDateTime.now(ZoneId.of( "Asia/Kolkata" ));
        System.out.println("Current time in India: " + timeInIndia);
    }
}
