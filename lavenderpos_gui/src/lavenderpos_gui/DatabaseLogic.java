/*
 * To change this license header, choose License HeadeRS in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui;

import com.toedter.calendar.JDateChooser;
import java.awt.Component;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;
import javax.imageio.ImageIO;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import lavenderpos_gui.JFrame.MainFrame;
import org.json.JSONObject;

import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.JTable;
import java.awt.Image;
import java.sql.Array;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;

//import net.proteanit.sql.DbUtils;
/**
 *
 * @author zarni
 */
public class DatabaseLogic {

    private final String URL = "jdbc:mysql://localhost:3306/lavenderpos?useSSL=false";
    private final String DRIVER = "com.mysql.jdbc.Driver";
    private final String USERNAME = "root";
    private final String PASSWORD = "";
    private Connection CON = null;
    private PreparedStatement PSTMT = null;
    private Statement STMT = null;
    private ResultSet RS = null;

    private Connection CON1 = null;
    private PreparedStatement PSTMT1 = null;
    private Statement STMT1 = null;
    private ResultSet RS1 = null;

    private Connection CON2 = null;
    private PreparedStatement PSTMT2 = null;
    private Statement STMT2 = null;
    private ResultSet RS2 = null;

    private String query = "";
    private String query1 = "";
    private String query2 = "";

    private String uEmail;
    private String uPassword;
    private String uID;
    private String oID;
    private String owID;

    public DatabaseLogic() {
        System.out.println("DatabaseLogic Object has spawned ...");
    }

    public boolean checkConfigFileExists() {
        String filePath = "src/lavenderpos_gui/Config/user.json";
        Path path = Paths.get(filePath);
        return Files.exists(path);
    }

    public String UserLogin(String email, String password) {
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM account WHERE account_email =? AND account_password =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, email);
            PSTMT.setString(2, password);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                return "Success";
            } else {
                return "Incorrect email or password, Check Again";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void setLockBool(boolean lb) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        int isi = 0;
        if (lb == true) {
            isi = 1;
        }

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "UPDATE account SET account_gonna_lock = ? WHERE account_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setInt(1, isi);
            PSTMT.setString(2, uID);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
//                WriteUserConfiguration(uEmail, uPassword);
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void setStaySignIn(boolean si) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        int isi = 0;
        if (si == true) {
            isi = 1;
        }

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "UPDATE account SET account_stay_signin = ? WHERE account_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setInt(1, isi);
            PSTMT.setString(2, uID);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
//                WriteUserConfiguration(uEmail, uPassword);
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String UpdateProfileAccount(String email, String password) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");

        if (email.isEmpty() || "New Email:".equals(email)) {
            if (user != null) {
                uEmail = user.getString("uEmail");
            } else {
                uEmail = ""; // or some default value
            }
        } else {
            uEmail = email;
        }
        if (password.isEmpty() || "New Password:".equals(password)) {
            if (user != null) {
                uPassword = user.getString("uPassword");
            } else {
                uPassword = ""; // or some default value
            }
        } else {
            uPassword = password;
        }

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "UPDATE account SET account_email = ?, account_password = ? WHERE account_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, uEmail);
            PSTMT.setString(2, uPassword);
            PSTMT.setString(3, uID);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                WriteUserConfiguration(uEmail, uPassword);
                return "Success";
            } else {
                return "Failed to Change Information";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String UserProfile(String imagePath) throws SQLException, IOException {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        String query = "INSERT INTO account_profile (account_id, profile) SELECT?,? WHERE EXISTS (SELECT 1 FROM account WHERE account_id =?)";
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, uID);

            File image = new File(imagePath);
            BufferedImage bufferedImage = ImageIO.read(image);

            if (bufferedImage == null) {
                throw new IOException("BufferedImage is null");
            }

            // Convert BufferedImage to a format compatible with JPEG
            BufferedImage jpegImage = new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), BufferedImage.TYPE_3BYTE_BGR);
            jpegImage.createGraphics().drawImage(bufferedImage, 0, 0, null);

            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                if (!ImageIO.write(jpegImage, "jpg", outputStream)) {
                    throw new IOException("Failed to write image to output stream");
                }
                byte[] imageBytes = outputStream.toByteArray();
                statement.setBytes(2, imageBytes);
                statement.setString(3, uID);
                statement.executeUpdate();
            }
        } catch (IOException ex) {
            Logger.getLogger(DatabaseLogic.class.getName()).log(Level.SEVERE, "Error writing image to output stream", ex);
            throw ex;
        }
        return null;
    }

    public void organizationSettings(JLabel jLabel14, JLabel jLabel15, JLabel jLabel16) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int owID = 0;
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM organization WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                jLabel14.setText(RS.getString("organization_name"));
                jLabel15.setText(RS.getString("invite_link"));
                owID = RS.getInt("owner_id");
            }

            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT account_email FROM account WHERE account_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setInt(1, owID);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                jLabel16.setText(RS.getString("account_email"));

            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public BufferedImage getUserProfileImage(String userId) throws SQLException, IOException {
        String query = "SELECT profile FROM account_profile WHERE account_id = ?";
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, userId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    byte[] imageBytes = resultSet.getBytes("profile");
                    if (imageBytes != null) {
                        return ImageIO.read(new ByteArrayInputStream(imageBytes));
                    }
                }
            }
        }
        return null;
    }

    public void UpdateContact(String target, JTextField jTextField1, JTextArea jTextArea1, JComboBox jComboBox1, JTextField jTextField2, JTextField jTextField3) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM contact WHERE organization_id = ? AND contact_name = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setString(2, target);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                jTextField1.setText(RS.getString("contact_name"));
                jTextArea1.setText(RS.getString("contact_description"));
                jComboBox1.setSelectedItem(RS.getString("contact_country"));
                jTextField2.setText(RS.getString("contact_phone"));
                jTextField3.setText(RS.getString("contact_address"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void UpdateCustomer(String target, JTextField jTextField1, JTextField jTextField2, JComboBox jComboBox1, JTextField jTextField3) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM customer WHERE organization_id = ? AND customer_email = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setString(2, target);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                jTextField1.setText(RS.getString("customer_email"));
                jTextField2.setText(RS.getString("customer_age"));
                jComboBox1.setSelectedItem(RS.getString("customer_gender"));
                jTextField3.setText(RS.getString("customer_address"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public String UpdateCustomer(String Target, String name, String age, String description, String gender) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int cID = 0;
        try {

            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PSTMT = CON.prepareStatement("SELECT customer_id FROM customer WHERE customer_email =? AND organization_id =?");
            PSTMT.setString(1, Target);
            PSTMT.setString(2, oID);
            try (ResultSet RS = PSTMT.executeQuery()) {
                if (RS.next()) {
                    cID = RS.getInt("customer_id");
                }
            }

            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PSTMT = CON.prepareStatement("UPDATE customer SET customer_email = ?, customer_gender = ?, customer_age = ?, customer_address = ? WHERE customer_id = ? AND organization_id =?");
            PSTMT.setString(1, name);
            PSTMT.setString(2, gender);
            PSTMT.setString(3, age);
            PSTMT.setString(4, description);
            PSTMT.setInt(5, cID);
            PSTMT.setString(6, oID);

            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            return "Failed to update customer: " + e.getMessage();
        }
    }

    public String updateProduct(String target, String name, String description, float price, int quantity, String category, String inventory) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int cID = 0;
        int iID = 0;
        int pID = 0;
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PSTMT = CON.prepareStatement("SELECT category_id FROM category WHERE category_name =? AND organization_id =?");
            PSTMT.setString(1, category);
            PSTMT.setString(2, oID);
            try (ResultSet RS = PSTMT.executeQuery()) {
                if (RS.next()) {
                    cID = RS.getInt("category_id");
                }
            }

            PSTMT = CON.prepareStatement("SELECT inventory_id FROM inventory WHERE inventory_name =? AND organization_id =?");
            PSTMT.setString(1, inventory);
            PSTMT.setString(2, oID);
            try (ResultSet RS = PSTMT.executeQuery()) {
                if (RS.next()) {
                    iID = RS.getInt("inventory_id");
                }
            }

            PSTMT = CON.prepareStatement("SELECT product_id FROM product WHERE product_name =? AND organization_id =?");
            PSTMT.setString(1, target);
            PSTMT.setString(2, oID);
            try (ResultSet RS = PSTMT.executeQuery()) {
                if (RS.next()) {
                    pID = RS.getInt("product_id");
                }
            }

            PSTMT = CON.prepareStatement("UPDATE product SET product_name =?, product_description =?, product_price =?, product_quantity =?, category_id =?, inventory_id =? WHERE product_id =? AND organization_id =?");
            PSTMT.setString(1, name);
            PSTMT.setString(2, description);
            PSTMT.setFloat(3, price);
            PSTMT.setInt(4, quantity);
            PSTMT.setInt(5, cID);
            PSTMT.setInt(6, iID);
            PSTMT.setInt(7, pID);
            PSTMT.setString(8, oID);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to update product";
            }
        } catch (SQLException e) {
            return "Failed to update product: " + e.getMessage();
        }
    }

    public void isiFill(JRadioButton setLockBool, JRadioButton setStaySIBool) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");

        String lock = user.getString("uLock");
        if ("1".equals(lock)) {
            setLockBool.setSelected(true);
        } else {
            setLockBool.setSelected(false);
        }

        String stay = user.getString("uStay");
        if ("1".equals(stay)) {
            setStaySIBool.setSelected(true);
        } else {
            setStaySIBool.setSelected(false);
        }
    }

    public String createProduct(String path, String name, String description, float price, int quantity, String category, String inventory) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int cID = 0;
        int iID = 0;
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT category_id FROM category WHERE category_name = ? AND organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, category);
            PSTMT.setString(2, oID);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                cID = RS.getInt("category_id");
            }

            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT inventory_id FROM inventory WHERE inventory_name = ? AND organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, inventory);
            PSTMT.setString(2, oID);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                iID = RS.getInt("inventory_id");
            }

            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO product(product_name, product_description,product_price, product_quantity, category_id, inventory_id, profile, organization_id) VALUES (?,?,?,?,?,?,?,?) ";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            PSTMT.setString(2, description);
            PSTMT.setFloat(3, price);
            PSTMT.setInt(4, quantity);
            PSTMT.setInt(5, cID);
            PSTMT.setInt(6, iID);
            PSTMT.setString(8, oID);
            PSTMT.setString(7, path);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to create product";
            }
        } catch (Exception e) {
            return "Failed to create product" + e;
        }
    }

//    public BufferedImage getProductProfileImage(String productId) throws SQLException, IOException {
//        JSONObject org = ReadOrgConfiguration();
//        oID = org.getString("oId");
//        String query = "SELECT profile FROM product WHERE product_id = ?";
//        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
//                PreparedStatement statement = connection.prepareStatement(query)) {
//
//            statement.setString(1, productId);
//
//            try (ResultSet resultSet = statement.executeQuery()) {
//                if (resultSet.next()) {
//                    byte[] imageBytes = resultSet.getBytes("profile");
//                    if (imageBytes != null) {
//                        return ImageIO.read(new ByteArrayInputStream(imageBytes));
//                    }
//                }
//            }
//        }
//        return null;
//    }
    public void UpdateProduct(JComboBox jComboBox3, JLabel ProductIcon, JTextField jTextField1, JTextField jTextField2, JTextField jTextField6, JTextField jTextField5, JComboBox jComboBox1, JComboBox jComboBox2) throws IOException {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        String target = (String) jComboBox3.getSelectedItem();
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT * FROM product WHERE organization_id = ? AND product_name = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setString(2, target);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                String iconPath = RS.getString("profile");
                ImageIcon icon = new ImageIcon(iconPath);
                Image image = icon.getImage(); // transform it
                Image newimg = image.getScaledInstance(200, 200, java.awt.Image.SCALE_SMOOTH);  // scale it the smooth way  
                icon = new ImageIcon(newimg);  // transform it back
                ProductIcon.setIcon(icon);

                jTextField1.setText(RS.getString("product_name"));
                jTextField2.setText(RS.getString("product_description"));
                jTextField6.setText(RS.getString("product_price"));
                jTextField5.setText(RS.getString("product_quantity"));

                // Fill category combo box
                jComboBox1.removeAllItems();
                CON2 = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query2 = "SELECT category_name FROM category WHERE organization_id = ?";
                PSTMT2 = CON2.prepareStatement(query2);
                PSTMT2.setString(1, oID);
                RS2 = PSTMT2.executeQuery();
                while (RS2.next()) {
                    jComboBox1.addItem(RS2.getString("category_name"));
                }
                String category = RS.getString("category_id");
                query2 = "SELECT category_name FROM category WHERE organization_id = ? AND category_id = ?";
                PSTMT2 = CON2.prepareStatement(query2);
                PSTMT2.setString(1, oID);
                PSTMT2.setString(2, category);
                RS2 = PSTMT2.executeQuery();
                String categoryName = null;
                while (RS2.next()) {
                    categoryName = RS2.getString("category_name");
                }
                jComboBox1.setSelectedItem(categoryName);

                // Fill inventory combo box
                jComboBox2.removeAllItems();
                CON1 = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query1 = "SELECT inventory_name FROM inventory WHERE organization_id = ?";
                PSTMT1 = CON1.prepareStatement(query1);
                PSTMT1.setString(1, oID);
                RS1 = PSTMT1.executeQuery();
                while (RS1.next()) {
                    jComboBox2.addItem(RS1.getString("inventory_name"));
                }
                String inventory = RS.getString("inventory_id");
                query1 = "SELECT inventory_name FROM inventory WHERE organization_id = ? AND inventory_id = ?";
                PSTMT1 = CON1.prepareStatement(query1);
                PSTMT1.setString(1, oID);
                PSTMT1.setString(2, inventory);
                RS1 = PSTMT1.executeQuery();
                String inventoryName = null;
                while (RS1.next()) {
                    inventoryName = RS1.getString("inventory_name");
                }
                jComboBox2.setSelectedItem(inventoryName);

            }
            System.out.println("Todo items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
                if (RS1 != null) {
                    RS1.close();
                }
                if (PSTMT1 != null) {
                    PSTMT1.close();
                }
                if (CON1 != null) {
                    CON1.close();
                }
                if (RS2 != null) {
                    RS2.close();
                }
                if (PSTMT2 != null) {
                    PSTMT2.close();
                }
                if (CON2 != null) {
                    CON2.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }

    }

    public String UserSignup(String email, String password) {
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM account WHERE account_email =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, email);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                return "This email already exists. Please enter a new email.";
            } else {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "INSERT INTO account (account_email, account_password) VALUES (?,?)";
                PSTMT = CON.prepareStatement(query);
                PSTMT.setString(1, email);
                PSTMT.setString(2, password);
                int rowsAffected = PSTMT.executeUpdate();
                if (rowsAffected > 0) {
                    return "Success";
                } else {
                    return "Failed to create account";
                }
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String UserReport(String title, String description) {
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO report (report_title, report_description) VALUES (?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, title);
            PSTMT.setString(2, description);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to send reports";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String WriteUserConfiguration(String email, String password) {
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM account WHERE account_email =? AND account_password =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, email);
            PSTMT.setString(2, password);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                JSONObject resultJson = new JSONObject();
                resultJson.put("uId", RS.getString(1));
                resultJson.put("uEmail", RS.getString(2));
                resultJson.put("uPassword", RS.getString(3));
                resultJson.put("uTheme", RS.getString(4));
                resultJson.put("uLock", RS.getString(5));
                resultJson.put("uStay", RS.getString(6));

                String folderPath = "src/lavenderpos_gui/Config";
                Path folder = Paths.get(folderPath);
                if (!Files.exists(folder)) {
                    Files.createDirectories(folder);
                }

                String filePath = folderPath + "/user.json";
                Files.write(Paths.get(filePath), resultJson.toString().getBytes());

                return "Success";
            } else {
                return "Incorrect email or password, Check Again";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public JSONObject ReadUserConfiguration() {
        try {
            String folderPath = "src/lavenderpos_gui/Config";
            String filePath = folderPath + "/user.json";
            Path path = Paths.get(filePath);

            String content = new String(Files.readAllBytes(path));

            JSONObject resultJson = new JSONObject(content);

            return resultJson;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public JSONObject ReadOrgConfiguration() {
        try {
            String folderPath = "src/lavenderpos_gui/Config";
            String filePath = folderPath + "/organization.json";
            Path path = Paths.get(filePath);

            String content = new String(Files.readAllBytes(path));

            JSONObject resultJson = new JSONObject(content);

            return resultJson;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String CreateOrganization(String name, String invite) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM organization WHERE organization_name =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                return "This organization's name already exists. Please enter a new name.";
            } else {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                String invite_link = name + "/" + invite;
                query = "INSERT INTO organization (organization_name, invite_link, owner_id) VALUES (?,?,?)";
                PSTMT = CON.prepareStatement(query);
                PSTMT.setString(1, name);
                PSTMT.setString(2, invite_link);
                PSTMT.setString(3, uID);
                int rowsAffected = PSTMT.executeUpdate();

                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "SELECT * FROM organization WHERE organization_name =?";
                PSTMT = CON.prepareStatement(query);
                PSTMT.setString(1, name);
                RS = PSTMT.executeQuery();
                if (RS.next()) {
                    int columnCount = RS.getMetaData().getColumnCount();
                    String[] resultArray = new String[columnCount];

                    for (int i = 0; i < columnCount; i++) {
                        resultArray[i] = RS.getString(i + 1);
                    }
                    oID = resultArray[0];
                }

                query = "INSERT INTO organization_member (organization_id, account_id) VALUES (?,?)";
                PSTMT = CON.prepareStatement(query);
                PSTMT.setString(1, oID);
                PSTMT.setString(2, uID);
                int rowsAffected1 = PSTMT.executeUpdate();
                if (rowsAffected > 0 && rowsAffected1 > 0) {
                    return "Success";
                } else {
                    return "Failed to create organization";
                }
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String JoinOrganization(String name, String invite) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM organization WHERE organization_name =? AND invite_link =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            PSTMT.setString(2, invite);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                int columnCount = RS.getMetaData().getColumnCount();
                String[] resultArray = new String[columnCount];

                for (int i = 0; i < columnCount; i++) {
                    resultArray[i] = RS.getString(i + 1);
                }
                oID = resultArray[0];
                owID = resultArray[3];
//                if (owID.equals(uID)) {
//                    return "Success";
//                } else {
                query = "SELECT * FROM organization_member WHERE organization_id =? AND account_id =?";
                PSTMT = CON.prepareStatement(query);
                PSTMT.setString(1, oID);
                PSTMT.setString(2, uID);
                RS = PSTMT.executeQuery();
                if (RS.next()) {
                    return "You are already in the organization";
                } else {
                    CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                    query = "INSERT INTO organization_member (organization_id, account_id) VALUES (?,?)";
                    PSTMT = CON.prepareStatement(query);
                    PSTMT.setString(1, oID);
                    PSTMT.setString(2, uID);
                    int rowsAffected = PSTMT.executeUpdate();
                    if (rowsAffected > 0) {
                        return "Joined Organization";
                    } else {
                        return "Failed to join organization";
                    }
                }
//                }
            } else {
                return "This organization not found. Or Wrong invite link.";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String GetOrganizationList(JComboBox<String> orgComboBox) {
        String uID;

        try {
            JSONObject user = ReadUserConfiguration();
            uID = user.getString("uId");
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "SELECT organization_id FROM organization_member WHERE account_id = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, uID);
            ResultSet rs = pstmt.executeQuery();
            if (!rs.isBeforeFirst()) {
                return "You Are Not Currently In Any Organization";
            }
            orgComboBox.removeAllItems();
            while (rs.next()) {
                String organizationId = rs.getString(1);
                query = "SELECT organization_name FROM organization WHERE organization_id = ?";
                pstmt = con.prepareStatement(query);
                pstmt.setString(1, organizationId);

                ResultSet rs2 = pstmt.executeQuery();
                if (rs2.next()) {
                    String organizationName = rs2.getString(1);
                    orgComboBox.addItem(organizationName);
                }
                rs2.close();
                pstmt.close();
            }
            return null;
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void fillInventoryTableSearch(String search, JTable inventoryTable, String inventoryName) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT p.product_id, p.product_name, p.product_quantity, p.product_price, c.category_name "
                        + "FROM product p "
                        + "JOIN category c ON p.category_id = c.category_id "
                        + "JOIN inventory i ON p.inventory_id = i.inventory_id "
                        + "WHERE p.organization_id =? AND i.inventory_name =? AND ("
                        + "p.product_id LIKE ? OR p.product_name LIKE ? OR p.product_quantity LIKE ? OR p.product_price LIKE ? OR c.category_name LIKE ?"
                        + ") ORDER BY p.product_id ASC")) { // Add ORDER BY clause
            preparedStatement.setString(1, oID);
            preparedStatement.setString(2, inventoryName);
            preparedStatement.setString(3, "%" + search + "%");
            preparedStatement.setString(4, "%" + search + "%");
            preparedStatement.setString(5, "%" + search + "%");
            preparedStatement.setString(6, "%" + search + "%");
            preparedStatement.setString(7, "%" + search + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                ResultSetMetaData metaData = resultSet.getMetaData();
                int columnCount = metaData.getColumnCount();

                DefaultTableModel tableModel = new DefaultTableModel();

                // Create column names
                for (int i = 1; i <= columnCount; i++) {
                    tableModel.addColumn(metaData.getColumnName(i));
                }

                // Add data to the table model
                while (resultSet.next()) {
                    Object[] row = new Object[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        row[i - 1] = resultSet.getObject(i);
                    }
                    tableModel.addRow(row);
                }

                inventoryTable.setModel(tableModel);

            }
        } catch (SQLException e) {
            System.err.println("Error filling todo table: " + e.getMessage());
        }
    }

    public void fillInventoryTable(JTable inventoryTable, String inventoryName) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT p.product_id, p.product_name, p.product_quantity, p.product_price, c.category_name "
                        + "FROM product p "
                        + "JOIN category c ON p.category_id = c.category_id "
                        + "JOIN inventory i ON p.inventory_id = i.inventory_id "
                        + "WHERE p.organization_id =? AND i.inventory_name =? "
                        + "ORDER BY p.product_id ASC")) { // Add ORDER BY clause
            preparedStatement.setString(1, oID);
            preparedStatement.setString(2, inventoryName);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                ResultSetMetaData metaData = resultSet.getMetaData();
                int columnCount = metaData.getColumnCount();

                DefaultTableModel tableModel = new DefaultTableModel();

                // Create column names
                for (int i = 1; i <= columnCount; i++) {
                    tableModel.addColumn(metaData.getColumnName(i));
                }

                // Add data to the table model
                while (resultSet.next()) {
                    Object[] row = new Object[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        row[i - 1] = resultSet.getObject(i);
                    }
                    tableModel.addRow(row);
                }

                inventoryTable.setModel(tableModel);

            }
        } catch (SQLException e) {
            System.err.println("Error filling todo table: " + e.getMessage());
        }
    }

    public void memberTableFill(String selectedOrganization, JTable jTable) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT a.account_email FROM organization_member m Join account a ON m.account_id = a.account_id WHERE m.organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery();

            // Create a table model to store the data
            DefaultTableModel tableModel = new DefaultTableModel();
            tableModel.addColumn("S.No.");
            tableModel.addColumn("Account Email");

            int serialNumber = 1;
            while (RS.next()) {
                String accountEmail = RS.getString("account_email");
                tableModel.addRow(new Object[]{serialNumber, accountEmail});
                serialNumber++;
            }

            // Set the table model to the JTable
            jTable.setModel(tableModel);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void todoTableFill(String selectedOrganization, JTable todoTable) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT organization_id FROM organization WHERE organization_name = ?")) {
            preparedStatement.setString(1, selectedOrganization);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int organizationId = resultSet.getInt(1);
                    fillTodoTable(todoTable, organizationId);
                } else {
                    todoTable.setModel(new DefaultTableModel());
                    System.out.println("Not Found");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filling todo table: " + e.getMessage());
        }
    }

    private void fillTodoTable(JTable todoTable, int organizationId) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT t.todo_title, t.todo_description, t.todo_status, a.account_email AS account_name "
                        + "FROM todo t "
                        + "JOIN account a ON t.account_id = a.account_id "
                        + "WHERE t.organization_id =?")) {
            preparedStatement.setInt(1, organizationId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    ResultSetMetaData metaData = resultSet.getMetaData();
                    int columnCount = metaData.getColumnCount();
                    String[] columnNames = new String[columnCount + 1]; // add 1 for the serial number column
                    columnNames[0] = "S.No."; // set the column name for the serial number column
                    for (int i = 0; i < columnCount; i++) {
                        columnNames[i + 1] = metaData.getColumnName(i + 1);
                    }

                    DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

                    int serialNumber = 1; // initialize the serial number
                    do {
                        String[] row = new String[columnCount + 1]; // add 1 for the serial number column
                        row[0] = String.valueOf(serialNumber); // set the serial number
                        for (int i = 0; i < columnCount; i++) {
                            row[i + 1] = resultSet.getString(i + 1);
                        }
                        tableModel.addRow(row);
                        serialNumber++; // increment the serial number
                    } while (resultSet.next());

                    todoTable.setModel(tableModel);
                } else {
                    todoTable.setModel(new DefaultTableModel()); // clear the table
                    System.out.println("Empty Todo");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filling todo table: " + e.getMessage());
        }
    }

    void contactTableFill(String selectedOrganization, JTable contactTable) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT organization_id FROM organization WHERE organization_name = ?")) {
            preparedStatement.setString(1, selectedOrganization);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int organizationId = resultSet.getInt(1);
                    fillcontactTable(contactTable, organizationId);
                } else {
                    contactTable.setModel(new DefaultTableModel());
                    System.out.println("Not Found");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filling contact table: " + e.getMessage());
        }
    }

    private void fillcontactTable(JTable contactTable, int organizationId) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT c.contact_description, c.contact_name,c.contact_country, c.contact_phone, c.contact_address "
                        + "FROM contact c "
                        + "WHERE c.organization_id =?")) {
            preparedStatement.setInt(1, organizationId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    ResultSetMetaData metaData = resultSet.getMetaData();
                    int columnCount = metaData.getColumnCount();
                    String[] columnNames = new String[columnCount + 1]; // add 1 for the serial number column
                    columnNames[0] = "S.No."; // set the column name for the serial number column
                    for (int i = 0; i < columnCount; i++) {
                        columnNames[i + 1] = metaData.getColumnName(i + 1);
                    }

                    DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

                    int serialNumber = 1; // initialize the serial number
                    do {
                        String[] row = new String[columnCount + 1]; // add 1 for the serial number column
                        row[0] = String.valueOf(serialNumber); // set the serial number
                        for (int i = 0; i < columnCount; i++) {
                            row[i + 1] = resultSet.getString(i + 1);
                        }
                        tableModel.addRow(row);
                        serialNumber++; // increment the serial number
                    } while (resultSet.next());

                    contactTable.setModel(tableModel);
                } else {
                    contactTable.setModel(new DefaultTableModel()); // clear the table
                    System.out.println("No contacts found for this organization");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filling contact table: " + e.getMessage());
        }
    }

    public void customerTableFill(String selectedOrganization, JTable customerTable) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT organization_id FROM organization WHERE organization_name =?")) {
            preparedStatement.setString(1, selectedOrganization);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int organizationId = resultSet.getInt(1);
                    fillCustomerTable(customerTable, organizationId);
                } else {
                    customerTable.setModel(new DefaultTableModel());
                    System.out.println("Not Found");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filling customer table: " + e.getMessage());
        }
    }

    private void fillCustomerTable(JTable customerTable, int organizationId) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT c.customer_email, c.customer_gender, c.customer_age, c.customer_address "
                        + "FROM customer c "
                        + "WHERE c.organization_id =?")) {
            preparedStatement.setInt(1, organizationId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    ResultSetMetaData metaData = resultSet.getMetaData();
                    int columnCount = metaData.getColumnCount();
                    String[] columnNames = new String[columnCount + 1]; // add 1 for the serial number column
                    columnNames[0] = "S.No."; // set the column name for the serial number column
                    for (int i = 0; i < columnCount; i++) {
                        columnNames[i + 1] = metaData.getColumnName(i + 1);
                    }

                    DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

                    int serialNumber = 1; // initialize the serial number
                    do {
                        String[] row = new String[columnCount + 1]; // add 1 for the serial number column
                        row[0] = String.valueOf(serialNumber); // set the serial number
                        for (int i = 0; i < columnCount; i++) {
                            row[i + 1] = resultSet.getString(i + 1);
                        }
                        tableModel.addRow(row);
                        serialNumber++; // increment the serial number
                    } while (resultSet.next());

                    customerTable.setModel(tableModel);
                } else {
                    customerTable.setModel(new DefaultTableModel()); // clear the table
                    System.out.println("No customers found for this organization");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filling customer table: " + e.getMessage());
        }
    }

    public String createCustomer(String email, int age, String gender, String address) {
        JSONObject org = ReadOrgConfiguration();
        String oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO customer(customer_email, customer_age, customer_gender, customer_address, organization_id) VALUES (?,?,?,?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, email);
            PSTMT.setInt(2, age);
            PSTMT.setString(3, gender);
            PSTMT.setString(4, address);
            PSTMT.setString(5, oID);

            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to Created Customer";
            }

        } catch (SQLException e) {
            System.out.println("Error creating customer: " + e.getMessage());
            return "Error Adding customer";
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String getOwner(String selectedOrganization) {

        return null;
    }

    public String getOwnerIcon(String name) {
        return null;
    }

    public void WriteOrgConfiguration(String selectedOrganization) {
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT * FROM organization WHERE organization_name = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, selectedOrganization);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                String oID = RS.getString("organization_id");
                JSONObject resultJson = new JSONObject();
                resultJson.put("oId", oID);
                resultJson.put("oName", selectedOrganization);
                String invite = RS.getString("invite_link");
                String owID = RS.getString("owner_id");
                resultJson.put("oLink", invite);
                resultJson.put("owId", owID);

                String folderPath = "src/lavenderpos_gui/Config";
                Path folder = Paths.get(folderPath);
                try {
                    if (!Files.exists(folder)) {
                        Files.createDirectories(folder);
                    }

                    String filePath = folderPath + "/organization.json";
                    Path file = Paths.get(filePath);
                    if (!Files.exists(file)) {
                        Files.createFile(file);
                    }

                    Files.write(file, resultJson.toString().getBytes(), StandardOpenOption.TRUNCATE_EXISTING);
                } catch (IOException e) {
                    System.out.println("Error writing to file: " + e.getMessage());
                }
            } else {
                System.out.println("Organization not found in database.");
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving organization ID: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String CreateTodo(String title, String desc, boolean statusBool) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");

        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int status = 0;
        if (statusBool) {
            status = 1;
        }
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "INSERT INTO todo(todo_title, todo_description, todo_status, account_id, organization_id) VALUES (?,?,?,?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, title);
            PSTMT.setString(2, desc);
            PSTMT.setInt(3, status);
            PSTMT.setString(4, uID);
            PSTMT.setString(5, oID);
            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Todo item created successfully.");
                return "Success";
            } else {
                System.out.println("Failed to create todo item.");
                return "Failed to create todo item";
            }
        } catch (SQLException e) {
            System.out.println("Error creating todo item: " + e.getMessage());
            return e.getMessage();
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void utTargetFill(JComboBox utCBTarget) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT todo_title FROM todo WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                utCBTarget.addItem(RS.getString("todo_title")); // Add each result to the JComboBox
            }
            System.out.println("Todo items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void utTargetFillReturn(JComboBox utCBTarget, JTextField utTXTTitle, JTextArea utTXTDescription, JCheckBox utCBStatus) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        String target = (String) utCBTarget.getSelectedItem();
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT * FROM todo WHERE organization_id = ? AND todo_title = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setString(2, target);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                utTXTTitle.setText(RS.getString("todo_title"));
                utTXTDescription.setText(RS.getString("todo_description"));
                int isChecked = RS.getInt("todo_status");
                if (isChecked == 1) {
                    utCBStatus.setSelected(true);
                } else {
                    utCBStatus.setSelected(false);

                }
            }
            System.out.println("Todo items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void productFill(JComboBox cb) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT product_name FROM product WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                cb.addItem(RS.getString("product_name")); // Add each result to the JComboBox
            }
            System.out.println("Inventory items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void inventoryFill(JComboBox cb) {
        cb.removeAllItems();
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT inventory_name FROM inventory WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                cb.addItem(RS.getString("inventory_name")); // Add each result to the JComboBox
            }
            System.out.println("Inventory items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void categoryFill(JComboBox cb) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT category_name FROM category WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                cb.addItem(RS.getString("category_name")); // Add each result to the JComboBox
            }
            System.out.println("Category items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving category items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String updateCategory(String name, String target) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int cID = 0;
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            PreparedStatement PSTMT = CON.prepareStatement("SELECT category_id FROM category WHERE category_name =? AND organization_id =?");
            PSTMT.setString(1, target);
            PSTMT.setString(2, oID);
            try (ResultSet RS = PSTMT.executeQuery()) {
                if (RS.next()) {
                    cID = RS.getInt("category_id"); // Get the category_id, not category_name
                } else {
                    return "Category not found";
                }
            }

            PSTMT = CON.prepareStatement("UPDATE category SET category_name =? WHERE category_id =? AND organization_id =?");
            PSTMT.setString(1, name);
            PSTMT.setInt(2, cID);
            PSTMT.setString(3, oID);
            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            System.out.println("Error updating category: " + e.getMessage());
            return "Failed";
        }
    }

    public String updateInventory(String name, String target) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int cID = 0;
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            PreparedStatement PSTMT = CON.prepareStatement("SELECT inventory_id FROM inventory WHERE inventory_name =? AND organization_id =?");
            PSTMT.setString(1, target);
            PSTMT.setString(2, oID);
            try (ResultSet RS = PSTMT.executeQuery()) {
                if (RS.next()) {
                    cID = RS.getInt("inventory_id"); // Get the category_id, not category_name
                } else {
                    return "Inventory not found";
                }
            }

            PSTMT = CON.prepareStatement("UPDATE inventory SET inventory_name =? WHERE inventory_id =? AND organization_id =?");
            PSTMT.setString(1, name);
            PSTMT.setInt(2, cID);
            PSTMT.setString(3, oID);
            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            System.out.println("Error updating inventory: " + e.getMessage());
            return "Failed";
        }
    }

    public String createCategory(String name) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO category(category_name, organization_id) VALUES (?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            PSTMT.setString(2, oID); // Use oID instead of name
            PSTMT.executeUpdate(); // Use executeUpdate instead of executeQuery
            return "Success";
        } catch (SQLException e) {
            System.out.println("Error creating category: " + e.getMessage());
            return "Failed";
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String deleteProduct(String name) {
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "DELETE FROM product WHERE product_name = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Product not found";
            }

        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String deleteCategory(String name) {
        JSONObject org = ReadOrgConfiguration();
        String oID = org.getString("oId");
        int cID = 0;

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement("SELECT category_id FROM category WHERE category_name =? AND organization_id =?")) {
            pstmt.setString(1, name);
            pstmt.setString(2, oID);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    cID = rs.getInt("category_id");
                } else {
                    return "Category not found";
                }
            }

            // Check if products are using this category
            try (PreparedStatement pstmt2 = con.prepareStatement("SELECT * FROM product WHERE category_id =? AND organization_id =?")) {
                pstmt2.setInt(1, cID);
                pstmt2.setString(2, oID);
                try (ResultSet rs2 = pstmt2.executeQuery()) {
                    if (rs2.next()) {
                        return "Your products are using this category. Change It First.";
                    }
                }
            }

            // Delete the category
            try (PreparedStatement pstmt3 = con.prepareStatement("DELETE FROM category WHERE category_id =?")) {
                pstmt3.setInt(1, cID);
                int rowsAffected = pstmt3.executeUpdate();
                if (rowsAffected > 0) {
                    return "Success";
                } else {
                    return "Category not deleted";
                }
            }
        } catch (SQLException e) {
            System.out.println("Error deleting category: " + e.getMessage());
            return "Error deleting category";
        }
    }

    public String deleteInventory(String name) {
        JSONObject org = ReadOrgConfiguration();
        String oID = org.getString("oId");
        int cID = 0;

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement("SELECT inventory_id FROM inventory WHERE inventory_name =? AND organization_id =?")) {
            pstmt.setString(1, name);
            pstmt.setString(2, oID);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    cID = rs.getInt("inventory_id");
                } else {
                    return "Inventory not found";
                }
            }

            // Check if products are using this category
            try (PreparedStatement pstmt2 = con.prepareStatement("SELECT * FROM product WHERE inventory_id =? AND organization_id =?")) {
                pstmt2.setInt(1, cID);
                pstmt2.setString(2, oID);
                try (ResultSet rs2 = pstmt2.executeQuery()) {
                    if (rs2.next()) {
                        return "Your products are using this inventory. Change It First.";
                    }
                }
            }

            // Delete the category
            try (PreparedStatement pstmt3 = con.prepareStatement("DELETE FROM inventory WHERE inventory_id =?")) {
                pstmt3.setInt(1, cID);
                int rowsAffected = pstmt3.executeUpdate();
                if (rowsAffected > 0) {
                    return "Success";
                } else {
                    return "Inventory not deleted";
                }
            }
        } catch (SQLException e) {
            System.out.println("Error deleting category: " + e.getMessage());
            return "Error deleting category";
        }
    }

    public void ucuTargetFill(JComboBox cb) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT customer_email FROM customer WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                cb.addItem(RS.getString("customer_email")); // Add each result to the JComboBox
            }
            System.out.println("Customer retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving customers : " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void ucTargetFill(JComboBox utCBTarget) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT contact_name FROM contact WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                utCBTarget.addItem(RS.getString("contact_name")); // Add each result to the JComboBox
            }
            System.out.println("Contact items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving contact items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String UpdateTodo(String target, String title, String desc, boolean statusBool) {
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");

        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        int status = 0;
        if (statusBool) {
            status = 1;
        }
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "UPDATE todo SET todo_title = ?, todo_description = ?, todo_status = ?, account_id = ? WHERE todo_title = ? AND organization_id =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, title);
            PSTMT.setString(2, desc);
            PSTMT.setInt(3, status);
            PSTMT.setString(4, uID);
            PSTMT.setString(6, oID);
            PSTMT.setString(5, target);
            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Todo item updated successfully.");
                return "Success";
            } else {
                System.out.println("Failed to update todo item.");
                return "Failed to update todo item";
            }
        } catch (SQLException e) {
            System.out.println("Error updating todo item: " + e.getMessage());
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String createInventory(String name) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO inventory(inventory_name, organization_id) VALUES (?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            PSTMT.setString(2, oID); // Use oID instead of name
            PSTMT.executeUpdate(); // Use executeUpdate instead of executeQuery
            return "Success";
        } catch (SQLException e) {
            System.out.println("Error creating inventory: " + e.getMessage());
            return "Failed";
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String UpdateContact(String Target, String Name, String Desc, String Country, String Phone, String Address) {

        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "UPDATE contact SET contact_name = ?, contact_country = ?, contact_phone = ?, contact_address = ?, contact_description = ? WHERE contact_name = ? AND organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, Name);
            PSTMT.setString(2, Country);
            PSTMT.setString(3, Phone);
            PSTMT.setString(4, Address);
            PSTMT.setString(5, Desc);
            PSTMT.setString(6, Target);
            PSTMT.setString(7, oID);
            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to update contact item";
            }
        } catch (SQLException e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void setOwner(JLabel ORGtxtOwner) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT owner_id FROM organization WHERE organization_id =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery();
            if (RS.next()) {
                String ownerId = RS.getString("owner_id");
                PSTMT.close();
                query = "SELECT account_email FROM account WHERE account_id =?";
                PSTMT = CON.prepareStatement(query);
                PSTMT.setString(1, ownerId);
                RS = PSTMT.executeQuery();
                if (RS.next()) {
                    String ownerEmail = RS.getString("account_email");
                    ORGtxtOwner.setText(ownerEmail + "");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error setting owner: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String DeleteCRUD(String Target, String Op) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        String table;
        String target;
        if (Op.equals("Contact")) {
            table = "contact";
            target = "contact_name";
        } else if (Op.equals("Todo")) {
            table = "todo";
            target = "todo_title";
        } else if (Op.equals("Customer")) {
            table = "customer";
            target = "customer_email";
        } else {
            // Handle invalid Op value
            System.out.println("Invalid Op value: " + Op);
            return "Invalid Op value";
        }
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "DELETE FROM " + table + " WHERE " + target + " =? AND organization_id =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, Target);
            PSTMT.setString(2, oID);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Item deleted successfully.");
                return "Success";
            } else {
                System.out.println("Failed to delete item.");
                return "Failed to delete item";
            }
        } catch (SQLException e) {
            System.out.println("Error deleting item: " + e.getMessage());
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String createContact(String name, String desc, String country, String phone, String address) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO contact(contact_name, contact_country, contact_phone, contact_address, contact_description, organization_id) VALUES (?,?,?,?,?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            PSTMT.setString(2, country);
            PSTMT.setString(3, phone);
            PSTMT.setString(4, address);
            PSTMT.setString(5, desc);
            PSTMT.setString(6, oID);

            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            System.out.println("Error creating contact item: " + e.getMessage());
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void returnTrack(JComboBox jComboBox1, JLabel jLabel1, JLabel jLabel2, JLabel jLabel4, JLabel jLabel6, JLabel jLabel5, JTextField jTextField1, JTextArea jTextArea1, JDateChooser jDateChooser1, JTextField jTextField2, JDateChooser jDateChooser2, JTextField jTextField3) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");

        String target = (String) jComboBox1.getSelectedItem();
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT * FROM track WHERE organization_id = ? AND title_process = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setString(2, target);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                jTextField1.setText(RS.getString("title_process"));
                jTextArea1.setText(RS.getString("track_description"));
                String textStart = RS.getString("track_start");
                String textEnd = RS.getString("track_end");

                String[] startParts = textStart.split(" ");
                String startDate = startParts[0]; // YYYY-MM-DD
                String startTime = startParts[1]; // HH:MM:SS

                String[] endParts = textEnd.split(" ");
                String endDate = endParts[0]; // YYYY-MM-DD
                String endTime = endParts[1]; // HH:MM:SS

                java.util.Date startDateObject = null;
                try {
                    startDateObject = new SimpleDateFormat("yyyy-MM-dd").parse(startDate);
                } catch (ParseException ex) {
                    Logger.getLogger(DatabaseLogic.class.getName()).log(Level.SEVERE, null, ex);
                }
                jDateChooser1.setDate(startDateObject);

                java.util.Date endDateObject = null;
                try {
                    endDateObject = new SimpleDateFormat("yyyy-MM-dd").parse(endDate);
                } catch (ParseException ex) {
                    Logger.getLogger(DatabaseLogic.class.getName()).log(Level.SEVERE, null, ex);
                }
                jDateChooser2.setDate(endDateObject);

                jTextField2.setText(startTime); // HH:MM:SS
                jTextField3.setText(endTime);
            }
            System.out.println("Todo items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String deleteTrack(String target) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "DELETE FROM track WHERE title_process = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, target);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Track not found";
            }

        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public void trackTargetFill(JComboBox cb) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM track WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                cb.addItem(RS.getString("title_process")); // Add each result to the JComboBox
            }
            System.out.println("Contact items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving contact items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String updateTrack(String target, String title, String description, Date startDate, String startTime, Date endDate, String endTime) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        Date Track_Start_Date = new java.sql.Date(startDate.getTime());
        String Track_Start_Date_String = Track_Start_Date.toString();

        String Track_Start = Track_Start_Date_String + " " + startTime;

        Date Track_End_Date = new java.sql.Date(endDate.getTime());
        String Track_End_Date_String = Track_End_Date.toString();

        String Track_End = Track_End_Date_String + " " + endTime;

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "UPDATE track SET title_process = ?, track_description = ?, track_start = ?, track_end = ? WHERE organization_id = ? AND title_process =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, title);
            PSTMT.setString(2, description);
            PSTMT.setString(3, Track_Start);
            PSTMT.setString(4, Track_End);
            PSTMT.setString(5, oID);
            PSTMT.setString(6, target);

            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to update track item";
            }
        } catch (SQLException e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String createTrack(String title, String description, Date startDate, String startTime, Date endDate, String endTime) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        Date Track_Start_Date = new java.sql.Date(startDate.getTime());
        String Track_Start_Date_String = Track_Start_Date.toString();

        String Track_Start = Track_Start_Date_String + " " + startTime;

        Date Track_End_Date = new java.sql.Date(endDate.getTime());
        String Track_End_Date_String = Track_End_Date.toString();

        String Track_End = Track_End_Date_String + " " + endTime;
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO track(title_process, track_description, track_start,track_end, organization_id) VALUES (?,?,?,?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, title);
            PSTMT.setString(2, description);
            PSTMT.setString(3, Track_Start);
            PSTMT.setString(4, Track_End);
            PSTMT.setString(5, oID);

            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            System.out.println("Error creating track item: " + e.getMessage());
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String createCalendar(String title, String description, Date date) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO calendar(calendar_plan_title, calendar_description, calendar_plan_date ,organization_id) VALUES (?,?,?,?)";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, title);
            PSTMT.setString(2, description);
            PSTMT.setDate(3, new java.sql.Date(date.getTime()));
            PSTMT.setString(4, oID);

            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            System.out.println("Error creating schedule: " + e.getMessage());
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void updateCalendar(JComboBox jComboBox1, JTextField title, JTextArea description, JDateChooser jDateChooser1) {
        String target = (String) jComboBox1.getSelectedItem();
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM calendar WHERE calendar_plan_title = ? AND organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, target);
            PSTMT.setString(2, oID);
            ResultSet RS = PSTMT.executeQuery();

            if (RS.next()) {
                title.setText(RS.getString("calendar_plan_title"));
                description.setText(RS.getString("calendar_description"));
                java.sql.Date dbDate = RS.getDate("calendar_plan_date");
                java.util.Date utilDate = new java.util.Date(dbDate.getTime());
                jDateChooser1.setDate(utilDate);
            } else {
                // handle the case where no row is found
                System.out.println("No schedule found");
            }
        } catch (SQLException e) {
            System.out.println("Error creating schedule: " + e.getMessage());
        }
    }

    public String updateCalendar(String target, String title, String description, Date date) {
        int cID = 0;
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {

            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT * FROM calendar WHERE calendar_plan_title = ? AND organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, target);
            PSTMT.setString(2, oID);
            ResultSet RS = PSTMT.executeQuery();

            if (RS.next()) {
                cID = RS.getInt("calendar_id");
            } else {
                // handle the case where no row is found
                System.out.println("No schedule found");
            }

            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "UPDATE calendar SET calendar_plan_title = ?, calendar_description = ?, calendar_plan_date = ? WHERE calendar_id = ? AND organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, title);
            PSTMT.setString(2, description);
            PSTMT.setDate(3, new java.sql.Date(date.getTime()));
            PSTMT.setInt(4, cID);
            PSTMT.setString(5, oID);
            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to update schedule";
            }
        } catch (SQLException e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void fillCalendarCB(JComboBox cb) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT calendar_plan_title FROM calendar WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery(); // Use executeQuery instead of executeUpdate
            System.out.println(PSTMT);
            while (RS.next()) {
                cb.addItem(RS.getString("calendar_plan_title")); // Add each result to the JComboBox
            }
            System.out.println("Todo items retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String deleteCalendar(String target) {
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "DELETE FROM calendar WHERE calendar_plan_title = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, target);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Schedule not found";
            }

        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public void organizationTrackTable(JTable jTable, String selectedOrganization) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT title_process, track_description, track_start, track_end FROM track WHERE organization_id =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            ResultSet RS = PSTMT.executeQuery();

            // Create a TableModel to store the data
            DefaultTableModel tableModel = new DefaultTableModel();
            tableModel.addColumn("S/N");
            tableModel.addColumn("Process");
            tableModel.addColumn("Description");
            tableModel.addColumn("Start");
            tableModel.addColumn("End");

            int serialNumber = 1; // Initialize serial number
            while (RS.next()) {
                String process = RS.getString("title_process");
                Timestamp start = RS.getTimestamp("track_start"); // Use getTimestamp() instead of getDate()
                String description = RS.getString("track_description");
                Timestamp end = RS.getTimestamp("track_end"); // Use getTimestamp() instead of getDate()
                tableModel.addRow(new Object[]{serialNumber, process, description, start, end});
                serialNumber++; // Increment serial number
            }

            // Set the TableModel to the JTable
            jTable.setModel(tableModel);
        } catch (SQLException e) {
            System.out.println("Error creating contact item: " + e.getMessage());
        }
    }

    public void organizationCalendarTable(JTable jTable1, String selectedOrganization) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT calendar_plan_title, calendar_plan_date, calendar_description FROM calendar WHERE organization_id =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            ResultSet RS = PSTMT.executeQuery();

            // Create a TableModel to store the data
            DefaultTableModel tableModel = new DefaultTableModel();
            tableModel.addColumn("S/N");
            tableModel.addColumn("Title");
            tableModel.addColumn("Date");
            tableModel.addColumn("Description");

            int serialNumber = 1; // Initialize serial number
            while (RS.next()) {
                String title = RS.getString("calendar_plan_title");
                Date date = RS.getDate("calendar_plan_date");
                String description = RS.getString("calendar_description");
                tableModel.addRow(new Object[]{serialNumber, title, date, description});
                serialNumber++; // Increment serial number
            }

            // Set the TableModel to the JTable
            jTable1.setModel(tableModel);
        } catch (SQLException e) {
            System.out.println("Error creating contact item: " + e.getMessage());
        }
    }

    public String settingsChangeInfo(String target, String name, String invite) {
        if (invite.startsWith(name + "/")) {
            return updateSettingsChangeInfo(name, invite);
        } else {
            invite = name + "/" + invite;
            return updateSettingsChangeInfo(name, invite);
        }
    }

    public String updateSettingsChangeInfo(String name, String invite) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "UPDATE organization SET organization_name = ?, invite_link = ? WHERE organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, name);
            PSTMT.setString(2, invite);
            PSTMT.setString(3, oID);
            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to change organization information.";
            }
        } catch (SQLException e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String ownerOrNot() {
        JSONObject org = ReadOrgConfiguration();
        owID = org.getString("owId");
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        System.out.println(owID + " " + uID);
        if (owID.equals(uID)) { // Use equals() to compare strings
            return "Owner";
        } else {
            return "Member";
        }
    }

    public String leaveOrganization() {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "DELETE FROM organization_member WHERE organization_id = ? AND account_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setString(2, uID);
            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to leave organization";
            }
        } catch (SQLException e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }

    }

    public String RemoveMember(String target) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "DELETE FROM organization_member WHERE organization_id = ? AND account_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setString(2, target);
            System.out.println(PSTMT);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to remove member";
            }
        } catch (SQLException e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void organizationSearch(JLabel jLabel) {
        JSONObject org = ReadOrgConfiguration();
        String oName = org.getString("oName");
        String tableName = "org_" + oName;

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement("SHOW TABLES LIKE ?")) {
            pstmt.setString(1, tableName); // Set parameter for table name
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                jLabel.setText(tableName);
            } else {
                jLabel.setText("Table not found.");
            }
        } catch (Exception e) {
            System.out.println("Error searching organization: " + e.getMessage());
        }
    }

    public int returnColumnNumber(String tableName) {
        int columnCount = 0;
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "SELECT * FROM " + tableName;
            PSTMT = CON.prepareStatement(query);
            ResultSet rs = PSTMT.executeQuery();

            // Get the column count
            ResultSetMetaData metaData = rs.getMetaData();
            columnCount = metaData.getColumnCount();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
        return columnCount;
    }

    public String[] returnColumnNames(String tableName) {

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            RS = CON.createStatement().executeQuery("SELECT * FROM " + tableName);
            ResultSetMetaData metaData = RS.getMetaData();

            String[] columnNames = new String[metaData.getColumnCount()];

            for (int i = 1; i <= metaData.getColumnCount(); i++) {
                columnNames[i - 1] = metaData.getColumnName(i);
            }

            return columnNames;
        } catch (SQLException e) {
            System.out.println("Error retrieving column names: " + e.getMessage());
            return null;
        }
    }

    public String returnOwnTable() {
        JSONObject org = ReadOrgConfiguration();
        String oName = org.getString("oName");
        String tableName = "org_" + oName;
        return tableName;
    }

    public String nullOrNotNull(Boolean att) {
        if (att == true) {
            return "Not Null";
        } else {
            return "Null";
        }
    }

    public String createTable(String columnName2, String columnType2, Boolean columnAtt2) throws SQLException {
        String tableName = returnOwnTable();
        String sql = "CREATE TABLE " + tableName + " ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + columnName2 + " " + columnType2 + " " + (columnAtt2 ? "NOT NULL" : "NULL")
                + ")";

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            System.out.println(pstmt);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Table '" + tableName + "' already exists.";
            } else {
                return "Success";
            }
        } catch (SQLException e) {
            throw e; // Re-throw the exception for proper handling
        }
    }

    public String createTable(String columnName2, String columnType2, Boolean columnAtt2, String columnName3, String columnType3, Boolean columnAtt3) throws SQLException {
        String tableName = returnOwnTable();
        String sql = "CREATE TABLE " + tableName + " ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + columnName2 + " " + columnType2 + " " + (columnAtt2 ? "NOT NULL" : "NULL") + ", "
                + columnName3 + " " + columnType3 + " " + (columnAtt3 ? "NOT NULL" : "NULL")
                + ")";

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            System.out.println(pstmt);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Table '" + tableName + "' already exists.";
            } else {
                return "Success";
            }
        } catch (SQLException e) {
            throw e; // Re-throw the exception for proper handling
        }
    }

    public String createTable(String columnName2, String columnType2, Boolean columnAtt2, String columnName3, String columnType3, Boolean columnAtt3, String columnName4, String columnType4, Boolean columnAtt4) throws SQLException {
        String tableName = returnOwnTable();
        String sql = "CREATE TABLE " + tableName + " ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + columnName2 + " " + columnType2 + " " + (columnAtt2 ? "NOT NULL" : "NULL") + ", "
                + columnName3 + " " + columnType3 + " " + (columnAtt3 ? "NOT NULL" : "NULL") + ", "
                + columnName4 + " " + columnType4 + " " + (columnAtt4 ? "NOT NULL" : "NULL")
                + ")";

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            System.out.println(pstmt);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Table '" + tableName + "' already exists.";
            } else {
                return "Success";
            }
        } catch (SQLException e) {
            throw e; // Re-throw the exception for proper handling
        }
    }

    public String createTable(String columnName2, String columnType2, Boolean columnAtt2, String columnName3, String columnType3, Boolean columnAtt3, String columnName4, String columnType4, Boolean columnAtt4, String columnName5, String columnType5, Boolean columnAtt5) throws SQLException {
        String tableName = returnOwnTable();
        String sql = "CREATE TABLE " + tableName + " ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + columnName2 + " " + columnType2 + " " + (columnAtt2 ? "NOT NULL" : "NULL") + ", "
                + columnName3 + " " + columnType3 + " " + (columnAtt3 ? "NOT NULL" : "NULL") + ", "
                + columnName4 + " " + columnType4 + " " + (columnAtt4 ? "NOT NULL" : "NULL") + ", "
                + columnName5 + " " + columnType5 + " " + (columnAtt5 ? "NOT NULL" : "NULL")
                + ")";

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            System.out.println(pstmt);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Table '" + tableName + "' already exists.";
            } else {
                return "Success";
            }
        } catch (SQLException e) {
            throw e; // Re-throw the exception for proper handling
        }
    }

    public String createTable(String columnName2, String columnType2, Boolean columnAtt2, String columnName3, String columnType3, Boolean columnAtt3, String columnName4, String columnType4, Boolean columnAtt4, String columnName5, String columnType5, Boolean columnAtt5, String columnName6, String columnType6, Boolean columnAtt6) throws SQLException {
        String tableName = returnOwnTable();
        String sql = "CREATE TABLE " + tableName + " ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + columnName2 + " " + columnType2 + " " + (columnAtt2 ? "NOT NULL" : "NULL") + ", "
                + columnName3 + " " + columnType3 + " " + (columnAtt3 ? "NOT NULL" : "NULL") + ", "
                + columnName4 + " " + columnType4 + " " + (columnAtt4 ? "NOT NULL" : "NULL") + ", "
                + columnName5 + " " + columnType5 + " " + (columnAtt5 ? "NOT NULL" : "NULL") + ", "
                + columnName6 + " " + columnType6 + " " + (columnAtt6 ? "NOT NULL" : "NULL")
                + ")";

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            System.out.println(pstmt);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Table '" + tableName + "' already exists.";
            } else {
                return "Success";
            }
        } catch (SQLException e) {
            throw e; // Re-throw the exception for proper handling
        }
    }

    public void organizationOtherTable(JTable jTable4, String tableName) {
        try {
            if (tableName == "Organization not found.") {
                DefaultTableModel tableModel = new DefaultTableModel();
                jTable4.setModel(tableModel);
            } else {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "SELECT * FROM " + tableName;
                PSTMT = CON.prepareStatement(query);
                RS = PSTMT.executeQuery();

                // Get the column names
                ResultSetMetaData metaData = RS.getMetaData();
                int columnCount = metaData.getColumnCount();
                String[] columnNames = new String[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    columnNames[i - 1] = metaData.getColumnName(i);
                }

                // Get the data
                List<String[]> data = new ArrayList<>();
                while (RS.next()) {
                    String[] row = new String[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        row[i - 1] = RS.getString(i);
                    }
                    data.add(row);
                }

                // Create a table model
                DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
                for (String[] row : data) {
                    tableModel.addRow(row);
                }

                // Set the table model to the JTable
                jTable4.setModel(tableModel);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public String createRow(String c2) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO " + tableName + "(" + columnName[1] + ") VALUES (?) ";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, c2);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to add row";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public String createRow(String c2, String c3) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO " + tableName + "(" + columnName[1] + ", " + columnName[2] + ") VALUES (?,?) ";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, c2);
            PSTMT.setString(2, c3);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to add row";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public String createRow(String c2, String c3, String c4) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO " + tableName + "(" + columnName[1] + ", " + columnName[2] + ", " + columnName[3] + ") VALUES (?,?,?) ";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, c2);
            PSTMT.setString(2, c3);
            PSTMT.setString(3, c4);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to add row";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public String createRow(String c2, String c3, String c4, String c5) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO " + tableName + "(" + columnName[1] + ", " + columnName[2] + ", " + columnName[3] + ", " + columnName[4] + ") VALUES (?,?,?,?) ";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, c2);
            PSTMT.setString(2, c3);
            PSTMT.setString(3, c4);
            PSTMT.setString(4, c5);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to add row";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public String createRow(String c2, String c3, String c4, String c5, String c6) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "INSERT INTO " + tableName + "(" + columnName[1] + ", " + columnName[2] + ", " + columnName[3] + ", " + columnName[4] + ", " + columnName[5] + ") VALUES (?,?,?,?,?) ";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, c2);
            PSTMT.setString(2, c3);
            PSTMT.setString(3, c4);
            PSTMT.setString(4, c5);
            PSTMT.setString(5, c6);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "Failed to add row";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public void ownFill(JComboBox cb) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            query = "SELECT * FROM " + tableName;
            PSTMT = CON.prepareStatement(query);
            RS = PSTMT.executeQuery();
            System.out.println(PSTMT);
            while (RS.next()) {
                cb.addItem(RS.getString(columnName[0])); // Add each result to the JComboBox
            }
            System.out.println(" retrieved successfully.");
        } catch (SQLException e) {
            System.out.println("Error retrieving todo items: " + e.getMessage());
        } finally {
            try {
                if (RS != null) {
                    RS.close();
                }
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public void returnValueRU(String target, JTextField jTextField17, JTextField jTextField18, JTextField jTextField19, JTextField jTextField20, JTextField jTextField16) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        int columnNumber = returnColumnNumber(tableName);

        if (columnNumber == 2) {
            try {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "SELECT * FROM " + tableName + " WHERE " + columnName[0] + " = " + target + "; ";
                PSTMT = CON.prepareStatement(query);
                RS = PSTMT.executeQuery();
                System.out.println(PSTMT);
                while (RS.next()) {
                    jTextField17.setText(RS.getString(2));
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        if (columnNumber == 3) {
            try {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "SELECT * FROM " + tableName + " WHERE " + columnName[0] + " = " + target + "; ";
                PSTMT = CON.prepareStatement(query);
                RS = PSTMT.executeQuery();
                System.out.println(PSTMT);
                while (RS.next()) {
                    jTextField17.setText(RS.getString(2));
                    jTextField18.setText(RS.getString(3));
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        if (columnNumber == 4) {
            try {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "SELECT * FROM " + tableName + " WHERE " + columnName[0] + " = " + target + "; ";
                PSTMT = CON.prepareStatement(query);
                RS = PSTMT.executeQuery();
                System.out.println(PSTMT);
                while (RS.next()) {
                    jTextField17.setText(RS.getString(2));
                    jTextField18.setText(RS.getString(3));
                    jTextField19.setText(RS.getString(4));
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        if (columnNumber == 5) {
            try {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "SELECT * FROM " + tableName + " WHERE " + columnName[0] + " = " + target + "; ";
                PSTMT = CON.prepareStatement(query);
                RS = PSTMT.executeQuery();
                System.out.println(PSTMT);
                while (RS.next()) {
                    jTextField17.setText(RS.getString(2));
                    jTextField18.setText(RS.getString(3));
                    jTextField19.setText(RS.getString(4));
                    jTextField20.setText(RS.getString(5));
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        if (columnNumber == 6) {
            try {
                CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                query = "SELECT * FROM " + tableName + " WHERE " + columnName[0] + " = " + target + "; ";
                PSTMT = CON.prepareStatement(query);
                RS = PSTMT.executeQuery();
                System.out.println(PSTMT);
                while (RS.next()) {
                    jTextField17.setText(RS.getString(2));
                    jTextField18.setText(RS.getString(3));
                    jTextField19.setText(RS.getString(4));
                    jTextField20.setText(RS.getString(5));
                    jTextField16.setText(RS.getString(6));
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

    }

    public String updateRow(String target, String c2) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement pstmt = CON.prepareStatement("UPDATE " + tableName + " SET " + columnName[1] + " = ? WHERE " + columnName[0] + " = ?;");
            pstmt.setString(1, c2);
            pstmt.setString(2, target);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "No row updated";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public String updateRow(String target, String c2, String c3) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement pstmt = CON.prepareStatement("UPDATE " + tableName + " SET " + columnName[1] + " = ?, " + columnName[2] + " = ? WHERE " + columnName[0] + " = ?;");
            pstmt.setString(1, c2);
            pstmt.setString(2, c3);
            pstmt.setString(3, target);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "No row updated";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }

    }

    public String updateRow(String target, String c2, String c3, String c4) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement pstmt = CON.prepareStatement("UPDATE " + tableName + " SET " + columnName[1] + " = ?, " + columnName[2] + " = ?, " + columnName[3] + " = ? WHERE " + columnName[0] + " = ?;");
            pstmt.setString(1, c2);
            pstmt.setString(2, c3);
            pstmt.setString(3, c4);
            pstmt.setString(4, target);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "No row updated";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public String updateRow(String target, String c2, String c3, String c4, String c5) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement pstmt = CON.prepareStatement("UPDATE " + tableName + " SET " + columnName[1] + " = ?, " + columnName[2] + " = ?, " + columnName[3] + " = ?, " + columnName[4] + " = ? WHERE " + columnName[0] + " = ?;");
            pstmt.setString(1, c2);
            pstmt.setString(2, c3);
            pstmt.setString(3, c4);
            pstmt.setString(4, c5);
            pstmt.setString(5, target);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "No row updated";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }

    }

    public String updateRow(String target, String c2, String c3, String c4, String c5, String c6) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement pstmt = CON.prepareStatement("UPDATE " + tableName + " SET " + columnName[1] + " = ?, " + columnName[2] + " = ?, " + columnName[3] + " = ?, " + columnName[4] + " = ?, " + columnName[5] + " = ? WHERE " + columnName[0] + " = ?;");
            pstmt.setString(1, c2);
            pstmt.setString(2, c3);
            pstmt.setString(3, c4);
            pstmt.setString(4, c5);
            pstmt.setString(5, c6);
            pstmt.setString(6, target);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "No row updated";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }

    }

    public String deleteRow(String target) {
        String tableName = returnOwnTable();
        String[] columnName = returnColumnNames(tableName);
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PSTMT = CON.prepareStatement("DELETE FROM " + tableName + " WHERE " + columnName[0] + " = ?;");
            PSTMT.setString(1, target);
            int rowsAffected = PSTMT.executeUpdate();
            if (rowsAffected > 0) {
                return "Success";
            } else {
                return "No row deleted";
            }
        } catch (Exception e) {
            return e.getMessage();
        } finally {
            try {
                if (PSTMT != null) {
                    PSTMT.close();
                }
                if (CON != null) {
                    CON.close();
                }
            } catch (SQLException e) {
                return e.getMessage();
            }
        }
    }

    public String deleteTable() {
        String tableName = returnOwnTable();
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PSTMT = CON.prepareStatement("DROP TABLE " + tableName);
            PSTMT.executeUpdate(); // No need to check rowsAffected, DROP TABLE will either succeed or throw an exception
            return "Success";
        } catch (SQLException e) {
            return "Error deleting table: " + e.getMessage();
        }

    }

    public String createColumn(String name, String type, boolean nullOrNot, String target) {
        String tableName = returnOwnTable();
        String notNull = nullOrNot ? "" : "NOT NULL";

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "ALTER TABLE " + tableName + " ADD COLUMN " + name + " " + type + " " + notNull + " AFTER " + target + ";";
            PSTMT = CON.prepareStatement(sql);
            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            return "Error creating column: " + e.getMessage();
        }
    }

    public String updateColumn(String old_name, String new_name, String data_type) {
        String tableName = returnOwnTable();
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "ALTER TABLE " + tableName + " CHANGE " + old_name + " " + new_name + " " + data_type + ";";
            System.out.println(sql);
            PSTMT = CON.prepareStatement(sql);
            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            return "Error updating column: " + e.getMessage();
        }
    }

    public String deleteColumn(String target) {
        String tableName = returnOwnTable();
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "ALTER TABLE " + tableName + " DROP COLUMN " + target + ";";
            PSTMT = CON.prepareStatement(sql);
            PSTMT.executeUpdate();
            return "Success";
        } catch (SQLException e) {
            return "Error deleting column: " + e.getMessage();
        }
    }

    public void fillMemberDB(JComboBox jComboBox1) {
        JSONObject org = ReadOrgConfiguration();
        oID = org.getString("oId");
        owID = org.getString("owId");
        JSONObject user = ReadUserConfiguration();
        uID = user.getString("uId");
        String owEmail = getOwnerEmail(owID); // Get the email associated with owID

        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT a.account_email FROM organization_member m Join account a ON m.account_id = a.account_id WHERE m.organization_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            RS = PSTMT.executeQuery();

            // Clear the JComboBox before adding new items
            jComboBox1.removeAllItems();

            while (RS.next()) {
                String email = RS.getString("account_email");
                if (!email.equals(owEmail)) {
                    jComboBox1.addItem(email);
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

// Method to get the email associated with owID
    private String getOwnerEmail(String owID) {
        String owEmail = "";
        try {
            CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            query = "SELECT a.account_email FROM account a WHERE a.account_id = ?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, owID);
            RS = PSTMT.executeQuery();

            if (RS.next()) {
                owEmail = RS.getString("account_email");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return owEmail;
    }

    public String RemoveMember1(String target) {
    JSONObject org = ReadOrgConfiguration();
    oID = org.getString("oId");
    try {
        CON = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        query = "SELECT account_id FROM account WHERE account_email =?";
        PSTMT = CON.prepareStatement(query);
        PSTMT.setString(1, target);
        RS = PSTMT.executeQuery();
        
        if (RS.next()) {
            int accountID = RS.getInt("account_id");
            query = "DELETE FROM organization_member WHERE organization_id =? and account_id =?";
            PSTMT = CON.prepareStatement(query);
            PSTMT.setString(1, oID);
            PSTMT.setInt(2, accountID);
            PSTMT.executeUpdate();
            return "Success";
        } else {
            return "Member not found";
        }
    } catch (Exception e) {
        return e.getMessage();
    }
}
}
