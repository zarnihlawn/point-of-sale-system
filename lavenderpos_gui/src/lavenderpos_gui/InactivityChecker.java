/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui;

/**
 *
 * @author zarnihlawn
 */
import java.util.Timer;
import java.util.TimerTask;

public class InactivityChecker {
    private static final int INACTIVITY_TIMEOUT = 5000; 
    private Timer timer;

    public InactivityChecker() {
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("5 minutes of inactivity detected!");
            }
        }, INACTIVITY_TIMEOUT);
    }

    public void userIsActive() {
        // Cancel the timer when the user is active
        timer.cancel();
        // Restart the timer
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                
                System.out.println("5 minutes of inactivity detected!");
                
            }
        }, INACTIVITY_TIMEOUT);
    }
}