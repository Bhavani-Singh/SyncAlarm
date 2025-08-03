package com.bhavanisingh.alarmclock;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class SemaAlarmClock {

    private List<Alarm> alarms = new ArrayList<>();

    private Semaphore vacantSeats = new Semaphore(5);
    private Semaphore filledSeats = new Semaphore(0);

    public void pushAlarm(Alarm alarm) {
        try {
            vacantSeats.acquire(); // vacantSeats - 1

            if(alarm.getDateTime().isAfter(LocalDateTime.now())) {
                alarms.add(alarm);
                filledSeats.release(); // filledSeats + 1
            }
        }
        catch (Exception ex) {
            // ignored
        }
    }

    public void startAlarm() {
        try {

            filledSeats.acquire();
            for(int i = 0; i < alarms.size(); i++) {
                final int index = i;

                Alarm alarm = alarms.get(i);

                if(alarm.getDateTime().isAfter(LocalDateTime.now())
                    || alarm.getDateTime().isEqual(LocalDateTime.now())) {
                    System.out.println("Alarm Trigged: " + alarm.getReminder());
                    alarms.remove(i);

                    vacantSeats.release();
                }

            }
        }
        catch (Exception ex) {
            // ignored
        }
    }
}
