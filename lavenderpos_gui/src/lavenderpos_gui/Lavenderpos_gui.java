/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui;

import lavenderpos_gui.JFrame.LoginFrame;
import lavenderpos_gui.JFrame.MainFrame;
import org.json.JSONObject;


/**
 *
 * @author zarni
 */
public class Lavenderpos_gui {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DatabaseLogic DB = new DatabaseLogic();
        boolean configExists = DB.checkConfigFileExists();


        if (configExists) {
            JSONObject user = DB.ReadUserConfiguration();
            String uStay = user.getString("uStay");
            if (uStay.equals("1")) {
                String page = "Profile";
                String Op = "Organization";
                System.out.println("1");
                MainFrame mainFrame = new MainFrame(page, Op);
                mainFrame.setVisible(true);
            } else {
                String Page = "Login";
                LoginFrame LoginFrame = new LoginFrame(Page);
                LoginFrame.setVisible(true);
            }
        } else {
            String Page = "Login";
            System.out.println("3");
            LoginFrame LoginFrame = new LoginFrame(Page);
            LoginFrame.setVisible(true);
        }

    }

}
