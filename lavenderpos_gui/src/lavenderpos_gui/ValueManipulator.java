/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui;

import com.toedter.calendar.JDateChooser;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import lavenderpos_gui.JFrame.LoginFrame;
import org.json.JSONObject;

/**
 *
 * @author zarni
 */
public class ValueManipulator {

    Font HeavyFont = null;
    Font BaseFont = null;
    Font TitleFont = null;
    Font TinyFont = null;
    Font NavFont = null;
    Font SideTitleFont = null;
    Font ButtonFont = null;

//   Data
    private String uID;
    private String uEmail;
    private String uPassword;
    private String uTheme;
    private String uLock;
    private String uStay;

    public String[] countryCodes = {
        "AF - Afghanistan (+93)",
        "AL - Albania (+355)",
        "DZ - Algeria (+213)",
        "AS - American Samoa (+1)",
        "AD - Andorra (+376)",
        "AO - Angola (+244)",
        "AI - Anguilla (+1)",
        "AQ - Antarctica (+0)",
        "AG - Antigua and Barbuda (+1)",
        "AR - Argentina (+54)",
        "AM - Armenia (+374)",
        "AW - Aruba (+297)",
        "AU - Australia (+61)",
        "AT - Austria (+43)",
        "AZ - Azerbaijan (+994)",
        "BS - Bahamas (+1)",
        "BH - Bahrain (+973)",
        "BD - Bangladesh (+880)",
        "BB - Barbados (+1)",
        "BY - Belarus (+375)",
        "BE - Belgium (+32)",
        "BZ - Belize (+501)",
        "BJ - Benin (+229)",
        "BM - Bermuda (+1)",
        "BT - Bhutan (+975)",
        "BO - Bolivia (+591)",
        "BA - Bosnia and Herzegovina (+387)",
        "BW - Botswana (+267)",
        "BR - Brazil (+55)",
        "BN - Brunei (+673)",
        "BG - Bulgaria (+359)",
        "BF - Burkina Faso (+226)",
        "BI - Burundi (+257)",
        "KH - Cambodia (+855)",
        "CM - Cameroon (+237)",
        "CA - Canada (+1)",
        "CV - Cape Verde (+238)",
        "KY - Cayman Islands (+1)",
        "CF - Central African Republic (+236)",
        "TD - Chad (+235)",
        "CL - Chile (+56)",
        "CN - China (+86)",
        "CX - Christmas Island (+61)",
        "CC - Cocos (Keeling) Islands (+61)",
        "CO - Colombia (+57)",
        "KM - Comoros (+269)",
        "CG - Congo (+242)",
        "CK - Cook Islands (+682)",
        "CR - Costa Rica (+506)",
        "CI - Côte d'Ivoire (+225)",
        "HR - Croatia (+385)",
        "CU - Cuba (+53)",
        "CW - Curaçao (+599)",
        "CY - Cyprus (+357)",
        "CZ - Czech Republic (+420)",
        "DK - Denmark (+45)",
        "DJ - Djibouti (+253)",
        "DM - Dominica (+1)",
        "DO - Dominican Republic (+1)",
        "EC - Ecuador (+593)",
        "EG - Egypt (+20)",
        "SV - El Salvador (+503)",
        "GQ - Equatorial Guinea (+240)",
        "ER - Eritrea (+291)",
        "EE - Estonia (+372)",
        "ET - Ethiopia (+251)",
        "FK - Falkland Islands (+500)",
        "FO - Faroe Islands (+298)",
        "FJ - Fiji (+679)",
        "FI - Finland (+358)",
        "FR - France (+33)",
        "GF - French Guiana (+594)",
        "PF - French Polynesia (+689)",
        "GA - Gabon (+241)",
        "GM - Gambia (+220)",
        "GE - Georgia (+995)",
        "DE - Germany (+49)",
        "GH - Ghana (+233)",
        "GI - Gibraltar (+350)",
        "GR - Greece (+30)",
        "GL - Greenland (+299)",
        "GD - Grenada (+1)",
        "GP - Guadeloupe (+590)",
        "GU - Guam (+1)",
        "GT - Guatemala (+502)",
        "GN - Guinea (+224)",
        "GW - Guinea-Bissau (+245)",
        "GY - Guyana (+592)",
        "HT - Haiti (+509)",
        "HN - Honduras (+504)",
        "HK - Hong Kong (+852)",
        "HU - Hungary (+36)",
        "IS - Iceland (+354)",
        "IN - India (+91)",
        "ID - Indonesia (+62)",
        "IR - Iran (+98)",
        "IQ - Iraq (+964)",
        "IE - Ireland (+353)",
        "IL - Israel (+972)",
        "IT - Italy (+39)",
        "JM - Jamaica (+1)",
        "JP - Japan (+81)",
        "JO - Jordan (+962)",
        "KZ - Kazakhstan (+7)",
        "KE - Kenya (+254)",
        "KI - Kiribati (+686)",
        "KP - North Korea (+850)",
        "KR - South Korea (+82)",
        "KW - Kuwait (+965)",
        "KG - Kyrgyzstan (+996)",
        "LA - Laos (+856)",
        "LB - Lebanon (+961)",
        "LC - Saint Lucia (+1)",
        "LI - Liechtenstein (+423)",
        "LK - Sri Lanka (+94)",
        "LR - Liberia (+231)",
        "LS - Lesotho (+266)",
        "LT - Lithuania (+370)",
        "LU - Luxembourg (+352)",
        "LV - Latvia (+371)",
        "LY - Libya (+218)",
        "MA - Morocco (+212)",
        "MC - Monaco (+377)",
        "MD - Moldova (+373)",
        "ME - Montenegro (+382)",
        "MF - Saint Martin (+1)",
        "MG - Madagascar (+261)",
        "MH - Marshall Islands (+692)",
        "MK - North Macedonia (+389)",
        "ML - Mali (+223)",
        "MM - Myanmar (Burma) (+95)",
        "MN - Mongolia (+976)",
        "MO - Macau (+853)",
        "MP - Northern Mariana Islands (+1)",
        "MQ - Martinique (+596)",
        "MR - Mauritania (+222)",
        "MS - Montserrat (+1)",
        "MT - Malta (+356)",
        "MU - Mauritius (+230)",
        "MV - Maldives (+960)",
        "MW - Malawi (+265)",
        "MX - Mexico (+52)",
        "MY - Malaysia (+60)",
        "MZ - Mozambique (+258)",
        "NA - Namibia (+264)",
        "NC - New Caledonia (+687)",
        "NE - Niger (+227)",
        "NF - Norfolk Island (+672)",
        "NG - Nigeria (+234)",
        "NI - Nicaragua (+505)",
        "NL - Netherlands (+31)",
        "NO - Norway (+47)",
        "NP - Nepal (+977)",
        "NR - Nauru (+674)",
        "NU - Niue (+683)",
        "NZ - New Zealand (+64)",
        "OM - Oman (+968)",
        "PA - Panama (+507)",
        "PE - Peru (+51)",
        "PF - French Polynesia (+689)",
        "PG - Papua New Guinea (+675)",
        "PH - Philippines (+63)",
        "PK - Pakistan (+92)",
        "PL - Poland (+48)",
        "PM - Saint Pierre and Miquelon (+508)",
        "PN - Pitcairn Islands (+870)",
        "PR - Puerto Rico (+1)",
        "PS - Palestine (+970)",
        "PT - Portugal (+351)",
        "PW - Palau (+680)",
        "PY - Paraguay (+595)",
        "QA - Qatar (+974)",
        "RE - Réunion (+262)",
        "RO - Romania (+40)",
        "RS - Serbia (+381)",
        "RU - Russia (+7)",
        "RW - Rwanda (+250)",
        "SA - Saudi Arabia (+966)",
        "SB - Solomon Islands (+677)",
        "SC - Seychelles (+248)",
        "SD - Sudan (+249)",
        "SE - Sweden (+46)",
        "SG - Singapore (+65)",
        "SH - Saint Helena, Ascension and Tristan da Cunha (+290)",
        "SI - Slovenia (+386)",
        "SJ - Svalbard and Jan Mayen (+47)",
        "SK - Slovakia (+421)",
        "SL - Sierra Leone (+232)",
        "SM - San Marino (+378)",
        "SN - Senegal (+221)",
        "SO - Somalia (+252)",
        "SR - Suriname (+597)",
        "SS - South Sudan (+211)",
        "ST - São Tomé and Principe (+239)",
        "SV - El Salvador (+503)",
        "SX - Sint Maarten (+1)",
        "SY - Syria (+963)",
        "SZ - Eswatini (formerly Swaziland) (+268)",
        "TA - Tristan da Cunha (+290)",
        "TC - Turks and Caicos Islands (+1)",
        "TD - Chad (+235)",
        "TF - French Southern and Antarctic Lands (+262)",
        "TG - Togo (+228)",
        "TH - Thailand (+66)",
        "TJ - Tajikistan (+992)",
        "TK - Tokelau (+690)",
        "TL - Timor-Leste (+670)",
        "TM - Turkmenistan (+993)",
        "TN - Tunisia (+216)",
        "TO - Tonga (+676)",
        "TR - Turkey (+90)",
        "TT - Trinidad and Tobago (+1)",
        "TV - Tuvalu (+688)",
        "TW - Taiwan (+886)",
        "TZ - Tanzania (+255)",
        "UA - Ukraine (+380)",
        "UG - Uganda (+256)",
        "US - United States (+1)",
        "UY - Uruguay (+598)",
        "UZ - Uzbekistan (+998)",
        "VA - Vatican City (+379)",
        "VC - Saint Vincent and the Grenadines (+1)",
        "VE - Venezuela (+58)",
        "VG - British Virgin Islands (+1)",
        "VI - United States Virgin Islands (+1)",
        "VN - Vietnam (+84)",
        "VU - Vanuatu (+678)",
        "WF - Wallis and Futuna (+681)",
        "WS - Samoa (+685)",
        "YE - Yemen (+967)",
        "YT - Mayotte (+262)",
        "ZA - South Africa (+27)",
        "ZM - Zambia (+260)",
        "ZW - Zimbabwe (+263)"
    };

    public ValueManipulator() {
        System.out.println("ValueManipulator has spawned ...");
        try {
            InputStream inputStream = getClass().getResourceAsStream("Fonts/Michroma-Regular.ttf");
            BaseFont = Font.createFont(Font.TRUETYPE_FONT, inputStream).deriveFont(24f).deriveFont(Font.BOLD);
            TitleFont = BaseFont.deriveFont(30f);
            SideTitleFont = BaseFont.deriveFont(20f).deriveFont(Font.BOLD);
            TinyFont = BaseFont.deriveFont(9f);
            NavFont = BaseFont.deriveFont(15f);
            ButtonFont = BaseFont.deriveFont(12f);

        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
    }

    public void UserInformation(JSONObject user) {
        uID = user.getString("uId");
        uEmail = user.getString("uEmail");
        uPassword = user.getString("uPassword");
        uTheme = user.getString("uTheme");
        uLock = user.getString("uLock");
        uStay = user.getString("uStay");
    }

    public void LoginPanelLoginProcess(JLabel LoginEmail, JLabel LoginPassword, JLabel LoginTitle, JLabel LoginBtnText, JLabel LoginButton, JTextField LoginFirstText, JTextField LoginSecondText, JLabel LoginMore) {
        LoginEmail.setText("Email:");
        LoginEmail.setFont(BaseFont);

        LoginPassword.setText("Password:");
        LoginPassword.setFont(BaseFont);

        LoginTitle.setText("Login To Your Account ...");
        LoginTitle.setFont(TitleFont);

        LoginBtnText.setText("Enter");
        LoginBtnText.setFont(BaseFont);

        LoginMore.setText("Don’t Have an Account?  Forgot Password? Report Issues to the developers.");
        LoginMore.setFont(TinyFont);

        LoginFirstText.setFont(BaseFont);
        LoginSecondText.setFont(BaseFont);

    }

    public void LoginPanelSignupProcess(JLabel LoginEmail, JLabel LoginPassword, JLabel LoginTitle, JLabel LoginBtnText, JLabel LoginButton, JTextField LoginFirstText, JTextField LoginSecondText, JLabel LoginMore) {
        LoginEmail.setText("Email:");
        LoginEmail.setFont(BaseFont);

        LoginPassword.setText("Password:");
        LoginPassword.setFont(BaseFont);

        LoginTitle.setText("Signup For Account ...");
        LoginTitle.setFont(TitleFont);

        LoginBtnText.setText("Enter");
        LoginBtnText.setFont(BaseFont);

        LoginMore.setText("Already Have Account? Forgot Password? Report Issues to the developers.");
        LoginMore.setFont(TinyFont);

        LoginFirstText.setText("");
        LoginSecondText.setText("");

        LoginFirstText.setFont(BaseFont);
        LoginSecondText.setFont(BaseFont);
    }

    public void LoginPanelForgotProcess(JLabel LoginEmail, JLabel LoginPassword, JLabel LoginTitle, JLabel LoginBtnText, JLabel LoginButton, JTextField LoginFirstText, JTextField LoginSecondText, JLabel LoginMore) {
        LoginEmail.setText("Email:");
        LoginEmail.setFont(BaseFont);

        LoginPassword.setText("Password:");
        LoginPassword.setFont(BaseFont);

        LoginTitle.setText("Forgot Password ...");
        LoginTitle.setFont(TitleFont);

        LoginBtnText.setText("Enter");
        LoginBtnText.setFont(BaseFont);

        LoginMore.setText("Already Have Account? SignUp new account? Report Issues to the developers.");
        LoginMore.setFont(TinyFont);

        LoginFirstText.setText("");
        LoginSecondText.setText("");

        LoginFirstText.setFont(BaseFont);
        LoginSecondText.setFont(BaseFont);
    }

    public void LoginPanelReportProcess(JLabel LoginEmail, JLabel LoginPassword, JLabel LoginTitle, JLabel LoginBtnText, JLabel LoginButton, JTextField LoginFirstText, JTextField LoginSecondText, JLabel LoginMore) {
        LoginEmail.setText("Title:");
        LoginEmail.setFont(BaseFont);

        LoginPassword.setText("Description:");
        LoginPassword.setFont(BaseFont);

        LoginTitle.setText("Report An Issue ...");
        LoginTitle.setFont(TitleFont);

        LoginBtnText.setText("Send");
        LoginBtnText.setFont(BaseFont);

        LoginMore.setText("Already Have Account? Forgot Password? SignUp new account?");
        LoginMore.setFont(TinyFont);

        LoginFirstText.setText("");
        LoginSecondText.setText("");

        LoginFirstText.setFont(BaseFont);
        LoginSecondText.setFont(BaseFont);
    }

    public void LoginPanelCreateOrganizationProcess(JLabel LoginEmail, JLabel LoginPassword, JLabel LoginTitle, JLabel LoginBtnText, JLabel LoginButton, JTextField LoginFirstText, JTextField LoginSecondText, JLabel LoginMore) {
        LoginEmail.setText("Name:");
        LoginEmail.setFont(BaseFont);

        LoginPassword.setText("Invite Link:");
        LoginPassword.setFont(BaseFont);

        LoginTitle.setText("Create an Organization ...");
        LoginTitle.setFont(TitleFont);

        LoginBtnText.setText("Create");
        LoginBtnText.setFont(BaseFont);

        LoginMore.setText("Already Have Organization? Join Organization? Report an Issue?");
        LoginMore.setFont(TinyFont);

        LoginFirstText.setText("");
        LoginSecondText.setText("");

        LoginFirstText.setFont(BaseFont);
        LoginSecondText.setFont(BaseFont);
    }

    public void LoginPanelJoinOrganizationProcess(JLabel LoginEmail, JLabel LoginPassword, JLabel LoginTitle, JLabel LoginBtnText, JLabel LoginButton, JTextField LoginFirstText, JTextField LoginSecondText, JLabel LoginMore) {
        LoginEmail.setText("Name:");
        LoginEmail.setFont(BaseFont);

        LoginPassword.setText("Invite Link:");
        LoginPassword.setFont(BaseFont);

        LoginTitle.setText("Join an Organization ...");
        LoginTitle.setFont(TitleFont);

        LoginBtnText.setText("Join");
        LoginBtnText.setFont(BaseFont);

        LoginMore.setText("Don't Have Organization? Create One? Report an Issue?");
        LoginMore.setFont(TinyFont);

        LoginFirstText.setText("");
        LoginSecondText.setText("");

        LoginFirstText.setFont(BaseFont);
        LoginSecondText.setFont(BaseFont);
    }

    public void NavigationBarIdle(JLabel File, JLabel Edit, JLabel View, JLabel Navigate, JLabel Help, JLabel Account) {
        File.setFont(NavFont);
        Edit.setFont(NavFont);

        View.setFont(NavFont);

        Navigate.setFont(NavFont);

        Help.setFont(NavFont);
        Account.setFont(NavFont);

    }

    public void MainProfileSidePage(JLabel Profile, JLabel Account, JLabel Organization, JLabel Settings) {
        Profile.setText("Profile");
        Profile.setFont(SideTitleFont);

        Account.setText("Account");
        Account.setFont(NavFont);

        Organization.setText("Organization");
        Organization.setFont(NavFont);

        Settings.setText("Settings");
        Settings.setFont(NavFont);

    }

    public void MainProfileAccountPage(JLabel Title, JLabel Id, JLabel Email, JLabel Password, JLabel ImageText, JButton changeImage, JButton changeInfo) {
        Title.setText("Account");
        Title.setFont(SideTitleFont);

        Id.setText("ID: " + uID);
        Id.setFont(NavFont);

        Email.setText("Email: " + uEmail);
        Email.setFont(NavFont);

        Password.setText("Password: " + uPassword);
        Password.setFont(NavFont);

        ImageText.setText("Profile: (200x200)");
        ImageText.setFont(NavFont);

        changeImage.setText("Change Profile Image");
        changeImage.setFont(ButtonFont);

        changeInfo.setText("Change Profile Information");
        changeInfo.setFont(ButtonFont);

    }

    public void MainProfileAccountChange(JTextField NewEmail, JTextField NewPassword, JButton Discard, JButton Save) {
        NewEmail.setVisible(true);
        NewEmail.setFont(BaseFont);

        NewPassword.setVisible(true);
        NewPassword.setFont(BaseFont);

        Discard.setText("Discard");
        Discard.setVisible(true);
        Discard.setFont(ButtonFont);

        Save.setText("Save");
        Save.setVisible(true);
        Save.setFont(ButtonFont);

    }

    public void MainProfileAccountChangeDisappear(JTextField NewEmail, JTextField NewPassword, JButton Discard, JButton Save) {
        NewEmail.setVisible(false);
        NewPassword.setVisible(false);
        Discard.setVisible(false);
        Save.setVisible(false);
    }

    public void MainProfileImage(JLabel ProfileImage) {
        try {
            DatabaseLogic DB = new DatabaseLogic();
            BufferedImage bi = DB.getUserProfileImage(uID);
            if (bi != null) {
                Image img = bi.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
                ImageIcon icon = new ImageIcon(img);
                ProfileImage.setIcon(icon);
            } else {
                // Set a default image or clear the label
//            ProfileImage.setIcon(null);
            }
        } catch (SQLException | IOException ex) {
            Logger.getLogger(ValueManipulator.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void ProfilePanelManagement(String Op, JPanel ProfileAccountPanel, JPanel ProfileOrganizationPanel, JPanel ProfileSettingsPanel) {
        if (Op == "Account") {
            ProfileAccountPanel.setVisible(true);
            ProfileOrganizationPanel.setVisible(false);
            ProfileSettingsPanel.setVisible(false);
        }
        if (Op == "" || Op == "Organization") {
            ProfileAccountPanel.setVisible(false);
            ProfileOrganizationPanel.setVisible(true);
            ProfileSettingsPanel.setVisible(false);
        }
        if (Op == "Settings") {
            ProfileAccountPanel.setVisible(false);
            ProfileOrganizationPanel.setVisible(false);
            ProfileSettingsPanel.setVisible(true);
        }
    }

    public void MainProfileOrganizationAbove(JLabel MainProfileTitle, JComboBox orgComboBox, JButton orgCreate, JButton orgJoin, JLabel orgImage, JLabel orgTitle, JButton orgEnter, JButton orgPrevious, JLabel orgIndex, JButton orgNext) {
        String org = "Empty";

        MainProfileTitle.setText("Organization");
        MainProfileTitle.setFont(SideTitleFont);

        orgComboBox.setFont(SideTitleFont);

        orgCreate.setText("Create Organization");
        orgCreate.setFont(ButtonFont);
        orgJoin.setText("Join Organization");
        orgJoin.setFont(ButtonFont);

        orgTitle.setText("Organization: " + org);
        orgTitle.setFont(TitleFont);

        orgIndex.setFont(NavFont);

        orgNext.setText("Next");
        orgNext.setFont(ButtonFont);
        orgPrevious.setText("Previous");
        orgPrevious.setFont(ButtonFont);
        orgEnter.setText("Enter");
        orgEnter.setFont(ButtonFont);
    }

    public void MainProfileSettingsPage(JLabel MainProfileTitle, JLabel setLock, JRadioButton setLockBool, JLabel setStaySI, JRadioButton setStaySIBool) {

        MainProfileTitle.setText("Settings");
        MainProfileTitle.setFont(SideTitleFont);

        setLock.setText("Lock after 5 minutes of Inactivity?");
        setLock.setFont(NavFont);

        setStaySI.setText("Enter app without login?");
        setStaySI.setFont(NavFont);

    }

    public void organizationSetup(String selectedOrganization, JLabel ORGtxtName, JLabel ORGtxtWelcome, JLabel ORGtxtTodo, JLabel ORGtxtInventory, JLabel ORGtxtContact, JLabel ORGtxtCalendar, JLabel ORGtxtTrack, JLabel ORGtxtCustomer, JLabel ORGtxtSettings, JLabel ORGtxtNav, JLabel ORGtxtTeam, JLabel ORGtxtOwner, JLabel ORGlblOwnerIcon, JLabel ORGlblOwnerName, JLabel ORGtxtMember, JLabel ORGtxtOther) {
        ORGtxtName.setText(selectedOrganization);
        ORGtxtName.setFont(SideTitleFont);

        DatabaseLogic DB = new DatabaseLogic();
        String name = DB.getOwner(selectedOrganization);

        DB.getOwnerIcon(name);

        ORGtxtOther.setText("Other");
        ORGtxtOther.setFont(NavFont);

        ORGtxtWelcome.setText("Welcome");
        ORGtxtWelcome.setFont(NavFont);

        ORGtxtTodo.setText("Todo");
        ORGtxtTodo.setFont(NavFont);

        ORGtxtInventory.setText("Inventory");
        ORGtxtInventory.setFont(NavFont);

        ORGtxtContact.setText("Contact");
        ORGtxtContact.setFont(NavFont);

        ORGtxtCalendar.setText("Calendar");
        ORGtxtCalendar.setFont(NavFont);

        ORGtxtTrack.setText("Track");
        ORGtxtTrack.setFont(NavFont);

        ORGtxtCustomer.setText("Customer");
        ORGtxtCustomer.setFont(NavFont);

        ORGtxtSettings.setText("Settings");
        ORGtxtSettings.setFont(NavFont);

        ORGtxtNav.setFont(NavFont);

        ORGtxtTeam.setText("Team");
        ORGtxtTeam.setFont(SideTitleFont);

        ORGtxtOwner.setText("Owner");
        ORGtxtOwner.setFont(NavFont);

        ORGlblOwnerName.setFont(NavFont);

        ORGtxtMember.setText("Member");
        ORGtxtMember.setFont(NavFont);
    }

    public void organizationWelcome(String selectedOrganization, JLabel OrgWelIcon, JLabel OrgWelTitle, JLabel OrgtxtNav) {
        OrgWelTitle.setText("Welcome To " + selectedOrganization);
        OrgWelTitle.setFont(TitleFont);

        OrgtxtNav.setText("Welcome");
        OrgtxtNav.setFont(SideTitleFont);
    }

    public void organizationTodoTable(JTable todoTable, String selectedOrganization) {
        DatabaseLogic DB = new DatabaseLogic();
        DB.todoTableFill(selectedOrganization, todoTable);
    }

    public void organizationTodo(JLabel ORGtxtNav, JButton todoUpdate, JButton todoSave, JButton todoDelete) {
        ORGtxtNav.setText("Todo");
        ORGtxtNav.setFont(SideTitleFont);

        todoUpdate.setText("Update");
        todoUpdate.setFont(ButtonFont);

        todoSave.setText("Add");
        todoSave.setFont(ButtonFont);

        todoDelete.setText("Delete");
        todoDelete.setFont(ButtonFont);

    }

    public void organizationOther(JLabel ORGtxtNav, JLabel jLabel3, JLabel jLabel5, JLabel jLabel21, JButton jButton8, JButton jButton6, JTable jTable4) {
        ORGtxtNav.setText("Other");
        ORGtxtNav.setFont(SideTitleFont);

        jLabel3.setFont(NavFont);
        jLabel5.setFont(TinyFont);
        jLabel21.setFont(SideTitleFont);
        jButton8.setFont(ButtonFont);

        jButton6.setFont(NavFont);
//        jTable4.setFont(NavFont);
    }

    public void manageTable(JLabel ctTable, JLabel jLabel3, JLabel jLabel4, JLabel jLabel5, JLabel jLabel1, JLabel jLabel2, JLabel jLabel6, JLabel jLabel7, JLabel jLabel8, JLabel jLabel9, JLabel jLabel10) {
        ctTable.setFont(SideTitleFont);
        jLabel3.setFont(NavFont);
        jLabel4.setFont(NavFont);
        jLabel5.setFont(NavFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jLabel6.setFont(NavFont);
        jLabel7.setFont(NavFont);
        jLabel8.setFont(NavFont);
        jLabel9.setFont(NavFont);
        jLabel10.setFont(NavFont);
    }

    public void organizationInventoryTable(String iniCB, JTable inventoryTable, String selectedOrganization) {
        DatabaseLogic DB = new DatabaseLogic();

        DB.fillInventoryTable(inventoryTable, iniCB);
    }

    public void organizationInventoryTableSearch(String search, String iniCB, JTable inventoryTable, String selectedOrganization) {
        DatabaseLogic DB = new DatabaseLogic();
        DB.fillInventoryTableSearch(search, inventoryTable, iniCB);
    }

    public void organizationInventory(JLabel ORGtxtNav, JButton inventoryUpdate, JButton inventorySave, JButton inventoryDelete, JTextField inventorySearch, JComboBox inventoryComboBox) {
        ORGtxtNav.setText("Inventory");
        ORGtxtNav.setFont(SideTitleFont);

        inventoryUpdate.setFont(ButtonFont);
        inventorySave.setFont(ButtonFont);
        inventoryDelete.setFont(ButtonFont);
        inventorySearch.setFont(ButtonFont);
        inventoryComboBox.setFont(ButtonFont);

        DatabaseLogic DB = new DatabaseLogic();
        DB.inventoryFill(inventoryComboBox);

    }

    public void organizationContactTable(JTable contactTable, String selectedOrganization) {
        DatabaseLogic DB = new DatabaseLogic();
        DB.contactTableFill(selectedOrganization, contactTable);
    }

    public void organizationContact(JLabel ORGtxtNav, JButton contactUpdate, JButton contactSave, JButton contactDelete) {
        ORGtxtNav.setText("Contact");
        ORGtxtNav.setFont(SideTitleFont);

        contactUpdate.setText("Update");
        contactUpdate.setFont(ButtonFont);

        contactSave.setText("Save");
        contactSave.setFont(ButtonFont);

        contactDelete.setText("Delete");
        contactDelete.setFont(ButtonFont);

    }

    public void organizationCalendar(JLabel ORGtxtNav, JLabel jLabel4, JDateChooser jDateChooser1, JTable jTable1, JButton calendarUpdate, JButton calendarAdd, JButton calendarDelete) {
        ORGtxtNav.setText("Calendar");
        ORGtxtNav.setFont(SideTitleFont);

        jDateChooser1.setDate(new Date());
        jDateChooser1.setFont(NavFont);

        jLabel4.setFont(NavFont);

        calendarUpdate.setFont(ButtonFont);
        calendarAdd.setFont(ButtonFont);
        calendarDelete.setFont(ButtonFont);
    }

    public void organizationTrack(JLabel ORGtxtNav) {
        ORGtxtNav.setText("Track");
        ORGtxtNav.setFont(SideTitleFont);
    }

    public void organizationCustomerTable(JTable customerTable, String selectedOrganization) {
        DatabaseLogic DB = new DatabaseLogic();
        DB.customerTableFill(selectedOrganization, customerTable);
    }

    public void organizationCustomer(JLabel ORGtxtNav, JButton customerUpdate, JButton customerSave, JButton customerDelete) {
        ORGtxtNav.setText("Customer");
        ORGtxtNav.setFont(SideTitleFont);

        customerUpdate.setText("Update");
        customerUpdate.setFont(ButtonFont);

        customerSave.setText("Save");
        customerSave.setFont(ButtonFont);

        customerDelete.setText("Delete");
        customerDelete.setFont(ButtonFont);

    }

    public void organizationSettingsTable(JTable jTable2, String selectedOrganization) {
        DatabaseLogic DB = new DatabaseLogic();
        DB.memberTableFill(selectedOrganization, jTable2);
    }

    public void organizationSettings(JLabel ORGtxtNav, JLabel jLabel6, JLabel jLabel7, JLabel jLabel8, JButton jButton3, JButton jButton4) {
        ORGtxtNav.setText("Settings");
        ORGtxtNav.setFont(SideTitleFont);

        jLabel6.setFont(NavFont);
        jLabel7.setFont(NavFont);
        jLabel8.setFont(NavFont);
        jButton3.setFont(ButtonFont);
        jButton4.setFont(ButtonFont);

    }

    public void organizationSettingsSecurity(JLabel jLabel9, JLabel jLabel10, JLabel jLabel11, JLabel jLabel12, JLabel jLabel13, JLabel jLabel14, JLabel jLabel15, JLabel jLabel16, JLabel jLabel17, JLabel jLabel18, JTextField jTextField2, JTextField jTextField3, JButton jButton2, JButton jButton5, JButton jButton7) {
        jLabel9.setFont(NavFont);
        jLabel10.setFont(NavFont);
        jLabel11.setFont(NavFont);
        jLabel12.setFont(NavFont);
        jLabel13.setFont(NavFont);
        jLabel14.setFont(NavFont);
        jLabel15.setFont(NavFont);
        jLabel16.setFont(NavFont);

        jLabel17.setFont(NavFont);
        jLabel17.setVisible(false);

        jLabel18.setFont(NavFont);
        jLabel18.setVisible(false);

        jTextField2.setVisible(false);
        jTextField2.setFont(NavFont);
        jTextField3.setVisible(false);
        jTextField3.setFont(NavFont);

        jButton2.setFont(ButtonFont);

        jButton5.setVisible(false);
        jButton5.setFont(ButtonFont);
        jButton7.setFont(ButtonFont);
    }

    public void RemoveMember(JLabel dtTodo, JLabel jLabel1, JComboBox jComboBox1, JButton jButton1, JLabel jLabel2, JTextField jTextField1) {
        dtTodo.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jComboBox1.setFont(NavFont);
        jButton1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jTextField1.setFont(NavFont);
    }

    public void changeInfo(JLabel jLabel17, JLabel jLabel18, JTextField jTextField2, JTextField jTextField3, JButton jButton5) {
        jLabel17.setVisible(true);
        jLabel18.setVisible(true);
        jTextField2.setVisible(true);
        jTextField3.setVisible(true);
        jButton5.setVisible(true);
    }

    public void CreateTodo(JLabel ctTable, JLabel ctTitle, JLabel ctDescription, JTextField txtctTitle, JTextArea txtctDescription, JCheckBox ctStatus, JButton ctAdd) {
        ctTable.setFont(SideTitleFont);

        ctTitle.setFont(NavFont);
        ctDescription.setFont(NavFont);

        txtctTitle.setFont(NavFont);
        txtctDescription.setFont(NavFont);
        ctStatus.setFont(NavFont);
        ctAdd.setFont(ButtonFont);

    }

    public void CreateCustomer(JLabel ctTable, JLabel jLabel1, JLabel jLabel2, JLabel jLabel3, JLabel jLabel4, JTextField jTextField1, JTextField jTextField2, JComboBox jComboBox1, JTextField jTextField3, JButton utBTNUpdate) {
        ctTable.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jLabel3.setFont(NavFont);
        jLabel4.setFont(NavFont);
        jTextField1.setFont(NavFont);
        jTextField2.setFont(NavFont);
        jComboBox1.setFont(NavFont);
        jTextField3.setFont(NavFont);
        utBTNUpdate.setFont(NavFont);
    }

    public void updateCustomer(JLabel ctTable, JLabel jLabel1, JLabel jLabel2, JLabel jLabel3, JLabel jLabel4, JTextField jTextField1, JTextField jTextField2, JComboBox jComboBox1, JTextField jTextField3, JButton utBTNUpdate, JLabel Target, JComboBox jComboBox2) {
        ctTable.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jLabel3.setFont(NavFont);
        jLabel4.setFont(NavFont);
        jTextField1.setFont(NavFont);
        jTextField2.setFont(NavFont);
        jComboBox1.setFont(NavFont);
        jTextField3.setFont(NavFont);
        utBTNUpdate.setFont(NavFont);

        Target.setFont(NavFont);
        jComboBox2.setFont(NavFont);
    }

    public void UpdateTodo(JLabel utTodo, JLabel utTitle, JLabel utTarget, JLabel utDescription, JTextField utTXTTitle, JTextArea utTXTDescription, JComboBox utCBTarget, JCheckBox utCBStatus, JButton utBTNUpdate) {
        utTodo.setFont(SideTitleFont);

        utTitle.setFont(NavFont);
        utDescription.setFont(NavFont);
        utTarget.setFont(NavFont);

        utTXTTitle.setFont(NavFont);
        utTXTDescription.setFont(NavFont);

        utCBTarget.setFont(NavFont);
        utCBStatus.setFont(NavFont);

        utBTNUpdate.setFont(ButtonFont);
    }

    public void DeleteTodo(JLabel dtTodo, JLabel dtTarget, JComboBox dtCBTarget, JLabel dtConfirm, JTextField dtTxtConfirm, JButton dtButton) {
        dtTodo.setFont(SideTitleFont);

        dtTarget.setFont(NavFont);
        dtConfirm.setFont(NavFont);

        dtCBTarget.setFont(NavFont);
        dtTxtConfirm.setFont(NavFont);

        dtButton.setFont(ButtonFont);

    }

    public void CountryCode(JComboBox cb, String Op) {
        cb.removeAllItems();
        if (Op == "all") {
            for (String countryCode : countryCodes) {
                cb.addItem(countryCode);
            }
        }
        if (Op == "short") {

        }
        if (Op == "name") {

        }
        if (Op == " number") {

        }
    }

    public void CreateContact(JLabel Title, JLabel Name, JTextField txtName, JLabel Description, JTextArea txtDescription, JLabel Country, JComboBox cobCountry, JLabel Phone, JTextField txtPhone, JLabel Address, JTextField txtAddress, JButton btnAdd) {
        Title.setFont(SideTitleFont);

        Name.setFont(NavFont);
        txtName.setFont(NavFont);

        Description.setFont(NavFont);
        txtDescription.setFont(NavFont);

        Country.setFont(NavFont);
        cobCountry.setFont(NavFont);

        Phone.setFont(NavFont);
        txtPhone.setFont(NavFont);

        Address.setFont(NavFont);
        txtAddress.setFont(NavFont);

        btnAdd.setFont(ButtonFont);
    }

    public void createProductAbove(JLabel ctTable, JLabel jLabel3, JLabel jLabel4, JLabel jLabel5) {
        ctTable.setFont(SideTitleFont);

        jLabel3.setFont(NavFont);
        jLabel4.setFont(NavFont);
        jLabel5.setFont(NavFont);
    }

    public void createProductBelow(JLabel jLabel1, JLabel jLabel6, JLabel jLabel7, JLabel jLabel8, JLabel jLabel9, JLabel jLabel10, JLabel jLabel11, JLabel jLabel12,  JTextField jTextField1, JTextField jTextField2, JTextField jSpinner1, JComboBox<String> jComboBox1, JComboBox<String> jComboBox2, JLabel jLabel13, JTextField jTextField6) {
        jLabel1.setFont(NavFont);
        jLabel6.setFont(NavFont);
        jLabel7.setFont(NavFont);
        jLabel8.setFont(NavFont);
        jLabel9.setFont(NavFont);
        jLabel10.setFont(TinyFont);
        jLabel11.setFont(TinyFont);
        jLabel12.setFont(TinyFont);
        jTextField1.setFont(NavFont);
        jTextField2.setFont(NavFont);
        jSpinner1.setFont(NavFont);
        jComboBox1.setFont(NavFont);
        jComboBox2.setFont(NavFont);
        jLabel13.setFont(NavFont);
        jTextField6.setFont(NavFont);

    }

    public void updateProductBelow(JLabel lbl, JComboBox cbo) {
        lbl.setFont(NavFont);
        cbo.setFont(NavFont);
    }

    public void UpdateContact(JLabel ctTable, JLabel jLabel1, JLabel jLabel2, JLabel jLabel3, JLabel jLabel4, JLabel jLabel5, JLabel jLabel6, JLabel jLabel7, JTextField jTextField1, JTextField jTextField2, JTextField jTextField3, JTextArea jTextArea1, JComboBox jComboBox1, JComboBox jComboBox2, JButton jButton1) {
        ctTable.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jLabel3.setFont(NavFont);
        jLabel4.setFont(NavFont);
        jLabel5.setFont(NavFont);
        jLabel6.setFont(NavFont);
        jLabel7.setFont(NavFont);

        jTextField1.setFont(NavFont);
        jTextField2.setFont(NavFont);
        jTextField3.setFont(NavFont);

        jTextArea1.setFont(NavFont);

        jComboBox1.setFont(NavFont);
        jComboBox2.setFont(NavFont);

        jButton1.setFont(ButtonFont);
    }

    public void createCalendar(JLabel Title, JLabel jLabel1, JLabel jLabel2, JLabel jLabel3, JTextField jTextField1, JTextArea jTextArea1, JDateChooser jDateChooser1, JButton btnAdd) {
        Title.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jLabel3.setFont(NavFont);
        jTextField1.setFont(NavFont);
        jTextArea1.setFont(NavFont);
        jDateChooser1.setDate(new Date());
        jDateChooser1.setFont(NavFont);
        btnAdd.setFont(ButtonFont);
    }

    public void updateCalendar(JLabel Title, JLabel jLabel1, JLabel jLabel2, JLabel jLabel3, JTextField jTextField1, JTextArea jTextArea1, JDateChooser jDateChooser1, JButton btnAdd, JLabel jLabel4, JComboBox jComboBox1) {
        Title.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jLabel3.setFont(NavFont);
        jTextField1.setFont(NavFont);
        jTextArea1.setFont(NavFont);
        jDateChooser1.setDate(new Date());
        jDateChooser1.setFont(NavFont);
        btnAdd.setFont(ButtonFont);
        jLabel4.setFont(NavFont);
        jComboBox1.setFont(NavFont);
    }
    
    
    public void trackButtons(JButton jButton10,JButton jButton11,JButton jButton12) {
        jButton10.setFont(ButtonFont);
        jButton11.setFont(ButtonFont);
        jButton12.setFont(ButtonFont);
    }
    
    public void createTrack(JLabel ctTable,JLabel jLabel1,JLabel jLabel2,JLabel jLabel4,JLabel jLabel6,JLabel TinyLabel,JTextField jTextField1,JTextArea jTextArea1,JDateChooser jDateChooser1,JTextField jTextField2,JDateChooser jDateChooser2,JTextField jTextField3,JButton jButton1) {
        ctTable.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jLabel4.setFont(NavFont);
        jLabel6.setFont(NavFont);
        TinyLabel.setFont(TinyFont);
        jTextField1.setFont(NavFont);
        jTextArea1.setFont(NavFont);
        jDateChooser1.setFont(NavFont);
        jTextField2.setFont(NavFont);
        jDateChooser2.setFont(NavFont);
        jTextField3.setFont(NavFont);
        jButton1.setFont(ButtonFont);
    }
    public void createTrackTarget(JLabel jLabel3,JComboBox jComboBox1) {
        jLabel3.setFont(NavFont);
        jComboBox1.setFont(NavFont);
    }
    
    public void deleteTrack(JLabel ctTable,JLabel jLabel1,JLabel jLabel2,JComboBox jComboBox1,JTextField jTextField1,JButton jButton1) {
        ctTable.setFont(SideTitleFont);
        jLabel1.setFont(NavFont);
        jLabel2.setFont(NavFont);
        jComboBox1.setFont(NavFont);
        jTextField1.setFont(NavFont);
        jButton1.setFont(ButtonFont);
    }
}
