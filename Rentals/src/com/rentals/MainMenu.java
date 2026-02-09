package com.rentals;

import javax.swing.*;
import java.awt.*;

public class MainMenu {

    private JFrame frame;
    private JPanel panel;
    private JLabel JLabeltitle;
    private JPanel Jpanelbutton;
    private JButton btnRent;
    private JButton btnLogout;
    private JButton JButtonRent;
    private JButton JButtonLogout;
    private JButton logoutButton;
    private JButton JbtnRent;
    private JButton JbtnLogout;
    private JPanel Jpanelcenter;


    public MainMenu() {
        frame = new JFrame("Vehicle Rental System");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Main Menu", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(2, 1, 10, 10));
        buttons.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JButton btnRent = new JButton("Rent Vehicle");
        JButton btnLogout = new JButton("Logout");

        buttons.add(btnRent);
        buttons.add(btnLogout);

        panel.add(buttons, BorderLayout.CENTER);

        btnRent.addActionListener(e -> new VehicleRentalForm());
        btnLogout.addActionListener(e -> {
            frame.dispose();
            new LoginForm();
        });

        frame.setContentPane(panel);
        frame.setVisible(true);
    }
}
