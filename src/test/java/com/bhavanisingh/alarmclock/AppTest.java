package com.bhavanisingh.alarmclock;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.concurrent.Semaphore;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {

//        AlarmClock alarmClock = new AlarmClock();
        SemaAlarmClock alarmClock = new SemaAlarmClock();
        for(int i = 0; i < 10; i++) {
            final int index = i;
            new Thread(() -> {
                Alarm alarm = new Alarm(LocalDateTime.now().plusSeconds(20 + (index + 5)), "Alarm" + index);
                alarmClock.pushAlarm(alarm);
            }).start();

            new Thread(() -> {
                alarmClock.startAlarm();
            }).start();
        }

//        try {
//            while(true) {
//                alarmClock.startAlarm();
//                Thread.sleep(1000);
//            }
//        }
//        catch(Exception ex) {
//            // ignored
//        }

        assertTrue(true);
    }
}
