/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui.Component;

/**
 *
 * @author zarni
 */
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

public class ToastNotification extends JDialog {

    private final int duration;
    private final Timer timer;

    public ToastNotification(String message, int duration) {
        this.duration = duration;

        JLabel label = new JLabel(message);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(300, 50));
        label.setForeground(Color.WHITE);
        label.setBackground(new Color(153, 153, 255)); 
        label.setOpaque(true);

        setUndecorated(true);
        getContentPane().add(label);
        pack();
        setLocationRelativeTo(null);

        timer = new Timer(duration, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    public void showToast() {
        setVisible(true);
        timer.setRepeats(false);
        timer.start();
    }

    public static void main(String[] args) {
        ToastNotification toast = new ToastNotification("Hello, world!", 2000);
        toast.showToast();
    }
}
