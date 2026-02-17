/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lavenderpos_gui.Component;

import java.awt.Component;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author zarnihlawn
 */
public class ImageRenderer extends DefaultTableCellRenderer  {
    
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (value instanceof byte[]) {
            byte[] imageData = (byte[]) value;
            ImageIcon icon = new ImageIcon(imageData);
            Image image = icon.getImage(); // transform it
            Image newimg = image.getScaledInstance(200, 200, java.awt.Image.SCALE_SMOOTH);  // scale it the smooth way  
            icon = new ImageIcon(newimg);  // transform it back
            label.setIcon(icon);
        }
        return label;
    }
}
