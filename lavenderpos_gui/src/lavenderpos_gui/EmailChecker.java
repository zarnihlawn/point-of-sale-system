/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 *
 * @author zarnihlawn
 */
public class EmailChecker {

    public boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\."
                + "[a-zA-Z0-9_+&*-]+)*@"
                + "(?:[a-zA-Z0-9-]+\\.)+[a-z"
                + "A-Z]{2,7}$";

        Pattern pat = Pattern.compile(emailRegex);
        Matcher mat = pat.matcher(email);

        return mat.matches();
    }

}
