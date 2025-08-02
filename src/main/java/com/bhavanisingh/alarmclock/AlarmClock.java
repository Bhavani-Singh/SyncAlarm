package com.bhavanisingh.alarmclock;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AlarmClock {
    private List<Alarm> alarms = new ArrayList<>();
    private final int MAX_SIZE = 5;

    public void pushAlarm(Alarm alarm) {
        // this method is accessing the shared resource i.e., alarm
        synchronized(this) {
            while(alarms.size() == MAX_SIZE) {
                try {
                    wait();
                }
                catch(Exception ex) {
                    Thread.currentThread().interrupt();
                }
            }

            if(alarm.getDateTime().isAfter(LocalDateTime.now())) {
                alarms.add(alarm);
                notifyAll();
            }
        }
    }

    public void startAlarm() {
        // this method will also use the shared resources
        synchronized(this) {
            while(alarms.isEmpty()) {
                try {
                    wait();
                }
                catch(Exception ex) {
                    Thread.currentThread().interrupt();
                }
            }

            for(int i = 0; i < alarms.size(); i++) {
                Alarm alarm = alarms.get(i);

                if(alarm.getDateTime().isAfter(LocalDateTime.now()) ||
                    alarm.getDateTime().isEqual(LocalDateTime.now())) {

                    alarms.remove(i);

                    System.out.println("Alarm Triggered: " + alarm.getReminder());
                    notifyAll();
                }
            }
        }
    }
}
