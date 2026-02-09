package com.rentals;

import javax.swing.*;
import java.awt.*;

public class VehicleRentalForm {

    private JFrame frame;
    private JComboBox<String> vehicleBox;
    private JTextField txtDays;
    private JPanel JPanelcenter;
    private JLabel JLabeltitle;
    private JPanel Jpanelpanel;
    private JButton JButtonsubmit;
    private JButton JButtonclose;
    private JPanel Jpanelbutton;
    private JPanel Jpanelcenter;
    private JLabel JLabelvehicle;
    private JLabel JLabeldays;
    private JComboBox<String> JComboBoxvehicle;
    private JTextField JTextFielddays;
    private JPanel Jpanelform;
    private JPanel Jpanelformcenter;
    private JButton JButtonsubmitform;
    private JButton JButtoncloseform;
    private JPanel Jpanelformbutton;
    private JPanel frameContentPane;
    private JLabel JLabeltitleform;
    private JPanel Jpanelformtitle;
    private JPanel Jpanelformmain;
    private JPanel Jpanelformcentermain;
    private JLabel JLabelvehicleform;
    private JLabel JLabeldaysform;
    private JComboBox<String> JComboBoxvehicleform;
    private JTextField JTextFielddaysform;
    private JButton JButtonsubmitformmain;
    private JButton JButtoncloseformmain;
    private JPanel framePanel;
    private JLabel JLabeltitlemain;
    private JPanel Jpanelmain;
    private JPanel Jpanelmaincenter;
    private JLabel JLabelvehiclemain;
    private JLabel JLabeldaysmain;
    private JComboBox<String> JComboBoxvehiclemain;
    private JTextField JTextFielddaysmain;
    private JButton JButtonsubmitmain;
    private JButton JButtonclosemain;


    public VehicleRentalForm() {
        frame = new JFrame("Rent a Vehicle");
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Vehicle Rental Form", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(3, 2, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        center.add(new JLabel("Select Vehicle:"));
        vehicleBox = new JComboBox<>(new String[]{"Car", "Bike", "Van"});
        center.add(vehicleBox);

        center.add(new JLabel("Number of Days:"));
        txtDays = new JTextField();
        center.add(txtDays);

        JButton btnSubmit = new JButton("Submit");
        JButton btnClose = new JButton("Close");

        center.add(btnSubmit);
        center.add(btnClose);

        panel.add(center, BorderLayout.CENTER);

        btnSubmit.addActionListener(e -> rentVehicle());
        btnClose.addActionListener(e -> frame.dispose());

        frame.setContentPane(panel);
        frame.setVisible(true);
    }

    private void rentVehicle() {
        String vehicle = (String) vehicleBox.getSelectedItem();
        String days = txtDays.getText();

        JOptionPane.showMessageDialog(frame,
                "Vehicle: " + vehicle + "\nDays: " + days + "\nRental Successful!");
    }
}
