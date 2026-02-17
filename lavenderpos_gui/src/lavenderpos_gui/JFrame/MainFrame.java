/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui.JFrame;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import lavenderpos_gui.DatabaseLogic;
import lavenderpos_gui.JFrame.CRUD.CreateContact;
import lavenderpos_gui.JFrame.CRUD.CreateCustomer;
import lavenderpos_gui.JFrame.CRUD.CreateProduct;
import lavenderpos_gui.JFrame.CRUD.UpdateContact;
import lavenderpos_gui.JFrame.CRUD.CreateTodo;
import lavenderpos_gui.JFrame.CRUD.DeleteContact;
import lavenderpos_gui.JFrame.CRUD.DeleteCustomer;
import lavenderpos_gui.JFrame.CRUD.DeleteTodo;
import lavenderpos_gui.JFrame.CRUD.UpdateCustomer;
import lavenderpos_gui.JFrame.CRUD.UpdateTodo;
import lavenderpos_gui.Component.ToastNotification;
import lavenderpos_gui.InactivityChecker;
import lavenderpos_gui.JFrame.CRUD.CRUDTable;
import lavenderpos_gui.JFrame.CRUD.CreateCalendar;
import lavenderpos_gui.JFrame.CRUD.DeleteCalendar;
import lavenderpos_gui.JFrame.CRUD.DeleteProduct;
import lavenderpos_gui.JFrame.CRUD.UpdateCalendar;
import lavenderpos_gui.JFrame.CRUD.UpdateProduct;
import lavenderpos_gui.ValueManipulator;
import org.json.JSONObject;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import lavenderpos_gui.EmailChecker;
import lavenderpos_gui.JFrame.CRUD.CreateTrack;
import lavenderpos_gui.JFrame.CRUD.DeleteMember;
import lavenderpos_gui.JFrame.CRUD.DeleteTrack;
import lavenderpos_gui.JFrame.CRUD.UpdateTrack;

/**
 *
 * @author zarni
 */
public class MainFrame extends javax.swing.JFrame {

    ValueManipulator VM = new ValueManipulator();
    DatabaseLogic DB = new DatabaseLogic();

    String Result = null;

    /**
     * Creates new form MainFrame1
     */
    public MainFrame(String Page, String Op) {
        initComponents();

        Image icon = new ImageIcon(this.getClass().getResource("/lavenderpos_gui/Assets/icon_small.png")).getImage();
        this.setIconImage(icon);

        DatabaseLogic DB = new DatabaseLogic();
        DB.isiFill(setLockBool, setStaySIBool);

        VM.trackButtons(jButton10, jButton11, jButton12);

        ContentTab.addChangeListener(new javax.swing.event.ChangeListener() {
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                int selectedIndex = ContentTab.getSelectedIndex();
                String pageTitle = ContentTab.getTitleAt(selectedIndex);

                if (pageTitle.equals("Organization")) {
                    MenuBar.setVisible(true);
                } else if (pageTitle.equals("Profile")) {
                    MenuBar.setVisible(false);
                }
            }
        });

        setLockBool.setVisible(false);
        setLock.setVisible(false);

        if (Page == "Profile") {
            ContentTab.setSelectedComponent(Profile);
            JSONObject user = DB.ReadUserConfiguration();
            VM.UserInformation(user);
            VM.MainProfileSidePage(SideProfile, SideAccount, SideOrganization, SideSettings);

            switch (Op) {
                case "Account":
                    ProfileAccount(Op);
                    break;
                case "Organization":
                    ProfileOrganization(Op);
                    break;
                case "Settings":
                    ProfileSettings(Op);
                    break;
            }
        }
    }

    private void configureButtons(String result) {
        System.out.println(result);
        if (result != null && result.equals("Owner")) {
            jButton2.setVisible(false);
            jButton4.setVisible(true);
            jButton7.setVisible(true);
        } else {
            jButton4.setVisible(false);
            jButton2.setVisible(false);
        }
    }

    public MainFrame() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void ProfileAccount(String Op) {
        VM.ProfilePanelManagement(Op, ProfileAccountPanel, ProfileOrganizationPanel, ProfileSettingsPanel);
        VM.MainProfileAccountPage(MainProfileTitle, ProfileId, ProfileEmail, ProfilePassword, jLabel1, btnDiscard, btnSave);
        VM.MainProfileImage(ProfileImage);
        VM.MainProfileAccountChangeDisappear(NewEmail, NewPassword, btnDiscard, btnSave);
    }

    public void ProfileOrganization(String Op) {
        VM.ProfilePanelManagement(Op, ProfileAccountPanel, ProfileOrganizationPanel, ProfileSettingsPanel);
        VM.MainProfileOrganizationAbove(MainProfileTitle, orgComboBox, orgCreate, orgJoin, orgImage, orgTitle, orgEnter, orgPrevious, orgIndex, orgNext);
        DB.GetOrganizationList(orgComboBox);
        String selectedText = (String) orgComboBox.getSelectedItem();
        orgTitle.setText("Organization: " + selectedText);
        int maxItems = orgComboBox.getModel().getSize();
        int selectedIndex = orgComboBox.getSelectedIndex(); // Get the initial selected index
        orgIndex.setText(selectedIndex + 1 + " out of " + maxItems); // Display the initial selected index

        orgComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = orgComboBox.getSelectedIndex(); // Update the selected index
                if (selectedIndex >= maxItems) {
                    System.out.println("Selected index is out of range: " + selectedIndex);
                    orgComboBox.setSelectedIndex(0);
                } else {
                    System.out.println("Selected index is within range: " + selectedIndex);
                }
                orgIndex.setText(selectedIndex + 1 + " out of " + maxItems); // Update the label
            }
        });
    }

    public void ProfileSettings(String Op) {
        VM.ProfilePanelManagement(Op, ProfileAccountPanel, ProfileOrganizationPanel, ProfileSettingsPanel);
        VM.MainProfileSettingsPage(MainProfileTitle, setLock, setLockBool, setStaySI, setStaySIBool);
    }

    private int mouseX, mouseY;

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        app_bar = new javax.swing.JPanel();
        btn_exit = new javax.swing.JLabel();
        btn_minimize = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        MenuBar = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        Account = new javax.swing.JLabel();
        Help = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        ContentTab = new javax.swing.JTabbedPane();
        Organization = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jSeparator7 = new javax.swing.JSeparator();
        ORGtxtTeam = new javax.swing.JLabel();
        ORGtxtOwner = new javax.swing.JLabel();
        ORGlblOwnerIcon = new javax.swing.JLabel();
        ORGlblOwnerName = new javax.swing.JLabel();
        lblMember = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        OrgConTab = new javax.swing.JTabbedPane();
        OrgConWelcome = new javax.swing.JPanel();
        OrgWelIcon = new javax.swing.JLabel();
        OrgWelTitle = new javax.swing.JLabel();
        OrgConTodo = new javax.swing.JPanel();
        todoDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        todoTable = new javax.swing.JTable();
        todoUpdate = new javax.swing.JButton();
        todoSave = new javax.swing.JButton();
        OrgConInventory = new javax.swing.JPanel();
        inventoryDelete = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        inventoryTable = new javax.swing.JTable();
        inventoryUpdate = new javax.swing.JButton();
        inventorySave = new javax.swing.JButton();
        inventorySearch = new javax.swing.JTextField();
        inventoryComboBox = new javax.swing.JComboBox();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        OrgConContact = new javax.swing.JPanel();
        contactDelete = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        contactTable = new javax.swing.JTable();
        contactUpdate = new javax.swing.JButton();
        contactSave = new javax.swing.JButton();
        OrgConTrack = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        OrgConCustomer = new javax.swing.JPanel();
        customerDelete = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        customerTable = new javax.swing.JTable();
        customerUpdate = new javax.swing.JButton();
        customerSave = new javax.swing.JButton();
        OrgConSettings = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jPanel11 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        OrgConCalendar = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        calendarUpdate = new javax.swing.JButton();
        calendarAdd = new javax.swing.JButton();
        calendarDelete = new javax.swing.JButton();
        OrgConOther = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jScrollPane8 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        jButton6 = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jSeparator6 = new javax.swing.JSeparator();
        ORGtxtName = new javax.swing.JLabel();
        ORGtxtWelcome = new javax.swing.JLabel();
        ORGtxtTodo = new javax.swing.JLabel();
        ORGtxtInventory = new javax.swing.JLabel();
        ORGtxtContact = new javax.swing.JLabel();
        ORGtxtCalendar = new javax.swing.JLabel();
        ORGtxtTrack = new javax.swing.JLabel();
        ORGtxtCustomer = new javax.swing.JLabel();
        ORGtxtSettings = new javax.swing.JLabel();
        ORGtxtOther = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jSeparator8 = new javax.swing.JSeparator();
        ORGtxtNav = new javax.swing.JLabel();
        Profile = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jSeparator3 = new javax.swing.JSeparator();
        SideProfile = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        SideOrganization = new javax.swing.JLabel();
        SideAccount = new javax.swing.JLabel();
        SideSettings = new javax.swing.JLabel();
        MainProfileTitle = new javax.swing.JLabel();
        ProfileOrganizationPanel = new javax.swing.JPanel();
        orgCreate = new javax.swing.JButton();
        orgJoin = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        orgImage = new javax.swing.JLabel();
        orgTitle = new javax.swing.JLabel();
        orgEnter = new javax.swing.JButton();
        orgComboBox = new javax.swing.JComboBox();
        orgIndex = new javax.swing.JLabel();
        orgPrevious = new javax.swing.JButton();
        orgNext = new javax.swing.JButton();
        ProfileAccountPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        ProfileImage = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        ProfileId = new javax.swing.JLabel();
        ProfileEmail = new javax.swing.JLabel();
        ProfilePassword = new javax.swing.JLabel();
        btnChangeInformation = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnDiscard = new javax.swing.JButton();
        NewEmail = new javax.swing.JTextField();
        NewPassword = new javax.swing.JTextField();
        ProfileSettingsPanel = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        setLockBool = new javax.swing.JRadioButton();
        setStaySIBool = new javax.swing.JRadioButton();
        setLock = new javax.swing.JLabel();
        setStaySI = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jSeparator5 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1512, 982));
        setUndecorated(true);
        addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                formFocusLost(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        app_bar.setBackground(new java.awt.Color(153, 153, 255));
        app_bar.setAlignmentX(0.0F);
        app_bar.setAlignmentY(0.0F);
        app_bar.setPreferredSize(new java.awt.Dimension(1512, 50));
        app_bar.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                app_barMouseDragged(evt);
            }
        });
        app_bar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                app_barMousePressed(evt);
            }
        });

        btn_exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/exit.png"))); // NOI18N
        btn_exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_exitMouseClicked(evt);
            }
        });

        btn_minimize.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/minimize.png"))); // NOI18N
        btn_minimize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_minimizeMouseClicked(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/Lavender POS.png"))); // NOI18N

        javax.swing.GroupLayout app_barLayout = new javax.swing.GroupLayout(app_bar);
        app_bar.setLayout(app_barLayout);
        app_barLayout.setHorizontalGroup(
            app_barLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(app_barLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel2)
                .addGap(1144, 1144, 1144)
                .addComponent(btn_minimize)
                .addGap(10, 10, 10)
                .addComponent(btn_exit))
        );
        app_barLayout.setVerticalGroup(
            app_barLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btn_minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btn_exit, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        getContentPane().add(app_bar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1520, -1));

        MenuBar.setBackground(new java.awt.Color(153, 153, 255));
        MenuBar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        MenuBar.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 0, 390, 10));
        MenuBar.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 390, 10));

        Account.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        Account.setText("Account");
        Account.setAlignmentY(0.0F);
        Account.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AccountMouseClicked(evt);
            }
        });
        MenuBar.add(Account, new org.netbeans.lib.awtextra.AbsoluteConstraints(1400, 0, -1, 40));

        Help.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        Help.setText("Help");
        Help.setAlignmentY(0.0F);
        Help.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HelpMouseClicked(evt);
            }
        });
        MenuBar.add(Help, new org.netbeans.lib.awtextra.AbsoluteConstraints(1310, 0, -1, 40));

        getContentPane().add(MenuBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 1520, 40));

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ContentTab.setAlignmentX(0.0F);
        ContentTab.setAlignmentY(0.0F);
        ContentTab.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                ContentTabStateChanged(evt);
            }
        });
        ContentTab.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                ContentTabPropertyChange(evt);
            }
        });
        ContentTab.addVetoableChangeListener(new java.beans.VetoableChangeListener() {
            public void vetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {
                ContentTabVetoableChange(evt);
            }
        });

        Organization.setBackground(new java.awt.Color(255, 255, 255));
        Organization.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setAlignmentX(0.0F);
        jPanel6.setAlignmentY(0.0F);

        ORGtxtTeam.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ORGtxtTeam.setText("jLabel3");

        ORGtxtOwner.setText("jLabel11");

        ORGlblOwnerIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/icon_small.png"))); // NOI18N

        ORGlblOwnerName.setText("jLabel13");

        lblMember.setText("jLabel3");
        lblMember.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMemberMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ORGtxtTeam, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(ORGlblOwnerIcon)
                                .addGap(18, 18, 18)
                                .addComponent(ORGlblOwnerName)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jSeparator7, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ORGtxtOwner)))
                        .addGap(0, 9, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblMember)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(ORGtxtTeam, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator7, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ORGtxtOwner)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(ORGlblOwnerIcon))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(ORGlblOwnerName)))
                .addGap(27, 27, 27)
                .addComponent(lblMember)
                .addContainerGap(640, Short.MAX_VALUE))
        );

        Organization.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1220, 30, 290, 860));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setAlignmentX(0.0F);
        jPanel7.setAlignmentY(0.0F);
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        OrgConWelcome.setBackground(new java.awt.Color(255, 255, 255));
        OrgConWelcome.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        OrgWelIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        OrgWelIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/Organization.png"))); // NOI18N
        OrgWelIcon.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        OrgConWelcome.add(OrgWelIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 900, 320));

        OrgWelTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        OrgWelTitle.setText("jLabel4");
        OrgConWelcome.add(OrgWelTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 900, -1));

        OrgConTab.addTab("tab1", OrgConWelcome);

        OrgConTodo.setBackground(new java.awt.Color(255, 255, 255));
        OrgConTodo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        todoDelete.setBackground(new java.awt.Color(255, 102, 102));
        todoDelete.setText("jButton2");
        todoDelete.setBorder(null);
        todoDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                todoDeleteActionPerformed(evt);
            }
        });
        OrgConTodo.add(todoDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 10, 230, 47));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(null);

        todoTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        todoTable.setGridColor(new java.awt.Color(0, 0, 0));
        jScrollPane1.setViewportView(todoTable);

        OrgConTodo.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 80, 826, 700));

        todoUpdate.setBackground(new java.awt.Color(204, 204, 255));
        todoUpdate.setText("jButton2");
        todoUpdate.setBorder(null);
        todoUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                todoUpdateActionPerformed(evt);
            }
        });
        OrgConTodo.add(todoUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 230, 47));

        todoSave.setBackground(new java.awt.Color(153, 255, 153));
        todoSave.setText("jButton2");
        todoSave.setBorder(null);
        todoSave.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                todoSaveMouseClicked(evt);
            }
        });
        todoSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                todoSaveActionPerformed(evt);
            }
        });
        OrgConTodo.add(todoSave, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, 230, 47));

        OrgConTab.addTab("tab2", OrgConTodo);

        OrgConInventory.setBackground(new java.awt.Color(255, 255, 255));
        OrgConInventory.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        inventoryDelete.setBackground(new java.awt.Color(255, 102, 102));
        inventoryDelete.setText("Delete");
        inventoryDelete.setBorder(null);
        inventoryDelete.setPreferredSize(new java.awt.Dimension(44, 17));
        inventoryDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inventoryDeleteActionPerformed(evt);
            }
        });
        OrgConInventory.add(inventoryDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 10, 220, 47));

        jScrollPane4.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane4.setBorder(null);

        inventoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        inventoryTable.setGridColor(new java.awt.Color(0, 0, 0));
        jScrollPane4.setViewportView(inventoryTable);

        OrgConInventory.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 80, 826, 620));

        inventoryUpdate.setBackground(new java.awt.Color(204, 204, 255));
        inventoryUpdate.setText("Update");
        inventoryUpdate.setBorder(null);
        inventoryUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inventoryUpdateActionPerformed(evt);
            }
        });
        OrgConInventory.add(inventoryUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 220, 47));

        inventorySave.setBackground(new java.awt.Color(153, 255, 153));
        inventorySave.setText("Add");
        inventorySave.setBorder(null);
        inventorySave.setPreferredSize(new java.awt.Dimension(44, 17));
        inventorySave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inventorySaveActionPerformed(evt);
            }
        });
        OrgConInventory.add(inventorySave, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, 220, 47));

        inventorySearch.setAlignmentX(0.0F);
        inventorySearch.setAlignmentY(0.0F);
        inventorySearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                inventorySearchKeyTyped(evt);
            }
        });
        OrgConInventory.add(inventorySearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 720, 260, 60));

        inventoryComboBox.setBorder(null);
        inventoryComboBox.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                inventoryComboBoxItemStateChanged(evt);
            }
        });
        OrgConInventory.add(inventoryComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 720, 290, 60));

        jLabel19.setText("Search");
        OrgConInventory.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 717, 80, 60));

        jLabel20.setText("Inventory");
        OrgConInventory.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(479, 720, 80, 60));

        OrgConTab.addTab("tab3", OrgConInventory);

        OrgConContact.setBackground(new java.awt.Color(255, 255, 255));
        OrgConContact.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        contactDelete.setBackground(new java.awt.Color(255, 102, 102));
        contactDelete.setText("jButton2");
        contactDelete.setBorder(null);
        contactDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactDeleteActionPerformed(evt);
            }
        });
        OrgConContact.add(contactDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 10, 230, 47));

        jScrollPane3.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane3.setBorder(null);

        contactTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        contactTable.setGridColor(new java.awt.Color(0, 0, 0));
        jScrollPane3.setViewportView(contactTable);

        OrgConContact.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 80, 826, 700));

        contactUpdate.setBackground(new java.awt.Color(204, 204, 255));
        contactUpdate.setText("jButton2");
        contactUpdate.setBorder(null);
        contactUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactUpdateActionPerformed(evt);
            }
        });
        OrgConContact.add(contactUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 230, 47));

        contactSave.setBackground(new java.awt.Color(153, 255, 153));
        contactSave.setText("jButton2");
        contactSave.setBorder(null);
        contactSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactSaveActionPerformed(evt);
            }
        });
        OrgConContact.add(contactSave, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, 230, 47));

        OrgConTab.addTab("tab4", OrgConContact);

        OrgConTrack.setBackground(new java.awt.Color(255, 255, 255));
        OrgConTrack.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane7.setViewportView(jTable3);

        OrgConTrack.add(jScrollPane7, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 92, 850, 684));

        jButton10.setBackground(new java.awt.Color(255, 102, 102));
        jButton10.setText("Delete");
        jButton10.setBorder(null);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        OrgConTrack.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 20, 200, 51));

        jButton11.setBackground(new java.awt.Color(204, 204, 255));
        jButton11.setText("Update");
        jButton11.setBorder(null);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        OrgConTrack.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 220, 51));

        jButton12.setBackground(new java.awt.Color(153, 255, 153));
        jButton12.setText("Add");
        jButton12.setBorder(null);
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        OrgConTrack.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 20, 220, 51));

        OrgConTab.addTab("tab5", OrgConTrack);

        OrgConCustomer.setBackground(new java.awt.Color(255, 255, 255));
        OrgConCustomer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        customerDelete.setBackground(new java.awt.Color(255, 102, 102));
        customerDelete.setText("jButton2");
        customerDelete.setBorder(null);
        customerDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerDeleteActionPerformed(evt);
            }
        });
        OrgConCustomer.add(customerDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 10, 230, 47));

        jScrollPane5.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane5.setBorder(null);

        customerTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        customerTable.setGridColor(new java.awt.Color(0, 0, 0));
        jScrollPane5.setViewportView(customerTable);

        OrgConCustomer.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 80, 826, 700));

        customerUpdate.setBackground(new java.awt.Color(204, 204, 255));
        customerUpdate.setText("jButton2");
        customerUpdate.setBorder(null);
        customerUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerUpdateActionPerformed(evt);
            }
        });
        OrgConCustomer.add(customerUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 230, 47));

        customerSave.setBackground(new java.awt.Color(153, 255, 153));
        customerSave.setText("jButton2");
        customerSave.setBorder(null);
        customerSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerSaveActionPerformed(evt);
            }
        });
        OrgConCustomer.add(customerSave, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, 230, 47));

        OrgConTab.addTab("tab6", OrgConCustomer);

        OrgConSettings.setBackground(new java.awt.Color(255, 255, 255));
        OrgConSettings.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(222, 222, 254));

        jLabel6.setText("Members");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });

        jLabel7.setText("Security");
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel7MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(556, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        OrgConSettings.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 890, 60));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));

        jLabel8.setText("Members");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane6.setViewportView(jTable2);

        jButton3.setBackground(new java.awt.Color(144, 254, 119));
        jButton3.setText("Add");
        jButton3.setBorder(null);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(253, 88, 88));
        jButton4.setText("Delete");
        jButton4.setBorder(null);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 809, Short.MAX_VALUE)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(60, 60, 60)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(51, 51, 51))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 511, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(179, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("tab1", jPanel11);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setText("Security");

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/Organization.png"))); // NOI18N

        jLabel11.setText("Name :");

        jLabel12.setText("Invite Link :");

        jLabel13.setText("Owner :");

        jLabel17.setText("New Name :");

        jLabel18.setText("New Invite Link :");

        jButton2.setBackground(new java.awt.Color(194, 173, 234));
        jButton2.setText("Change Info");
        jButton2.setBorder(null);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(169, 254, 131));
        jButton5.setText("Save Changes");
        jButton5.setBorder(null);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(254, 132, 132));
        jButton7.setText("Leave");
        jButton7.setBorder(null);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel9))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(313, 313, 313)
                        .addComponent(jLabel10)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel12Layout.createSequentialGroup()
                                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                                        .addComponent(jLabel12)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 385, Short.MAX_VALUE)
                                        .addComponent(jLabel18))
                                    .addGroup(jPanel12Layout.createSequentialGroup()
                                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel12Layout.createSequentialGroup()
                                                .addComponent(jLabel11)
                                                .addGap(72, 72, 72)
                                                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel15)
                                                    .addComponent(jLabel16)
                                                    .addGroup(jPanel12Layout.createSequentialGroup()
                                                        .addComponent(jLabel14)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 347, Short.MAX_VALUE)
                                                        .addComponent(jLabel17))))
                                            .addComponent(jLabel13))
                                        .addGap(22, 22, 22)))
                                .addGap(12, 12, 12)
                                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel12Layout.createSequentialGroup()
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(42, 42, 42))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel9)
                .addGap(41, 41, 41)
                .addComponent(jLabel10)
                .addGap(18, 18, 18)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jLabel14)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17))
                .addGap(18, 18, 18)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel15)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18))
                .addGap(19, 19, 19)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jLabel16))
                .addGap(36, 36, 36)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(139, 139, 139)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(167, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("tab2", jPanel12);

        OrgConSettings.add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-6, 24, 900, 890));

        OrgConTab.addTab("tab7", OrgConSettings);

        OrgConCalendar.setBackground(new java.awt.Color(255, 255, 255));
        OrgConCalendar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setText("Date :");
        OrgConCalendar.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(jTable1);

        OrgConCalendar.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 76, 830, 580));
        OrgConCalendar.add(jDateChooser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 230, 30));

        calendarUpdate.setBackground(new java.awt.Color(204, 204, 255));
        calendarUpdate.setText("Update");
        calendarUpdate.setBorder(null);
        calendarUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calendarUpdateActionPerformed(evt);
            }
        });
        OrgConCalendar.add(calendarUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 690, 230, 47));

        calendarAdd.setBackground(new java.awt.Color(153, 255, 153));
        calendarAdd.setText("Add");
        calendarAdd.setBorder(null);
        calendarAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calendarAddActionPerformed(evt);
            }
        });
        OrgConCalendar.add(calendarAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 690, 230, 47));

        calendarDelete.setBackground(new java.awt.Color(255, 102, 102));
        calendarDelete.setText("Delete");
        calendarDelete.setBorder(null);
        calendarDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calendarDeleteActionPerformed(evt);
            }
        });
        OrgConCalendar.add(calendarDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 690, 230, 47));

        OrgConTab.addTab("tab8", OrgConCalendar);

        OrgConOther.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setText("Table");

        jLabel5.setText("* each organization can create one of their own table to store whatever they want ");

        jButton8.setBackground(new java.awt.Color(196, 161, 253));
        jButton8.setText("Create");
        jButton8.setBorder(null);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane8.setViewportView(jTable4);

        jButton6.setBackground(new java.awt.Color(209, 184, 255));
        jButton6.setText("Manage Data");
        jButton6.setBorder(null);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout OrgConOtherLayout = new javax.swing.GroupLayout(OrgConOther);
        OrgConOther.setLayout(OrgConOtherLayout);
        OrgConOtherLayout.setHorizontalGroup(
            OrgConOtherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(OrgConOtherLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(OrgConOtherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(OrgConOtherLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(OrgConOtherLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35))))
            .addGroup(OrgConOtherLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(OrgConOtherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 835, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 49, Short.MAX_VALUE))
        );
        OrgConOtherLayout.setVerticalGroup(
            OrgConOtherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(OrgConOtherLayout.createSequentialGroup()
                .addGroup(OrgConOtherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(OrgConOtherLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel3))
                    .addGroup(OrgConOtherLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButton8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 599, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(98, Short.MAX_VALUE))
        );

        OrgConTab.addTab("tab9", OrgConOther);

        jPanel7.add(OrgConTab, new org.netbeans.lib.awtextra.AbsoluteConstraints(-5, -25, 900, 890));

        Organization.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 110, 880, 780));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setAlignmentX(0.0F);
        jPanel8.setAlignmentY(0.0F);

        ORGtxtName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ORGtxtName.setText("jLabel3");

        ORGtxtWelcome.setText("jLabel6");
        ORGtxtWelcome.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtWelcomeMouseClicked(evt);
            }
        });

        ORGtxtTodo.setText("jLabel6");
        ORGtxtTodo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtTodoMouseClicked(evt);
            }
        });

        ORGtxtInventory.setText("jLabel6");
        ORGtxtInventory.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtInventoryMouseClicked(evt);
            }
        });

        ORGtxtContact.setText("jLabel6");
        ORGtxtContact.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtContactMouseClicked(evt);
            }
        });

        ORGtxtCalendar.setText("jLabel6");
        ORGtxtCalendar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtCalendarMouseClicked(evt);
            }
        });

        ORGtxtTrack.setText("jLabel6");
        ORGtxtTrack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtTrackMouseClicked(evt);
            }
        });

        ORGtxtCustomer.setText("jLabel6");
        ORGtxtCustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtCustomerMouseClicked(evt);
            }
        });

        ORGtxtSettings.setText("jLabel6");
        ORGtxtSettings.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtSettingsMouseClicked(evt);
            }
        });

        ORGtxtOther.setText("jLabel6");
        ORGtxtOther.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ORGtxtOtherMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ORGtxtOther, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ORGtxtName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(ORGtxtWelcome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ORGtxtTodo, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                            .addComponent(ORGtxtInventory, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                            .addComponent(ORGtxtContact, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                            .addComponent(ORGtxtCalendar, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                            .addComponent(ORGtxtTrack, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                            .addComponent(ORGtxtCustomer, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                            .addComponent(ORGtxtSettings, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                            .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(ORGtxtName, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ORGtxtWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ORGtxtTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ORGtxtInventory, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ORGtxtContact, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ORGtxtCalendar, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ORGtxtTrack, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ORGtxtCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ORGtxtOther, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 195, Short.MAX_VALUE)
                .addComponent(ORGtxtSettings, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        Organization.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 270, 860));

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));

        ORGtxtNav.setText("jLabel3");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ORGtxtNav, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jSeparator8, javax.swing.GroupLayout.PREFERRED_SIZE, 826, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addComponent(ORGtxtNav, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator8, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Organization.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, 880, 80));

        ContentTab.addTab("tab2", Organization);

        Profile.setBackground(new java.awt.Color(255, 255, 255));
        Profile.setAlignmentX(0.0F);
        Profile.setAlignmentY(0.0F);
        Profile.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setAlignmentX(0.0F);
        jPanel2.setAlignmentY(0.0F);

        jSeparator3.setForeground(new java.awt.Color(255, 255, 255));
        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator3.setToolTipText("");
        jSeparator3.setAlignmentX(0.0F);
        jSeparator3.setAlignmentY(0.0F);

        SideProfile.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        SideProfile.setText("Profile");
        SideProfile.setAlignmentY(0.0F);

        SideOrganization.setText("Account");
        SideOrganization.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SideOrganizationMouseClicked(evt);
            }
        });

        SideAccount.setText("Account");
        SideAccount.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SideAccountMouseClicked(evt);
            }
        });

        SideSettings.setText("Account");
        SideSettings.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SideSettingsMouseClicked(evt);
            }
        });

        MainProfileTitle.setText("Profile");
        MainProfileTitle.setAlignmentY(0.0F);

        ProfileOrganizationPanel.setBackground(new java.awt.Color(255, 255, 255));
        ProfileOrganizationPanel.setForeground(new java.awt.Color(255, 255, 255));

        orgCreate.setBackground(new java.awt.Color(204, 204, 255));
        orgCreate.setText("jButton2");
        orgCreate.setBorder(null);
        orgCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orgCreateActionPerformed(evt);
            }
        });

        orgJoin.setBackground(new java.awt.Color(204, 204, 255));
        orgJoin.setText("jButton2");
        orgJoin.setBorder(null);
        orgJoin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orgJoinActionPerformed(evt);
            }
        });

        jPanel5.setBackground(new java.awt.Color(204, 204, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel5.setAlignmentX(0.0F);
        jPanel5.setAlignmentY(0.0F);

        orgImage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/Organization.png"))); // NOI18N

        orgTitle.setText("jLabel3");

        orgEnter.setBackground(new java.awt.Color(153, 255, 153));
        orgEnter.setText("jButton2");
        orgEnter.setBorder(null);
        orgEnter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orgEnterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addComponent(orgImage)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(82, 82, 82)
                        .addComponent(orgTitle)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(orgEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(orgImage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(101, 101, 101)
                .addComponent(orgTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 132, Short.MAX_VALUE)
                .addComponent(orgEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        orgComboBox.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                orgComboBoxItemStateChanged(evt);
            }
        });
        orgComboBox.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                orgComboBoxPropertyChange(evt);
            }
        });
        orgComboBox.addVetoableChangeListener(new java.beans.VetoableChangeListener() {
            public void vetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {
                orgComboBoxVetoableChange(evt);
            }
        });

        orgIndex.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        orgIndex.setText("jLabel6");

        orgPrevious.setBackground(new java.awt.Color(204, 204, 255));
        orgPrevious.setText("jButton2");
        orgPrevious.setBorder(null);
        orgPrevious.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                orgPreviousMouseClicked(evt);
            }
        });
        orgPrevious.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orgPreviousActionPerformed(evt);
            }
        });

        orgNext.setBackground(new java.awt.Color(204, 204, 255));
        orgNext.setText("jButton2");
        orgNext.setBorder(null);
        orgNext.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                orgNextMouseClicked(evt);
            }
        });
        orgNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orgNextActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ProfileOrganizationPanelLayout = new javax.swing.GroupLayout(ProfileOrganizationPanel);
        ProfileOrganizationPanel.setLayout(ProfileOrganizationPanelLayout);
        ProfileOrganizationPanelLayout.setHorizontalGroup(
            ProfileOrganizationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfileOrganizationPanelLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(ProfileOrganizationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(ProfileOrganizationPanelLayout.createSequentialGroup()
                        .addComponent(orgPrevious, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(orgIndex, javax.swing.GroupLayout.PREFERRED_SIZE, 726, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(orgNext, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(ProfileOrganizationPanelLayout.createSequentialGroup()
                        .addComponent(orgComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(444, 444, 444)
                        .addComponent(orgCreate, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(orgJoin, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        ProfileOrganizationPanelLayout.setVerticalGroup(
            ProfileOrganizationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfileOrganizationPanelLayout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addGroup(ProfileOrganizationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(orgIndex, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(ProfileOrganizationPanelLayout.createSequentialGroup()
                        .addGroup(ProfileOrganizationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(ProfileOrganizationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(orgCreate, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(orgComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(orgJoin, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(36, 36, 36)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(ProfileOrganizationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(ProfileOrganizationPanelLayout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(orgPrevious, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProfileOrganizationPanelLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(orgNext, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(289, Short.MAX_VALUE))
        );

        ProfileAccountPanel.setBackground(new java.awt.Color(255, 255, 255));
        ProfileAccountPanel.setForeground(new java.awt.Color(255, 255, 255));

        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        jPanel1.setAlignmentX(0.0F);
        jPanel1.setAlignmentY(0.0F);
        jPanel1.setPreferredSize(new java.awt.Dimension(200, 200));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ProfileImage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/Profile.png"))); // NOI18N
        ProfileImage.setAlignmentY(0.0F);
        jPanel1.add(ProfileImage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Profile Image");

        jButton1.setBackground(new java.awt.Color(153, 153, 255));
        jButton1.setText("Change Profile Image");
        jButton1.setActionCommand("btnChangeImage");
        jButton1.setAlignmentY(0.0F);
        jButton1.setBorder(null);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        ProfileId.setText("jLabel3");

        ProfileEmail.setText("jLabel3");

        ProfilePassword.setText("jLabel3");

        btnChangeInformation.setBackground(new java.awt.Color(153, 153, 255));
        btnChangeInformation.setText("Change Profile Information");
        btnChangeInformation.setAlignmentY(0.0F);
        btnChangeInformation.setBorder(null);
        btnChangeInformation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChangeInformationActionPerformed(evt);
            }
        });

        btnSave.setBackground(new java.awt.Color(204, 255, 204));
        btnSave.setText("Save");
        btnSave.setAlignmentY(0.0F);
        btnSave.setBorder(null);
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnDiscard.setBackground(new java.awt.Color(255, 153, 153));
        btnDiscard.setText("Discard");
        btnDiscard.setAlignmentY(0.0F);
        btnDiscard.setBorder(null);
        btnDiscard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDiscardActionPerformed(evt);
            }
        });

        NewEmail.setBackground(new java.awt.Color(204, 204, 255));
        NewEmail.setForeground(new java.awt.Color(255, 255, 255));
        NewEmail.setText("New Email:");
        NewEmail.setAlignmentX(0.0F);
        NewEmail.setAlignmentY(0.0F);
        NewEmail.setBorder(null);
        NewEmail.setMargin(new java.awt.Insets(2, 12, 2, 12));
        NewEmail.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                NewEmailFocusGained(evt);
            }
        });

        NewPassword.setBackground(new java.awt.Color(204, 204, 255));
        NewPassword.setForeground(new java.awt.Color(255, 255, 255));
        NewPassword.setText("New Password:");
        NewPassword.setAlignmentX(0.0F);
        NewPassword.setAlignmentY(0.0F);
        NewPassword.setBorder(null);
        NewPassword.setMargin(new java.awt.Insets(2, 12, 2, 12));
        NewPassword.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                NewPasswordFocusGained(evt);
            }
        });
        NewPassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NewPasswordKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout ProfileAccountPanelLayout = new javax.swing.GroupLayout(ProfileAccountPanel);
        ProfileAccountPanel.setLayout(ProfileAccountPanelLayout);
        ProfileAccountPanelLayout.setHorizontalGroup(
            ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfileAccountPanelLayout.createSequentialGroup()
                .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ProfileAccountPanelLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(ProfileId, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 364, Short.MAX_VALUE)
                            .addComponent(ProfileEmail, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProfileAccountPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnChangeInformation, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 364, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ProfilePassword, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 364, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 149, Short.MAX_VALUE)
                .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(NewPassword, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(ProfileAccountPanelLayout.createSequentialGroup()
                        .addComponent(btnDiscard, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(105, 105, 105)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(NewEmail))
                .addContainerGap())
        );
        ProfileAccountPanelLayout.setVerticalGroup(
            ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfileAccountPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ProfileId, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(ProfileAccountPanelLayout.createSequentialGroup()
                        .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(ProfileAccountPanelLayout.createSequentialGroup()
                                .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(ProfileEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(NewEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(41, 41, 41)
                                .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(ProfilePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(NewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ProfileAccountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnChangeInformation, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDiscard, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(446, Short.MAX_VALUE))
        );

        ProfileSettingsPanel.setBackground(new java.awt.Color(255, 255, 255));
        ProfileSettingsPanel.setForeground(new java.awt.Color(255, 255, 255));

        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        setLockBool.setBackground(new java.awt.Color(255, 255, 255));
        setLockBool.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                setLockBoolMouseClicked(evt);
            }
        });

        setStaySIBool.setBackground(new java.awt.Color(255, 255, 255));
        setStaySIBool.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                setStaySIBoolMouseClicked(evt);
            }
        });

        setLock.setText("jLabel4");

        setStaySI.setText("jLabel5");

        jButton9.setBackground(new java.awt.Color(189, 153, 237));
        jButton9.setText("Log Out");
        jButton9.setBorder(null);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ProfileSettingsPanelLayout = new javax.swing.GroupLayout(ProfileSettingsPanel);
        ProfileSettingsPanel.setLayout(ProfileSettingsPanelLayout);
        ProfileSettingsPanelLayout.setHorizontalGroup(
            ProfileSettingsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfileSettingsPanelLayout.createSequentialGroup()
                .addGroup(ProfileSettingsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(ProfileSettingsPanelLayout.createSequentialGroup()
                        .addGap(273, 273, 273)
                        .addGroup(ProfileSettingsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(setLock)
                            .addComponent(setStaySI))
                        .addGap(132, 132, 132)
                        .addGroup(ProfileSettingsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(setLockBool, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                            .addComponent(setStaySIBool, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(493, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProfileSettingsPanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(143, 143, 143))
        );
        ProfileSettingsPanelLayout.setVerticalGroup(
            ProfileSettingsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfileSettingsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(145, 145, 145)
                .addGroup(ProfileSettingsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(ProfileSettingsPanelLayout.createSequentialGroup()
                        .addGroup(ProfileSettingsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(setLockBool)
                            .addComponent(setLock))
                        .addGap(39, 39, 39)
                        .addComponent(setStaySIBool))
                    .addComponent(setStaySI))
                .addGap(151, 151, 151)
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(319, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(SideProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jSeparator4)
                            .addComponent(SideOrganization, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(SideAccount, javax.swing.GroupLayout.DEFAULT_SIZE, 137, Short.MAX_VALUE)
                            .addComponent(SideSettings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jSeparator5)
                        .addContainerGap())
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(MainProfileTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(ProfileAccountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())))))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                    .addContainerGap(209, Short.MAX_VALUE)
                    .addComponent(ProfileOrganizationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1217, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, 20)))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                    .addContainerGap(227, Short.MAX_VALUE)
                    .addComponent(ProfileSettingsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, 20)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator3)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(SideProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(SideAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SideOrganization, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SideSettings, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(MainProfileTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ProfileAccountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 41, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ProfileOrganizationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap()))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                    .addContainerGap(67, Short.MAX_VALUE)
                    .addComponent(ProfileSettingsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(44, 44, 44)))
        );

        Profile.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 1440, 860));

        ContentTab.addTab("tab1", Profile);

        jPanel3.add(ContentTab, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -40, 1540, 990));
        ContentTab.getAccessibleContext().setAccessibleName("");

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 1520, 890));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn_exitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_exitMouseClicked
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btn_exitMouseClicked


    private void btn_minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_minimizeMouseClicked
        // TODO add your handling code here:
        setExtendedState(getExtendedState() | JFrame.ICONIFIED);
    }//GEN-LAST:event_btn_minimizeMouseClicked

    private void app_barMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_app_barMouseDragged
        // TODO add your handling code here:
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        int newX = x - mouseX;
        int newY = y - mouseY;
        setLocation(newX, newY);
    }//GEN-LAST:event_app_barMouseDragged

    private void app_barMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_app_barMousePressed
        // TODO add your handling code here:
        mouseX = evt.getXOnScreen() - getX();
        mouseY = evt.getYOnScreen() - getY();
    }//GEN-LAST:event_app_barMousePressed

    private void btnDiscardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDiscardActionPerformed
        // TODO add your handling code here:
        VM.MainProfileAccountChangeDisappear(NewEmail, NewPassword, btnDiscard, btnSave);

    }//GEN-LAST:event_btnDiscardActionPerformed

    private void NewPasswordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NewPasswordKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NewPasswordKeyPressed

    private void NewPasswordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NewPasswordFocusGained
        // TODO add your handling code here:
        NewPassword.setText("");
    }//GEN-LAST:event_NewPasswordFocusGained

    private void NewEmailFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NewEmailFocusGained
        // TODO add your handling code here:
        NewEmail.setText("");
    }//GEN-LAST:event_NewEmailFocusGained

    private void btnChangeInformationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangeInformationActionPerformed
        // TODO add your handling code here:
        VM.MainProfileAccountChange(NewEmail, NewPassword, btnDiscard, btnSave);
    }//GEN-LAST:event_btnChangeInformationActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // TODO add your handling code here:
        EmailChecker EC = new EmailChecker();
        
        String nuEmail = NewEmail.getText();
        String nuPassword = NewPassword.getText();
        if (EC.isValidEmail(nuEmail)) {
        Result = DB.UpdateProfileAccount(nuEmail, nuPassword);
        if (Result == "Success") {
            JSONObject user = DB.ReadUserConfiguration();
            VM.UserInformation(user);
            VM.MainProfileSidePage(SideProfile, SideAccount, SideOrganization, SideSettings);
            VM.MainProfileAccountPage(MainProfileTitle, ProfileId, ProfileEmail, ProfilePassword, jLabel1, btnDiscard, btnSave);
            VM.MainProfileAccountChangeDisappear(NewEmail, NewPassword, btnDiscard, btnSave);
            ToastNotification toast = new ToastNotification(Result, 2000);
            toast.showToast();
        } else {
            ToastNotification toast = new ToastNotification(Result, 2000);
            toast.showToast();
        }
        }
        else {
            JOptionPane.showMessageDialog(this, "Not a valid Email");
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        JFileChooser chooser = new JFileChooser();
        chooser.showOpenDialog(null);
        File f = chooser.getSelectedFile();
        String path = f.getAbsolutePath();
        try {
            BufferedImage bi = ImageIO.read(new File(path));
            Image img = bi.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            ImageIcon icon = new ImageIcon(img);
            ProfileImage.setIcon(icon);
            DB.UserProfile(path);
            ToastNotification toast = new ToastNotification("Save", 2000);
            toast.showToast();
        } catch (IOException ex) {
            Logger.getLogger(MainFrame.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void SideAccountMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SideAccountMouseClicked
        // TODO add your handling code here:
        String Op = "Account";
        ProfileAccount(Op);
    }//GEN-LAST:event_SideAccountMouseClicked

    private void SideOrganizationMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SideOrganizationMouseClicked
        // TODO add your handling code here:
        String Op = "Organization";
        ProfileOrganization(Op);
    }//GEN-LAST:event_SideOrganizationMouseClicked

    private void orgJoinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orgJoinActionPerformed
        // TODO add your handling code here:
        String Page = "JOrganization";
        LoginFrame Org = new LoginFrame(Page);
        Org.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_orgJoinActionPerformed

    private void orgCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orgCreateActionPerformed
        // TODO add your handling code here:
        String Page = "COrganization";
        LoginFrame Org = new LoginFrame(Page);
        Org.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_orgCreateActionPerformed

    private void orgNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orgNextActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_orgNextActionPerformed

    private void orgPreviousActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orgPreviousActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_orgPreviousActionPerformed

    private void orgEnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orgEnterActionPerformed
        // TODO add your handling code here:
        String selectedOrganization = (String) orgComboBox.getSelectedItem();

        if (selectedOrganization == null || selectedOrganization.equals("")) {
            JOptionPane.showMessageDialog(this, "You are not currently in any organization, Create or Join one ...");
        } else {
            ContentTab.setSelectedComponent(Organization);
            VM.organizationSetup(selectedOrganization, ORGtxtName, ORGtxtWelcome, ORGtxtTodo, ORGtxtInventory, ORGtxtContact, ORGtxtCalendar, ORGtxtTrack, ORGtxtCustomer, ORGtxtSettings, ORGtxtNav, ORGtxtTeam, ORGtxtOwner, ORGlblOwnerIcon, ORGlblOwnerName, lblMember, ORGtxtOther);
            OrgContent(selectedOrganization, "Welcome");
            DB.WriteOrgConfiguration(selectedOrganization);
            DB.setOwner(ORGlblOwnerName);
        }
    }//GEN-LAST:event_orgEnterActionPerformed

    public void OrgContent(String selectedOrganization, String Op) {
        switch (Op) {
            case "Welcome":
                OrgConTab.setSelectedComponent(OrgConWelcome);

                VM.organizationWelcome(selectedOrganization, OrgWelIcon, OrgWelTitle, ORGtxtNav);
                break;
            case "Todo":
                OrgConTab.setSelectedComponent(OrgConTodo);
                VM.organizationTodo(ORGtxtNav, todoUpdate, todoSave, todoDelete);
                Timer timerTodo = new Timer();
                timerTodo.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        VM.organizationTodoTable(todoTable, selectedOrganization);
                    }
                }, 0, 5000);
                break;
            case "Inventory":
                OrgConTab.setSelectedComponent(OrgConInventory);
                VM.organizationInventory(ORGtxtNav, inventoryUpdate, inventorySave, inventoryDelete, inventorySearch, inventoryComboBox);
                Timer timerInventory = new Timer();
                timerInventory.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        String inventory = (String) inventoryComboBox.getSelectedItem();
                        String search = inventorySearch.getText();
                        if (search.isEmpty()) {
                            VM.organizationInventoryTable(inventory, inventoryTable, selectedOrganization);
                        } else {
                            VM.organizationInventoryTableSearch(search, inventory, inventoryTable, selectedOrganization);
                        }

                    }
                }, 0, 5000);
                break;
            case "Calendar":
                OrgConTab.setSelectedComponent(OrgConCalendar);

                VM.organizationCalendar(ORGtxtNav, jLabel4, jDateChooser1, jTable1, calendarUpdate, calendarAdd, calendarDelete);

                Timer timerCalendar = new Timer();
                timerCalendar.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        DB.organizationCalendarTable(jTable1, selectedOrganization);
                    }
                }, 0, 5000);
                break;
            case "Contact":
                OrgConTab.setSelectedComponent(OrgConContact);
                VM.organizationContact(ORGtxtNav, contactUpdate, contactSave, contactDelete);
                Timer timerContact = new Timer();
                timerContact.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        VM.organizationContactTable(contactTable, selectedOrganization);
                    }
                }, 0, 5000);
                break;
            case "Track":
                OrgConTab.setSelectedComponent(OrgConTrack);
                VM.organizationTrack(ORGtxtNav);

                Timer timerTrack = new Timer();
                timerTrack.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        DB.organizationTrackTable(jTable3, selectedOrganization);
                    }
                }, 0, 5000);
                break;
            case "Customer":
                OrgConTab.setSelectedComponent(OrgConCustomer);
                VM.organizationCustomer(ORGtxtNav, customerUpdate, customerSave, customerDelete);
                Timer timerCustomer = new Timer();
                timerCustomer.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        VM.organizationCustomerTable(customerTable, selectedOrganization);
                    }
                }, 0, 5000);
                break;
            case "Other":
                OrgConTab.setSelectedComponent(OrgConOther);
                VM.organizationOther(ORGtxtNav, jLabel3, jLabel5, jLabel21, jButton8, jButton6, jTable4);
                Timer timerOther = new Timer();
                timerOther.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        DB.organizationSearch(jLabel21);
                        if (jLabel21.getText() == "Table not found.") {
                            jButton8.setVisible(true);
                            jButton6.setVisible(false);

                            jTable4.setModel(new DefaultTableModel());
                        } else {
                            jButton8.setVisible(false);
                            jButton6.setVisible(true);
                            DB.organizationOtherTable(jTable4, jLabel21.getText());
                        }
                    }
                }, 0, 5000);
                break;
            case "Settings":
                OrgConTab.setSelectedComponent(OrgConSettings);
                VM.organizationSettingsSecurity(jLabel9, jLabel10, jLabel11, jLabel12, jLabel13, jLabel14, jLabel15, jLabel16, jLabel17, jLabel18, jTextField2, jTextField3, jButton2, jButton5, jButton7);
                VM.organizationSettings(ORGtxtNav, jLabel6, jLabel7, jLabel8, jButton3, jButton4);
                DB.organizationSettings(jLabel14, jLabel15, jLabel16);
                String result = DB.ownerOrNot();
                configureButtons(result);
                Timer timerSettings = new Timer();
                timerSettings.scheduleAtFixedRate(new TimerTask() {
                    @Override
                    public void run() {
                        VM.organizationSettingsTable(jTable2, selectedOrganization);
                    }
                }, 0, 5000);
                break;
            default:
                break;
        }
    }

    private void SideSettingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SideSettingsMouseClicked
        // TODO add your handling code here:
        String Op = "Settings";
        ProfileSettings(Op);
    }//GEN-LAST:event_SideSettingsMouseClicked

    private void ORGtxtWelcomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtWelcomeMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Welcome";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtWelcomeMouseClicked

    private void ORGtxtTodoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtTodoMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Todo";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtTodoMouseClicked

    private void ORGtxtInventoryMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtInventoryMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Inventory";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtInventoryMouseClicked

    private void ORGtxtContactMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtContactMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Contact";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtContactMouseClicked

    private void ORGtxtCalendarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtCalendarMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Calendar";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtCalendarMouseClicked

    private void ORGtxtTrackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtTrackMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Track";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtTrackMouseClicked

    private void ORGtxtCustomerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtCustomerMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Customer";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtCustomerMouseClicked

    private void ORGtxtSettingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtSettingsMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Settings";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtSettingsMouseClicked

    private void todoDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_todoDeleteActionPerformed
        // TODO add your handling code here:

        DeleteTodo dTodo = new DeleteTodo();
        dTodo.setVisible(true);
    }//GEN-LAST:event_todoDeleteActionPerformed

    private void todoUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_todoUpdateActionPerformed
        // TODO add your handling code here:
        UpdateTodo uTodo = new UpdateTodo();
        uTodo.setVisible(true);
    }//GEN-LAST:event_todoUpdateActionPerformed

    private void todoSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_todoSaveActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_todoSaveActionPerformed

    private void contactDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactDeleteActionPerformed
        // TODO add your handling code here:
        DeleteContact dContact = new DeleteContact();
        dContact.setVisible(true);
    }//GEN-LAST:event_contactDeleteActionPerformed

    private void contactUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactUpdateActionPerformed
        // TODO add your handling code here:
        UpdateContact uContact = new UpdateContact();
        uContact.setVisible(true);
    }//GEN-LAST:event_contactUpdateActionPerformed

    private void contactSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactSaveActionPerformed
        // TODO add your handling code here:
        CreateContact cContact = new CreateContact();
        cContact.setVisible(true);

    }//GEN-LAST:event_contactSaveActionPerformed

    private void inventoryDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inventoryDeleteActionPerformed
        // TODO add your handling code here:
        DeleteProduct dProduct = new DeleteProduct();
        dProduct.setVisible(true);
    }//GEN-LAST:event_inventoryDeleteActionPerformed

    private void inventoryUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inventoryUpdateActionPerformed
        // TODO add your handling code here:
        UpdateProduct uProduct = null;
        try {
            uProduct = new UpdateProduct();
        } catch (IOException ex) {
            Logger.getLogger(MainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        uProduct.setVisible(true);
    }//GEN-LAST:event_inventoryUpdateActionPerformed

    private void inventorySaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inventorySaveActionPerformed
        // TODO add your handling code here:
        CreateProduct cProduct = new CreateProduct();
        cProduct.setVisible(true);
    }//GEN-LAST:event_inventorySaveActionPerformed

    private void customerDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerDeleteActionPerformed
        // TODO add your handling code here:

        DeleteCustomer dCustomer = new DeleteCustomer();
        dCustomer.setVisible(true);
    }//GEN-LAST:event_customerDeleteActionPerformed

    private void customerUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerUpdateActionPerformed
        // TODO add your handling code here:
        UpdateCustomer uCustomer = new UpdateCustomer();
        uCustomer.setVisible(true);
    }//GEN-LAST:event_customerUpdateActionPerformed

    private void customerSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerSaveActionPerformed
        // TODO add your handling code here:
        CreateCustomer cCustomer = new CreateCustomer();
        cCustomer.setVisible(true);
    }//GEN-LAST:event_customerSaveActionPerformed

    private void orgComboBoxPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_orgComboBoxPropertyChange
        // TODO add your handling code here:

    }//GEN-LAST:event_orgComboBoxPropertyChange

    private void orgComboBoxVetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {//GEN-FIRST:event_orgComboBoxVetoableChange
        // TODO add your handling code here:
    }//GEN-LAST:event_orgComboBoxVetoableChange

    private void orgComboBoxItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_orgComboBoxItemStateChanged
        // TODO add your handling code here:
        String selectedText = (String) orgComboBox.getSelectedItem();
        orgTitle.setText("Organization: " + selectedText);
    }//GEN-LAST:event_orgComboBoxItemStateChanged

    private void setLockBoolMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_setLockBoolMouseClicked
        // TODO add your handling code here:
        try {
            String folderPath = "src/lavenderpos_gui/Config";
            String filePath = folderPath + "/user.json";
            Path path = Paths.get(filePath);

            String content = new String(Files.readAllBytes(path));
            JSONObject resultJson = new JSONObject(content);

            String currentStayValue = resultJson.getString("uLock");
            String newStayValue = currentStayValue.equals("0") ? "1" : "0";

            resultJson.put("uLock", newStayValue);

            Files.write(path, resultJson.toString().getBytes());
            System.out.println("Updated uLock to " + newStayValue);

            DB.setLockBool(setLockBool.isSelected());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_setLockBoolMouseClicked

    private void setStaySIBoolMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_setStaySIBoolMouseClicked
        // TODO add your handling code here:
        try {
            String folderPath = "src/lavenderpos_gui/Config";
            String filePath = folderPath + "/user.json";
            Path path = Paths.get(filePath);

            String content = new String(Files.readAllBytes(path));
            JSONObject resultJson = new JSONObject(content);

            String currentStayValue = resultJson.getString("uStay");
            String newStayValue = currentStayValue.equals("0") ? "1" : "0";

            resultJson.put("uStay", newStayValue);

            Files.write(path, resultJson.toString().getBytes());
            System.out.println("Updated uStay to " + newStayValue);

            DB.setStaySignIn(setStaySIBool.isSelected());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_setStaySIBoolMouseClicked

    private void orgPreviousMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orgPreviousMouseClicked
        // TODO add your handling code here:
        int selectedIndex = orgComboBox.getSelectedIndex();
        if (selectedIndex > 0) {
            orgComboBox.setSelectedIndex(selectedIndex - 1);
        } else {
            orgComboBox.setSelectedIndex(orgComboBox.getItemCount() - 1);
        }
    }//GEN-LAST:event_orgPreviousMouseClicked

    private void orgNextMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orgNextMouseClicked
        // TODO add your handling code here:
        int selectedIndex = orgComboBox.getSelectedIndex();
        if (selectedIndex < orgComboBox.getItemCount() - 1) {
            orgComboBox.setSelectedIndex(selectedIndex + 1);
        } else {
            orgComboBox.setSelectedIndex(0);
        }
    }//GEN-LAST:event_orgNextMouseClicked

    private void todoSaveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_todoSaveMouseClicked
        // TODO add your handling code here:
        CreateTodo cTodo = new CreateTodo();
        cTodo.setVisible(true);
    }//GEN-LAST:event_todoSaveMouseClicked

    private void calendarUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calendarUpdateActionPerformed
        // TODO add your handling code here:
        UpdateCalendar uCalendar = new UpdateCalendar();
        uCalendar.setVisible(true);
    }//GEN-LAST:event_calendarUpdateActionPerformed

    private void calendarAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calendarAddActionPerformed
        // TODO add your handling code here:
        CreateCalendar cCalendar = new CreateCalendar();
        cCalendar.setVisible(true);
    }//GEN-LAST:event_calendarAddActionPerformed

    private void calendarDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calendarDeleteActionPerformed
        // TODO add your handling code here:

        DeleteCalendar dCalendar = new DeleteCalendar();
        dCalendar.setVisible(true);
    }//GEN-LAST:event_calendarDeleteActionPerformed

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
        jTabbedPane2.setSelectedComponent(jPanel11);
    }//GEN-LAST:event_jLabel6MouseClicked

    private void lblMemberMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMemberMouseClicked
        // TODO add your handling code here:
        OrgConTab.setSelectedComponent(OrgConSettings);
        jTabbedPane2.setSelectedComponent(jPanel11);
    }//GEN-LAST:event_lblMemberMouseClicked

    private void jLabel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel7MouseClicked
        // TODO add your handling code here:
        jTabbedPane2.setSelectedComponent(jPanel12);
    }//GEN-LAST:event_jLabel7MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        VM.changeInfo(jLabel17, jLabel18, jTextField2, jTextField3, jButton5);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void inventoryComboBoxItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_inventoryComboBoxItemStateChanged
        // TODO add your handling code here:

    }//GEN-LAST:event_inventoryComboBoxItemStateChanged

    private void inventorySearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_inventorySearchKeyTyped
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Inventory";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_inventorySearchKeyTyped

    private void ORGtxtOtherMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ORGtxtOtherMouseClicked
        // TODO add your handling code here:
        String selectedOrganization = ORGtxtName.getText();
        String Op = "Other";
        OrgContent(selectedOrganization, Op);
    }//GEN-LAST:event_ORGtxtOtherMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        String name = jTextField2.getText();
        String invite = jTextField3.getText();
        if (!name.isEmpty() || !invite.isEmpty()) {
            String target = jLabel14.getText();
            String result = DB.settingsChangeInfo(target, name, invite);

            if (result == "Success") {
                jLabel17.setVisible(false);
                jLabel18.setVisible(false);
                jTextField2.setVisible(false);
                jTextField3.setVisible(false);
                jButton5.setVisible(false);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please Fill Both Fields.");
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:

        String result = DB.leaveOrganization();
        if (result == "Success") {
            String Page = "Profile";
            String Op = "Organization";
            new MainFrame(Page, Op).setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        jTabbedPane2.setSelectedComponent(jPanel12);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        String target = "Table";
        String op = "create";
        CRUDTable crudTable = new CRUDTable(target, op);
        crudTable.setVisible(true);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        String target = "Row";
        String op = "create";
        CRUDTable crudTable = new CRUDTable(target, op);
        crudTable.setVisible(true);
    }//GEN-LAST:event_jButton6ActionPerformed


    private void formFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_formFocusLost
        // TODO add your handling code here:

    }//GEN-LAST:event_formFocusLost

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        String Page = "Login";
        LoginFrame lf = new LoginFrame(Page);
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton9ActionPerformed


    private void ContentTabPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_ContentTabPropertyChange

    }//GEN-LAST:event_ContentTabPropertyChange

    private void ContentTabStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_ContentTabStateChanged

    }//GEN-LAST:event_ContentTabStateChanged

    private void ContentTabVetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {//GEN-FIRST:event_ContentTabVetoableChange

    }//GEN-LAST:event_ContentTabVetoableChange

    private void HelpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HelpMouseClicked
        // TODO add your handling code here:
        String Page = "MoreLogin";
        LoginFrame lf = new LoginFrame(Page);
        lf.setVisible(true);
    }//GEN-LAST:event_HelpMouseClicked

    private void AccountMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AccountMouseClicked
        // TODO add your handling code here:
        String Page = "Profile";
        String Op = "Organization";
        this.dispose();
        new MainFrame(Page, Op).setVisible(true);

    }//GEN-LAST:event_AccountMouseClicked

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        // TODO add your handling code here:
        UpdateTrack ut = new UpdateTrack();
        ut.setVisible(true);
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        // TODO add your handling code here:

        CreateTrack ct = new CreateTrack();
        ct.setVisible(true);
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        DeleteTrack dt = new DeleteTrack();
        dt.setVisible(true);
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        DeleteMember dm = new DeleteMember();
        dm.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                String Page = "Profile";
                String Op = "Organization";
                new MainFrame(Page, Op).setVisible(true);
            }
        });
    }

    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Account;
    private javax.swing.JTabbedPane ContentTab;
    private javax.swing.JLabel Help;
    private javax.swing.JLabel MainProfileTitle;
    private javax.swing.JPanel MenuBar;
    private javax.swing.JTextField NewEmail;
    private javax.swing.JTextField NewPassword;
    private javax.swing.JLabel ORGlblOwnerIcon;
    private javax.swing.JLabel ORGlblOwnerName;
    private javax.swing.JLabel ORGtxtCalendar;
    private javax.swing.JLabel ORGtxtContact;
    private javax.swing.JLabel ORGtxtCustomer;
    private javax.swing.JLabel ORGtxtInventory;
    private javax.swing.JLabel ORGtxtName;
    private javax.swing.JLabel ORGtxtNav;
    private javax.swing.JLabel ORGtxtOther;
    private javax.swing.JLabel ORGtxtOwner;
    private javax.swing.JLabel ORGtxtSettings;
    private javax.swing.JLabel ORGtxtTeam;
    private javax.swing.JLabel ORGtxtTodo;
    private javax.swing.JLabel ORGtxtTrack;
    private javax.swing.JLabel ORGtxtWelcome;
    private javax.swing.JPanel OrgConCalendar;
    private javax.swing.JPanel OrgConContact;
    private javax.swing.JPanel OrgConCustomer;
    private javax.swing.JPanel OrgConInventory;
    private javax.swing.JPanel OrgConOther;
    private javax.swing.JPanel OrgConSettings;
    private javax.swing.JTabbedPane OrgConTab;
    private javax.swing.JPanel OrgConTodo;
    private javax.swing.JPanel OrgConTrack;
    private javax.swing.JPanel OrgConWelcome;
    private javax.swing.JLabel OrgWelIcon;
    private javax.swing.JLabel OrgWelTitle;
    private javax.swing.JPanel Organization;
    private javax.swing.JPanel Profile;
    private javax.swing.JPanel ProfileAccountPanel;
    private javax.swing.JLabel ProfileEmail;
    private javax.swing.JLabel ProfileId;
    private javax.swing.JLabel ProfileImage;
    private javax.swing.JPanel ProfileOrganizationPanel;
    private javax.swing.JLabel ProfilePassword;
    private javax.swing.JPanel ProfileSettingsPanel;
    private javax.swing.JLabel SideAccount;
    private javax.swing.JLabel SideOrganization;
    private javax.swing.JLabel SideProfile;
    private javax.swing.JLabel SideSettings;
    private javax.swing.JPanel app_bar;
    private javax.swing.JButton btnChangeInformation;
    private javax.swing.JButton btnDiscard;
    private javax.swing.JButton btnSave;
    private javax.swing.JLabel btn_exit;
    private javax.swing.JLabel btn_minimize;
    private javax.swing.JButton calendarAdd;
    private javax.swing.JButton calendarDelete;
    private javax.swing.JButton calendarUpdate;
    private javax.swing.JButton contactDelete;
    private javax.swing.JButton contactSave;
    private javax.swing.JTable contactTable;
    private javax.swing.JButton contactUpdate;
    private javax.swing.JButton customerDelete;
    private javax.swing.JButton customerSave;
    private javax.swing.JTable customerTable;
    private javax.swing.JButton customerUpdate;
    private javax.swing.JComboBox inventoryComboBox;
    private javax.swing.JButton inventoryDelete;
    private javax.swing.JButton inventorySave;
    private javax.swing.JTextField inventorySearch;
    private javax.swing.JTable inventoryTable;
    private javax.swing.JButton inventoryUpdate;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JLabel lblMember;
    private javax.swing.JComboBox orgComboBox;
    private javax.swing.JButton orgCreate;
    private javax.swing.JButton orgEnter;
    private javax.swing.JLabel orgImage;
    private javax.swing.JLabel orgIndex;
    private javax.swing.JButton orgJoin;
    private javax.swing.JButton orgNext;
    private javax.swing.JButton orgPrevious;
    private javax.swing.JLabel orgTitle;
    private javax.swing.JLabel setLock;
    private javax.swing.JRadioButton setLockBool;
    private javax.swing.JLabel setStaySI;
    private javax.swing.JRadioButton setStaySIBool;
    private javax.swing.JButton todoDelete;
    private javax.swing.JButton todoSave;
    private javax.swing.JTable todoTable;
    private javax.swing.JButton todoUpdate;
    // End of variables declaration//GEN-END:variables

}
//</editor-fold>
