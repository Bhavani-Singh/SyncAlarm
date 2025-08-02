package com.bhavanisingh.alarmclock;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {

        AlarmClock alarmClock = new AlarmClock();
        for(int i = 0; i < 10; i++) {
            final int index = i;
            new Thread(() -> {
                Alarm alarm = new Alarm(LocalDateTime.now().plusSeconds(10 + index), "Alarm" + index);
                alarmClock.pushAlarm(alarm);
            }).start();
        }

        try {
            while(true) {
                alarmClock.startAlarm();
                Thread.sleep(1000);
            }
        }
        catch(Exception ex) {
            // ignored
        }

        assertTrue(true);
    }
}
