/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui.JFrame.CRUD;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import lavenderpos_gui.Component.ToastNotification;
import lavenderpos_gui.DatabaseLogic;
import lavenderpos_gui.ValueManipulator;

/**
 *
 * @author zarnihlawn
 */
public class CRUDTable extends javax.swing.JFrame {

    /**
     * Creates new form CRUDTable
     */
    public CRUDTable(String target, String op) {
        initComponents();
        column3.setVisible(false);
        column4.setVisible(false);
        column5.setVisible(false);
        column6.setVisible(false);

        DatabaseLogic DB = new DatabaseLogic();
        String tableName = DB.returnOwnTable();
        jLabel12.setText(tableName);

        jLabel8.setText(target);
        jLabel10.setText(op);

        ValueManipulator VM = new ValueManipulator();
        VM.manageTable(ctTable, jLabel3, jLabel4, jLabel5, jLabel1, jLabel2, jLabel6, jLabel7, jLabel8, jLabel9, jLabel10);
        checkState(target, op);

//        jLabel4.setVisible(false);
    }

    public void checkState(String target, String op) {
        DatabaseLogic DB = new DatabaseLogic();
        if (target == "Table" && op == "create") {
            jTabbedPane1.setSelectedComponent(createTable);
            DB.organizationSearch(jLabel12);
        }
        if (target == "Table" && op == "update") {
            jTabbedPane1.setSelectedComponent(updateTable);
        }
        if (target == "Table" && op == "delete") {
            jTabbedPane1.setSelectedComponent(deleteTable);
            String tableName = DB.returnOwnTable();
            jLabel36.setText("Type in 'I am aware of this, deleting the table named " + tableName + "'");
        }
        if (target == "Row" && op == "create") {
            jTabbedPane1.setSelectedComponent(createRow);
            DB.organizationSearch(jLabel35);
            String[] columnNames = DB.returnColumnNames(jLabel35.getText());

            if (jLabel35.getText() == "Organization not found.") {
                jLabel35.setText("Organization not found. Create One First");
            } else {
                int columnNo = DB.returnColumnNumber(jLabel35.getText());
                if (columnNo == 2) {
                    jLabel39.setText(columnNames[1] + " :");

                    jLabel40.setVisible(false);
                    jTextField12.setVisible(false);

                    jLabel41.setVisible(false);
                    jTextField13.setVisible(false);

                    jLabel42.setVisible(false);
                    jTextField14.setVisible(false);

                    jLabel37.setVisible(false);
                    jTextField10.setVisible(false);
                }
                if (columnNo == 3) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");

                    jLabel40.setVisible(true);
                    jTextField12.setVisible(true);

                    jLabel41.setVisible(false);
                    jTextField13.setVisible(false);

                    jLabel42.setVisible(false);
                    jTextField14.setVisible(false);

                    jLabel37.setVisible(false);
                    jTextField10.setVisible(false);
                }

                if (columnNo == 4) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");
                    jLabel41.setText(columnNames[3] + " :");

                    jLabel40.setVisible(true);
                    jTextField12.setVisible(true);

                    jLabel41.setVisible(true);
                    jTextField13.setVisible(true);

                    jLabel42.setVisible(false);
                    jTextField14.setVisible(false);

                    jLabel37.setVisible(false);
                    jTextField10.setVisible(false);
                }
                if (columnNo == 5) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");
                    jLabel41.setText(columnNames[3] + " :");
                    jLabel42.setText(columnNames[4] + " :");

                    jLabel40.setVisible(true);
                    jTextField12.setVisible(true);

                    jLabel41.setVisible(true);
                    jTextField13.setVisible(true);

                    jLabel42.setVisible(true);
                    jTextField14.setVisible(true);

                    jLabel37.setVisible(false);
                    jTextField10.setVisible(false);
                }

                if (columnNo == 6) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");
                    jLabel41.setText(columnNames[3] + " :");
                    jLabel42.setText(columnNames[4] + " :");
                    jLabel37.setText(columnNames[5] + " :");

                    jLabel40.setVisible(true);
                    jTextField12.setVisible(true);

                    jLabel41.setVisible(true);
                    jTextField13.setVisible(true);

                    jLabel42.setVisible(true);
                    jTextField14.setVisible(true);

                    jLabel37.setVisible(true);
                    jTextField10.setVisible(true);
                }
            }
        }
        if (target == "Row" && op == "update") {
            jTabbedPane1.setSelectedComponent(updateRow);

            DB.ownFill(jComboBox12);
            String targetRU = (String) jComboBox12.getSelectedItem();

            DB.organizationSearch(jLabel45);
            String[] columnNames = DB.returnColumnNames(jLabel45.getText());

            if (jLabel45.getText() == "Organization not found.") {
                jLabel45.setText("Organization not found. Create One First");
            } else {
                int columnNo = DB.returnColumnNumber(jLabel35.getText());
                if (columnNo == 2) {
                    jLabel39.setText(columnNames[1] + " :");

                    jLabel49.setVisible(false);
                    jTextField18.setVisible(false);

                    jLabel50.setVisible(false);
                    jTextField19.setVisible(false);

                    jLabel51.setVisible(false);
                    jTextField20.setVisible(false);

                    jLabel46.setVisible(false);
                    jTextField16.setVisible(false);
                }
                if (columnNo == 3) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");

                    jLabel49.setVisible(true);
                    jTextField18.setVisible(true);

                    jLabel50.setVisible(false);
                    jTextField19.setVisible(false);

                    jLabel51.setVisible(false);
                    jTextField20.setVisible(false);

                    jLabel46.setVisible(false);
                    jTextField16.setVisible(false);
                }

                if (columnNo == 4) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");
                    jLabel41.setText(columnNames[3] + " :");

                    jLabel49.setVisible(true);
                    jTextField18.setVisible(true);

                    jLabel50.setVisible(true);
                    jTextField19.setVisible(true);

                    jLabel51.setVisible(false);
                    jTextField20.setVisible(false);

                    jLabel46.setVisible(false);
                    jTextField16.setVisible(false);
                }
                if (columnNo == 5) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");
                    jLabel41.setText(columnNames[3] + " :");
                    jLabel42.setText(columnNames[4] + " :");

                    jLabel49.setVisible(true);
                    jTextField18.setVisible(true);

                    jLabel50.setVisible(true);
                    jTextField19.setVisible(true);

                    jLabel51.setVisible(true);
                    jTextField20.setVisible(true);

                    jLabel46.setVisible(false);
                    jTextField16.setVisible(false);
                }

                if (columnNo == 6) {
                    jLabel39.setText(columnNames[1] + " :");
                    jLabel40.setText(columnNames[2] + " :");
                    jLabel41.setText(columnNames[3] + " :");
                    jLabel42.setText(columnNames[4] + " :");
                    jLabel37.setText(columnNames[5] + " :");

                    jLabel49.setVisible(true);
                    jTextField18.setVisible(true);

                    jLabel50.setVisible(true);
                    jTextField19.setVisible(true);

                    jLabel51.setVisible(true);
                    jTextField20.setVisible(true);

                    jLabel46.setVisible(true);
                    jTextField16.setVisible(true);
                }
            }

            returnValueRU(targetRU);

        }
        if (target == "Row" && op == "delete") {
            jTabbedPane1.setSelectedComponent(deleteRow);
            DB.organizationSearch(jLabel25);
            String[] columnNames = DB.returnColumnNames(jLabel25.getText());
            DB.ownFill(jComboBox13);
        }
        if (target == "Column" && op == "create") {
            jTabbedPane1.setSelectedComponent(createColumn);
            DB.organizationSearch(jLabel27);
            String[] columnName = DB.returnColumnNames(jLabel27.getText());
            DefaultComboBoxModel model = new DefaultComboBoxModel(columnName);
            jComboBox15.setModel(model);
            int columnNo = DB.returnColumnNumber(jLabel27.getText());
            jLabel28.setText("Reached Maximum Column");

            if (jLabel27.getText() == "Organization not found.") {
                jLabel27.setText("Organization not found. Create One First");
            } else {
                if (columnNo != 6) {
                    jLabel28.setVisible(false);

                } else {
                    jLabel28.setVisible(true);

                }
            }
        }
        if (target == "Column" && op == "update") {
            jTabbedPane1.setSelectedComponent(updateColumn);

            DB.organizationSearch(jLabel30);
            String[] columnName = DB.returnColumnNames(jLabel30.getText());
            if (columnName.length > 1) {
                String[] comboBoxItems = Arrays.copyOfRange(columnName, 1, columnName.length);
                DefaultComboBoxModel model = new DefaultComboBoxModel(comboBoxItems);
                jComboBox10.setModel(model);
            } else {
                // Handle the case where columnName has only one element
                // You can either leave the comboBox empty or display an error message
                jComboBox10.setModel(new DefaultComboBoxModel(new String[]{}));
            }

        }
        if (target == "Column" && op == "delete") {
            jTabbedPane1.setSelectedComponent(deleteColumn);

            DB.organizationSearch(jLabel32);
            String[] columnName = DB.returnColumnNames(jLabel32.getText());
            String[] comboBoxItems = Arrays.copyOfRange(columnName, 1, columnName.length);
            DefaultComboBoxModel model = new DefaultComboBoxModel(comboBoxItems);
            jComboBox8.setModel(model);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btn_exit = new javax.swing.JLabel();
        btn_minimize = new javax.swing.JLabel();
        ctTable = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        deleteTable = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jTextField15 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        createRow = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        jTextField11 = new javax.swing.JTextField();
        jTextField12 = new javax.swing.JTextField();
        jTextField13 = new javax.swing.JTextField();
        jTextField14 = new javax.swing.JTextField();
        jLabel43 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        updateRow = new javax.swing.JPanel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jTextField16 = new javax.swing.JTextField();
        jTextField17 = new javax.swing.JTextField();
        jTextField18 = new javax.swing.JTextField();
        jTextField19 = new javax.swing.JTextField();
        jTextField20 = new javax.swing.JTextField();
        jLabel52 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel53 = new javax.swing.JLabel();
        jComboBox12 = new javax.swing.JComboBox<>();
        deleteRow = new javax.swing.JPanel();
        jLabel54 = new javax.swing.JLabel();
        jTextField21 = new javax.swing.JTextField();
        jButton7 = new javax.swing.JButton();
        jLabel55 = new javax.swing.JLabel();
        jComboBox13 = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        createColumn = new javax.swing.JPanel();
        column7 = new javax.swing.JPanel();
        jLabel56 = new javax.swing.JLabel();
        jTextField22 = new javax.swing.JTextField();
        jCheckBox8 = new javax.swing.JCheckBox();
        jComboBox14 = new javax.swing.JComboBox<>();
        jLabel57 = new javax.swing.JLabel();
        jCheckBox9 = new javax.swing.JCheckBox();
        jLabel58 = new javax.swing.JLabel();
        jComboBox15 = new javax.swing.JComboBox<>();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jLabel28 = new javax.swing.JLabel();
        updateColumn = new javax.swing.JPanel();
        jComboBox10 = new javax.swing.JComboBox<>();
        jButton3 = new javax.swing.JButton();
        jLabel33 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        jTextField23 = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jComboBox16 = new javax.swing.JComboBox<>();
        deleteColumn = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jComboBox8 = new javax.swing.JComboBox<>();
        jLabel23 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        createTable = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        column6 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jCheckBox2 = new javax.swing.JCheckBox();
        jComboBox3 = new javax.swing.JComboBox<>();
        column1 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jCheckBox1 = new javax.swing.JCheckBox();
        jComboBox2 = new javax.swing.JComboBox<>();
        column2 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jCheckBox3 = new javax.swing.JCheckBox();
        jComboBox4 = new javax.swing.JComboBox<>();
        column3 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jCheckBox4 = new javax.swing.JCheckBox();
        jComboBox5 = new javax.swing.JComboBox<>();
        column4 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jCheckBox5 = new javax.swing.JCheckBox();
        jComboBox6 = new javax.swing.JComboBox<>();
        column5 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jCheckBox6 = new javax.swing.JCheckBox();
        jComboBox7 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        updateTable = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(153, 153, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/exit.png"))); // NOI18N
        btn_exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_exitMouseClicked(evt);
            }
        });
        jPanel1.add(btn_exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 0, -1, 50));

        btn_minimize.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lavenderpos_gui/Assets/minimize.png"))); // NOI18N
        btn_minimize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_minimizeMouseClicked(evt);
            }
        });
        jPanel1.add(btn_minimize, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 0, -1, 50));

        ctTable.setText("Table Management");
        jPanel1.add(ctTable, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, -3, 430, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 870, -1));

        jPanel3.setBackground(new java.awt.Color(201, 201, 254));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setText("Table");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, 80, 40));

        jLabel4.setText("Column");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 0, 80, 38));

        jLabel5.setText("Row");
        jLabel5.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jLabel5AncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, 80, 40));

        jSeparator1.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setBorder(null);
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(419, 10, 30, 20));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Create");
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 0, 110, 40));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Update");
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 0, 110, 40));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Delete");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 0, 110, 40));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 870, 40));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        deleteTable.setBackground(new java.awt.Color(255, 255, 255));
        deleteTable.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel36.setText("jLabel36");
        deleteTable.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 41, -1, -1));
        deleteTable.add(jTextField15, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 76, 720, 31));

        jButton5.setBackground(new java.awt.Color(175, 253, 161));
        jButton5.setText("Delete Table");
        jButton5.setBorder(null);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        deleteTable.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 630, 180, 50));

        jTabbedPane1.addTab("tab3", deleteTable);

        createRow.setBackground(new java.awt.Color(255, 255, 255));
        createRow.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel34.setText("TableName: ");
        createRow.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 100, 60));
        createRow.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jLabel37.setText("Column 6 :");
        createRow.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 390, -1, -1));

        jLabel38.setText("id :");
        createRow.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 90, -1, -1));

        jLabel39.setText("Column 2 :");
        createRow.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, -1, -1));

        jLabel40.setText("Column 3 :");
        createRow.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 210, -1, -1));

        jLabel41.setText("Column 4 :");
        createRow.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 270, -1, -1));

        jLabel42.setText("Column 5 :");
        createRow.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 330, -1, -1));
        createRow.add(jTextField10, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 380, 540, 30));
        createRow.add(jTextField11, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 140, 540, 30));
        createRow.add(jTextField12, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 200, 540, 30));
        createRow.add(jTextField13, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 260, 540, 30));
        createRow.add(jTextField14, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 320, 540, 30));

        jLabel43.setText("Auto Incremented Integer");
        createRow.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, -1, -1));

        jButton4.setBackground(new java.awt.Color(175, 253, 161));
        jButton4.setText("Add Row");
        jButton4.setBorder(null);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        createRow.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 630, 180, 50));

        jTabbedPane1.addTab("tab4", createRow);

        updateRow.setBackground(new java.awt.Color(255, 255, 255));
        updateRow.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel44.setText("TableName: ");
        updateRow.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 100, 60));
        updateRow.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jLabel46.setText("Column 6 :");
        updateRow.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 390, -1, -1));

        jLabel47.setText("Column 1 :");
        updateRow.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 90, -1, -1));

        jLabel48.setText("Column 2 :");
        updateRow.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, -1, -1));

        jLabel49.setText("Column 3 :");
        updateRow.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 210, -1, -1));

        jLabel50.setText("Column 4 :");
        updateRow.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 270, -1, -1));

        jLabel51.setText("Column 5 :");
        updateRow.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 330, -1, -1));
        updateRow.add(jTextField16, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 380, 540, 30));
        updateRow.add(jTextField17, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 140, 540, 30));
        updateRow.add(jTextField18, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 200, 540, 30));
        updateRow.add(jTextField19, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 260, 540, 30));
        updateRow.add(jTextField20, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 320, 540, 30));

        jLabel52.setText("Auto Incremented Integer");
        updateRow.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, -1, -1));

        jButton6.setBackground(new java.awt.Color(175, 253, 161));
        jButton6.setText("Update Row");
        jButton6.setBorder(null);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        updateRow.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 630, 180, 50));

        jLabel53.setText("Target");
        updateRow.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 30, -1, -1));

        jComboBox12.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox12ItemStateChanged(evt);
            }
        });
        updateRow.add(jComboBox12, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 20, 190, 30));

        jTabbedPane1.addTab("tab5", updateRow);

        deleteRow.setBackground(new java.awt.Color(255, 255, 255));
        deleteRow.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel54.setText("Target");
        deleteRow.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 120, -1, -1));
        deleteRow.add(jTextField21, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 260, 720, 40));

        jButton7.setBackground(new java.awt.Color(175, 253, 161));
        jButton7.setText("Delete Row");
        jButton7.setBorder(null);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        deleteRow.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 630, 180, 50));

        jLabel55.setText("Retype Target to confirm deletion");
        deleteRow.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 220, -1, -1));

        deleteRow.add(jComboBox13, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 160, 720, 40));

        jLabel24.setText("TableName: ");
        deleteRow.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 100, 60));
        deleteRow.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jTabbedPane1.addTab("tab6", deleteRow);

        createColumn.setBackground(new java.awt.Color(255, 255, 255));
        createColumn.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        column7.setBackground(new java.awt.Color(255, 255, 255));

        jLabel56.setText("Column Name:");

        jCheckBox8.setSelected(true);
        jCheckBox8.setText("Can't Empty");

        jComboBox14.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VARCHAR(20)", "VARCHAR(50)", "VARCHAR(255)", "Text" }));

        javax.swing.GroupLayout column7Layout = new javax.swing.GroupLayout(column7);
        column7.setLayout(column7Layout);
        column7Layout.setHorizontalGroup(
            column7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel56)
                .addGap(34, 34, 34)
                .addComponent(jTextField22, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(jComboBox14, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(jCheckBox8, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        column7Layout.setVerticalGroup(
            column7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column7Layout.createSequentialGroup()
                .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(column7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(column7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox14)
                    .addComponent(jCheckBox8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField22, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );

        createColumn.add(column7, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 80, 730, 60));

        jLabel57.setText("Position");
        createColumn.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 190, -1, -1));

        jCheckBox9.setSelected(true);
        jCheckBox9.setText("After");
        jCheckBox9.setEnabled(false);
        createColumn.add(jCheckBox9, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 174, 80, 50));

        jLabel58.setText("Target:");
        createColumn.add(jLabel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 190, -1, -1));

        createColumn.add(jComboBox15, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 180, 160, 40));

        jLabel26.setText("TableName: ");
        createColumn.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 100, 60));
        createColumn.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jButton9.setBackground(new java.awt.Color(175, 253, 161));
        jButton9.setText("Create Column");
        jButton9.setBorder(null);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        createColumn.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 630, 180, 50));
        createColumn.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, -1, -1));

        jTabbedPane1.addTab("tab7", createColumn);

        updateColumn.setBackground(new java.awt.Color(255, 255, 255));
        updateColumn.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jComboBox10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox10ActionPerformed(evt);
            }
        });
        updateColumn.add(jComboBox10, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, 660, 33));

        jButton3.setBackground(new java.awt.Color(175, 253, 161));
        jButton3.setText("Update Column");
        jButton3.setBorder(null);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        updateColumn.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 620, 180, 60));

        jLabel33.setText("Target");
        updateColumn.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, -1, -1));

        jLabel59.setText("New Name");
        updateColumn.add(jLabel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, -1, -1));
        updateColumn.add(jTextField23, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, 310, 40));

        jLabel29.setText("TableName: ");
        updateColumn.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 100, 60));
        updateColumn.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jComboBox16.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VARCHAR(20)", "VARCHAR(50)", "VARCHAR(255)", "Text" }));
        updateColumn.add(jComboBox16, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 240, 210, 40));

        jTabbedPane1.addTab("tab8", updateColumn);

        deleteColumn.setBackground(new java.awt.Color(255, 255, 255));
        deleteColumn.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel20.setText("TableName: ");
        deleteColumn.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        jLabel22.setText("Target Column:");
        deleteColumn.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 110, -1, -1));

        jComboBox8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox8ActionPerformed(evt);
            }
        });
        deleteColumn.add(jComboBox8, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 150, 660, 33));

        jLabel23.setText("Re type column name to confirm deletion");
        deleteColumn.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 210, -1, -1));
        deleteColumn.add(jTextField7, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 660, 40));

        jButton2.setBackground(new java.awt.Color(175, 253, 161));
        jButton2.setText("Delete Column");
        jButton2.setBorder(null);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        deleteColumn.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 620, 180, 60));

        jLabel31.setText("TableName: ");
        deleteColumn.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 100, 60));
        deleteColumn.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jTabbedPane1.addTab("tab9", deleteColumn);

        createTable.setBackground(new java.awt.Color(255, 255, 255));
        createTable.setFont(new java.awt.Font("Ubuntu", 1, 14)); // NOI18N
        createTable.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setText("TableName: ");
        createTable.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 100, 60));
        createTable.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jLabel13.setText("Column Quantity: ");
        createTable.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 30, -1, -1));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2", "3", "4", "5", "6" }));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        createTable.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 20, 197, 33));

        column6.setBackground(new java.awt.Color(255, 255, 255));

        jLabel15.setText("Column 6 :");

        jCheckBox2.setSelected(true);
        jCheckBox2.setText("Can't Empty");

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VARCHAR(20)", "VARCHAR(50)", "VARCHAR(255)", "Text" }));

        javax.swing.GroupLayout column6Layout = new javax.swing.GroupLayout(column6);
        column6.setLayout(column6Layout);
        column6Layout.setHorizontalGroup(
            column6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel15)
                .addGap(34, 34, 34)
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jCheckBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        column6Layout.setVerticalGroup(
            column6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column6Layout.createSequentialGroup()
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(column6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(column6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox3)
                    .addComponent(jCheckBox2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );

        createTable.add(column6, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 480, 730, 60));

        column1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel14.setText("Column 1 :");

        jTextField1.setText("id");
        jTextField1.setEnabled(false);

        jCheckBox1.setSelected(true);
        jCheckBox1.setText("Primary Key");
        jCheckBox1.setEnabled(false);

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Integer (Auto Increment)" }));
        jComboBox2.setEnabled(false);

        javax.swing.GroupLayout column1Layout = new javax.swing.GroupLayout(column1);
        column1.setLayout(column1Layout);
        column1Layout.setHorizontalGroup(
            column1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14)
                .addGap(34, 34, 34)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        column1Layout.setVerticalGroup(
            column1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column1Layout.createSequentialGroup()
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(column1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(column1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox2)
                    .addComponent(jCheckBox1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );

        createTable.add(column1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 90, 730, 60));

        column2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel16.setText("Column 2 :");

        jCheckBox3.setSelected(true);
        jCheckBox3.setText("Can't Empty");

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VARCHAR(20)", "VARCHAR(50)", "VARCHAR(255)", "Text" }));

        javax.swing.GroupLayout column2Layout = new javax.swing.GroupLayout(column2);
        column2.setLayout(column2Layout);
        column2Layout.setHorizontalGroup(
            column2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16)
                .addGap(34, 34, 34)
                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jCheckBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        column2Layout.setVerticalGroup(
            column2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column2Layout.createSequentialGroup()
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(column2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(column2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox4)
                    .addComponent(jCheckBox3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );

        createTable.add(column2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 160, 730, 60));

        column3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel17.setText("Column 3 :");

        jCheckBox4.setSelected(true);
        jCheckBox4.setText("Can't Empty");

        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VARCHAR(20)", "VARCHAR(50)", "VARCHAR(255)", "Text" }));

        javax.swing.GroupLayout column3Layout = new javax.swing.GroupLayout(column3);
        column3.setLayout(column3Layout);
        column3Layout.setHorizontalGroup(
            column3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17)
                .addGap(34, 34, 34)
                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jCheckBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        column3Layout.setVerticalGroup(
            column3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column3Layout.createSequentialGroup()
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(column3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(column3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox5)
                    .addComponent(jCheckBox4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );

        createTable.add(column3, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 240, 730, 60));

        column4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel18.setText("Column 4 :");

        jCheckBox5.setSelected(true);
        jCheckBox5.setText("Can't Empty");

        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VARCHAR(20)", "VARCHAR(50)", "VARCHAR(255)", "Text" }));

        javax.swing.GroupLayout column4Layout = new javax.swing.GroupLayout(column4);
        column4.setLayout(column4Layout);
        column4Layout.setHorizontalGroup(
            column4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addGap(34, 34, 34)
                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jCheckBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        column4Layout.setVerticalGroup(
            column4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column4Layout.createSequentialGroup()
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(column4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(column4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox6)
                    .addComponent(jCheckBox5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField5, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );

        createTable.add(column4, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 320, 730, 60));

        column5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel19.setText("Column 5 :");

        jCheckBox6.setSelected(true);
        jCheckBox6.setText("Can't Empty");

        jComboBox7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VARCHAR(20)", "VARCHAR(50)", "VARCHAR(255)", "Text" }));

        javax.swing.GroupLayout column5Layout = new javax.swing.GroupLayout(column5);
        column5.setLayout(column5Layout);
        column5Layout.setHorizontalGroup(
            column5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19)
                .addGap(34, 34, 34)
                .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jCheckBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        column5Layout.setVerticalGroup(
            column5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(column5Layout.createSequentialGroup()
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(column5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(column5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox7)
                    .addComponent(jCheckBox6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField6, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );

        createTable.add(column5, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 400, 730, 60));

        jButton1.setBackground(new java.awt.Color(175, 253, 161));
        jButton1.setText("Create");
        jButton1.setBorder(null);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        createTable.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 630, 180, 50));

        jTabbedPane1.addTab("tab1", createTable);

        updateTable.setBackground(new java.awt.Color(255, 255, 255));
        updateTable.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel21.setText("Changing Table's name is not available.");
        updateTable.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 50, -1, -1));

        jTabbedPane1.addTab("tab2", updateTable);

        jPanel6.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-115, -37, 990, 780));

        jPanel2.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 870, 730));

        jLabel7.setText("Target:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(138, 25, -1, -1));

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                jLabel8PropertyChange(evt);
            }
        });
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 180, 50));

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                jLabel10PropertyChange(evt);
            }
        });
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 6, 220, 50));

        jLabel9.setText("Operation:");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 20, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 870, 800));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public void returnValueRU(String target) {
        DatabaseLogic DB = new DatabaseLogic();
        DB.returnValueRU(target, jTextField17, jTextField18, jTextField19, jTextField20, jTextField16);
    }

    private void btn_exitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_exitMouseClicked
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btn_exitMouseClicked

    private void btn_minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_minimizeMouseClicked
        // TODO add your handling code here:
        setExtendedState(getExtendedState() | JFrame.ICONIFIED);
    }//GEN-LAST:event_btn_minimizeMouseClicked

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        // TODO add your handling code here:
        String target = "Table";
        jLabel8.setText(target);
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel5AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jLabel5AncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel5AncestorAdded

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        // TODO add your handling code here:
        String target = "Row";
        jLabel8.setText(target);
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        // TODO add your handling code here:
        String operation = "create";
        jLabel10.setText(operation);
    }//GEN-LAST:event_jLabel1MouseClicked

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        // TODO add your handling code here:
        String operation = "update";
        jLabel10.setText(operation);
    }//GEN-LAST:event_jLabel2MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:

        String operation = "delete";
        jLabel10.setText(operation);
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel8PropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_jLabel8PropertyChange
        // TODO add your handling code here:
        String target = jLabel8.getText();
        String op = jLabel10.getText();
        if (target != null && op != null) {
            checkState(target, op);
        }
    }//GEN-LAST:event_jLabel8PropertyChange

    private void jLabel10PropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_jLabel10PropertyChange
        // TODO add your handling code here:
        String target = jLabel8.getText();
        String op = jLabel10.getText();
        if (target != null && op != null) {
            checkState(target, op);
        }
    }//GEN-LAST:event_jLabel10PropertyChange

    private void jComboBox8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox8ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jComboBox10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox10ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox10ActionPerformed

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged
        // TODO add your handling code here:
        String columnNo = (String) jComboBox1.getSelectedItem();
        for (int i = 3; i <= 6; i++) {
            boolean visible = i <= Integer.parseInt(columnNo);
            switch (i) {
                case 3:
                    column3.setVisible(visible);
                    break;
                case 4:
                    column4.setVisible(visible);
                    break;
                case 5:
                    column5.setVisible(visible);
                    break;
                case 6:
                    column6.setVisible(visible);
                    break;
            }
        }
    }//GEN-LAST:event_jComboBox1ItemStateChanged

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String columnNo = (String) jComboBox1.getSelectedItem();
        DatabaseLogic DB = new DatabaseLogic();
        if (columnNo == "2") {
            String columnName1 = jTextField1.getText();
            String columnType1 = (String) jComboBox2.getSelectedItem();
            Boolean columnAtt1 = jCheckBox1.isSelected();

            String columnName2 = jTextField3.getText();
            String columnType2 = (String) jComboBox4.getSelectedItem();
            Boolean columnAtt2 = jCheckBox3.isSelected();
            if (columnName1.isEmpty() || columnName2.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Fill All the Fields");
            } else {
                try {
                    String result = DB.createTable(columnName2, columnType2, columnAtt2);
                    if (result == "Success") {
                        this.dispose();
                        ToastNotification toast = new ToastNotification(result, 2000);
                        toast.showToast();
                    } else {
                        JOptionPane.showMessageDialog(this, result);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, ex);
                    Logger.getLogger(CRUDTable.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        if (columnNo == "3") {
            String columnName1 = jTextField1.getText();
            String columnType1 = (String) jComboBox2.getSelectedItem();
            Boolean columnAtt1 = jCheckBox1.isSelected();

            String columnName2 = jTextField3.getText();
            String columnType2 = (String) jComboBox4.getSelectedItem();
            Boolean columnAtt2 = jCheckBox3.isSelected();

            String columnName3 = jTextField4.getText();
            String columnType3 = (String) jComboBox5.getSelectedItem();
            Boolean columnAtt3 = jCheckBox4.isSelected();
            if (columnName1.isEmpty() || columnName2.isEmpty() || columnName3.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Fill All the Fields");
            } else {
                try {
                    String result = DB.createTable(columnName2, columnType2, columnAtt2, columnName3, columnType3, columnAtt3);
                    if (result == "Success") {
                        ToastNotification toast = new ToastNotification(result, 2000);
                        toast.showToast();
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, result);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, ex);
                    Logger.getLogger(CRUDTable.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        if (columnNo == "4") {
            String columnName1 = jTextField1.getText();
            String columnType1 = (String) jComboBox2.getSelectedItem();
            Boolean columnAtt1 = jCheckBox1.isSelected();

            String columnName2 = jTextField3.getText();
            String columnType2 = (String) jComboBox4.getSelectedItem();
            Boolean columnAtt2 = jCheckBox3.isSelected();

            String columnName3 = jTextField4.getText();
            String columnType3 = (String) jComboBox5.getSelectedItem();
            Boolean columnAtt3 = jCheckBox4.isSelected();

            String columnName4 = jTextField5.getText();
            String columnType4 = (String) jComboBox6.getSelectedItem();
            Boolean columnAtt4 = jCheckBox5.isSelected();
            if (columnName1.isEmpty() || columnName2.isEmpty() || columnName3.isEmpty() || columnName4.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Fill All the Fields");
            } else {
                try {
                    String result = DB.createTable(columnName2, columnType2, columnAtt2, columnName3, columnType3, columnAtt3, columnName4, columnType4, columnAtt4);
                    if (result == "Success") {
                        ToastNotification toast = new ToastNotification(result, 2000);
                        toast.showToast();
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, result);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, ex);
                    Logger.getLogger(CRUDTable.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        if (columnNo == "5") {
            String columnName1 = jTextField1.getText();
            String columnType1 = (String) jComboBox2.getSelectedItem();
            Boolean columnAtt1 = jCheckBox1.isSelected();

            String columnName2 = jTextField3.getText();
            String columnType2 = (String) jComboBox4.getSelectedItem();
            Boolean columnAtt2 = jCheckBox3.isSelected();

            String columnName3 = jTextField4.getText();
            String columnType3 = (String) jComboBox5.getSelectedItem();
            Boolean columnAtt3 = jCheckBox4.isSelected();

            String columnName4 = jTextField5.getText();
            String columnType4 = (String) jComboBox6.getSelectedItem();
            Boolean columnAtt4 = jCheckBox5.isSelected();

            String columnName5 = jTextField6.getText();
            String columnType5 = (String) jComboBox7.getSelectedItem();
            Boolean columnAtt5 = jCheckBox6.isSelected();

            if (columnName1.isEmpty() || columnName2.isEmpty() || columnName3.isEmpty() || columnName4.isEmpty() || columnName5.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Fill All the Fields");
            } else {
                try {
                    String result = DB.createTable(columnName2, columnType2, columnAtt2, columnName3, columnType3, columnAtt3, columnName4, columnType4, columnAtt4, columnName5, columnType5, columnAtt5);
                    if (result == "Success") {
                        ToastNotification toast = new ToastNotification(result, 2000);
                        toast.showToast();
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, result);
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(CRUDTable.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

        if (columnNo == "6") {
            String columnName1 = jTextField1.getText();
            String columnType1 = (String) jComboBox2.getSelectedItem();
            Boolean columnAtt1 = jCheckBox1.isSelected();

            String columnName2 = jTextField3.getText();
            String columnType2 = (String) jComboBox4.getSelectedItem();
            Boolean columnAtt2 = jCheckBox3.isSelected();

            String columnName3 = jTextField4.getText();
            String columnType3 = (String) jComboBox5.getSelectedItem();
            Boolean columnAtt3 = jCheckBox4.isSelected();

            String columnName4 = jTextField5.getText();
            String columnType4 = (String) jComboBox6.getSelectedItem();
            Boolean columnAtt4 = jCheckBox5.isSelected();

            String columnName5 = jTextField6.getText();
            String columnType5 = (String) jComboBox7.getSelectedItem();
            Boolean columnAtt5 = jCheckBox6.isSelected();

            String columnName6 = jTextField2.getText();
            String columnType6 = (String) jComboBox3.getSelectedItem();
            Boolean columnAtt6 = jCheckBox2.isSelected();

            if (columnName1.isEmpty() || columnName2.isEmpty() || columnName3.isEmpty() || columnName4.isEmpty() || columnName5.isEmpty() || columnName6.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Fill All the Fields");
            } else {
                try {
                    String result = DB.createTable(columnName2, columnType2, columnAtt2, columnName3, columnType3, columnAtt3, columnName4, columnType4, columnAtt4, columnName5, columnType5, columnAtt5, columnName6, columnType6, columnAtt6);
                    if (result == "Success") {
                        ToastNotification toast = new ToastNotification(result, 2000);
                        toast.showToast();
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, result);
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(CRUDTable.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        DatabaseLogic DB = new DatabaseLogic();
        int columnNo = DB.returnColumnNumber(jLabel35.getText());
        System.out.println(columnNo);
        if(jLabel35.getText() != "Table not found.") {
            if (columnNo == 2) {
            String c2 = jTextField11.getText();
            String result = DB.createRow(c2);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 3) {
            String c2 = jTextField11.getText();
            String c3 = jTextField12.getText();
            String result = DB.createRow(c2, c3);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 4) {
            String c2 = jTextField11.getText();
            String c3 = jTextField12.getText();
            String c4 = jTextField13.getText();
            String result = DB.createRow(c2, c3, c4);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 5) {
            String c2 = jTextField11.getText();
            String c3 = jTextField12.getText();
            String c4 = jTextField13.getText();
            String c5 = jTextField14.getText();
            String result = DB.createRow(c2, c3, c4, c5);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 6) {
            String c2 = jTextField11.getText();
            String c3 = jTextField12.getText();
            String c4 = jTextField13.getText();
            String c5 = jTextField14.getText();
            String c6 = jTextField10.getText();

            String result = DB.createRow(c2, c3, c4, c5, c6);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }

        }
        }
        else {
            JOptionPane.showMessageDialog(this, "Create Table First");
        }
        
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        DatabaseLogic DB = new DatabaseLogic();
        String tableName = DB.returnOwnTable();
//        jLabel36.setText("Type in 'I am aware of this, deleting the table named " + tableName + "'");

        if (!jTextField15.getText().isEmpty()) {
            String expectedText = "I am aware of this, deleting the table named " + tableName;
            if (jTextField15.getText().equals(expectedText)) {
                String result = DB.deleteTable();
                if (result.equals("Success")) {
                    ToastNotification toast = new ToastNotification(result, 2000);
                    toast.showToast();
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, result);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Not Match");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please Type in according the instruction");
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        DatabaseLogic DB = new DatabaseLogic();
        int columnNo = DB.returnColumnNumber(jLabel45.getText());
        String target = (String) jComboBox12.getSelectedItem();
        System.out.println(columnNo);
        if (columnNo == 2) {
            String c2 = jTextField17.getText();
            String result = DB.updateRow(target, c2);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 3) {
            String c2 = jTextField17.getText();
            String c3 = jTextField18.getText();
            String result = DB.updateRow(target, c2, c3);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 4) {
            String c2 = jTextField17.getText();
            String c3 = jTextField18.getText();
            String c4 = jTextField19.getText();
            String result = DB.updateRow(target, c2, c3, c4);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 5) {
            String c2 = jTextField17.getText();
            String c3 = jTextField18.getText();
            String c4 = jTextField19.getText();
            String c5 = jTextField20.getText();
            String result = DB.updateRow(target, c2, c3, c4, c5);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }
        }
        if (columnNo == 6) {
            String c2 = jTextField17.getText();
            String c3 = jTextField18.getText();
            String c4 = jTextField19.getText();
            String c5 = jTextField20.getText();
            String c6 = jTextField16.getText();

            String result = DB.updateRow(target, c2, c3, c4, c5, c6);
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Check again data type and recommend do not leave text field empty");
            }

        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        String confirm = jTextField21.getText();
        if (confirm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Re-type the target to confirm deletion");
        } else {
            String target = (String) jComboBox13.getSelectedItem();
            if (confirm.equals(target)) { // Use equals() to compare strings, not ==
                DatabaseLogic DB = new DatabaseLogic();
                String result = DB.deleteRow(target);
                if (result.equals("Success")) {
                    ToastNotification toast = new ToastNotification(result, 2000);
                    toast.showToast();
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Deletion failed: " + result);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Not match");
            }
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:

        if (!jTextField23.getText().isEmpty()) {
            DatabaseLogic DB = new DatabaseLogic();
            String result = DB.updateColumn((String) jComboBox10.getSelectedItem(), jTextField23.getText(), (String) jComboBox16.getSelectedItem());
            if (result == "Success") {
                ToastNotification toast = new ToastNotification(result, 2000);
                toast.showToast();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, result);
            }
        } else {
            JOptionPane.showMessageDialog(this, "You can't make empty name column. Enter Something");
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jComboBox12ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox12ItemStateChanged
        // TODO add your handling code here:
        String target = (String) jComboBox12.getSelectedItem();
        returnValueRU(target);
    }//GEN-LAST:event_jComboBox12ItemStateChanged

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        DatabaseLogic DB = new DatabaseLogic();
        int columnNo = DB.returnColumnNumber(jLabel27.getText());

        if (jLabel27.getText() == "Organization not found.") {
            JOptionPane.showMessageDialog(this, "You don't have create the table. Go create one.");
        } else {
            if (columnNo != 6) {
                if (!jTextField22.getText().isEmpty()) {
                    String result = DB.createColumn(jTextField22.getText(), (String) jComboBox14.getSelectedItem(), jCheckBox8.isSelected(), (String) jComboBox15.getSelectedItem());
                    if (result == "Success") {
                        ToastNotification toast = new ToastNotification(result, 2000);
                        toast.showToast();
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, result);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill column name");
                }
            } else {
                JOptionPane.showMessageDialog(this, "You have 6 columns which is the maximum columns. Remove some before adding more");
            }
        }
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:

        if (!jTextField7.getText().isEmpty()) {
            if (jTextField7.getText().equals((String) jComboBox8.getSelectedItem())) {
                DatabaseLogic DB = new DatabaseLogic();
                String result = DB.deleteColumn(jTextField7.getText());
                if (result.equals("Success")) {
                    ToastNotification toast = new ToastNotification(result, 2000);
                    toast.showToast();
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, result);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Not Match");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Retype the targetted Column to confirm delete");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        // TODO add your handling code here:
        String target = "Column";
        jLabel8.setText(target);
    }//GEN-LAST:event_jLabel4MouseClicked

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
            java.util.logging.Logger.getLogger(CRUDTable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CRUDTable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CRUDTable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CRUDTable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                String target = "Table";
                String op = "create";
                new CRUDTable(target, op).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btn_exit;
    private javax.swing.JLabel btn_minimize;
    private javax.swing.JPanel column1;
    private javax.swing.JPanel column2;
    private javax.swing.JPanel column3;
    private javax.swing.JPanel column4;
    private javax.swing.JPanel column5;
    private javax.swing.JPanel column6;
    private javax.swing.JPanel column7;
    private javax.swing.JPanel createColumn;
    private javax.swing.JPanel createRow;
    private javax.swing.JPanel createTable;
    private javax.swing.JLabel ctTable;
    private javax.swing.JPanel deleteColumn;
    private javax.swing.JPanel deleteRow;
    private javax.swing.JPanel deleteTable;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton9;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JCheckBox jCheckBox4;
    private javax.swing.JCheckBox jCheckBox5;
    private javax.swing.JCheckBox jCheckBox6;
    private javax.swing.JCheckBox jCheckBox8;
    private javax.swing.JCheckBox jCheckBox9;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox10;
    private javax.swing.JComboBox<String> jComboBox12;
    private javax.swing.JComboBox<String> jComboBox13;
    private javax.swing.JComboBox<String> jComboBox14;
    private javax.swing.JComboBox<String> jComboBox15;
    private javax.swing.JComboBox<String> jComboBox16;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private javax.swing.JComboBox<String> jComboBox8;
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
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField14;
    private javax.swing.JTextField jTextField15;
    private javax.swing.JTextField jTextField16;
    private javax.swing.JTextField jTextField17;
    private javax.swing.JTextField jTextField18;
    private javax.swing.JTextField jTextField19;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField20;
    private javax.swing.JTextField jTextField21;
    private javax.swing.JTextField jTextField22;
    private javax.swing.JTextField jTextField23;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JPanel updateColumn;
    private javax.swing.JPanel updateRow;
    private javax.swing.JPanel updateTable;
    // End of variables declaration//GEN-END:variables
}
