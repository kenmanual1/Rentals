package com.rentals;

import javax.swing.*;
import java.awt.*;

public class LoginForm {

    private JFrame framepanel;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPanel JPanelcenter;
    private JLabel JLabeltitle;
    private JPanel Jpanelpanel;
    private JButton JButtonlogin;
    private JPanel Jpanelbutton;
    private JPanel Jpanelcenter;
    private JLabel JLabelusername;
    private JLabel JLabelpassword;
    private JTextField JTextFieldusername;
    private JPasswordField JPasswordFieldpassword;
    private JPanel Jpanelform;
    private JPanel Jpanelformcenter;
    private JLabel JLabeltitleform;
    private JLabel JLabelusernameform;
    private JLabel JLabelpasswordform;
    private JTextField JTextFieldusernameform;
    private JPasswordField JPasswordFieldpasswordform;
    private JPanel Jpanelformbutton;
    private JButton JButtonloginform;
    private JButton JButtoncloseform;
    private JPanel frameContentPane;
    private JPasswordField txtpassword;
    private JPanel Jpanelcenter2;
    private JPanel framepanel2;
    private JLabel JLabeltitle2;
    private JLabel JLabelusername2;
    private JLabel JLabelpassword2;
    private JTextField JTextFieldusername2;
    private JPasswordField JPasswordFieldpassword2;
    private JButton JButtonlogin2;
    private JButton JButtonclose2;
    private JPanel Jpanelbutton2;
    private JPanel Jpanelcenter3;
    private JPanel framepanel3;
    private JLabel JLabeltitle3;
    private JLabel JLabelusername3;
    private JLabel JLabelpassword3;
    private JTextField JTextFieldusername3;
    private JPasswordField JPasswordFieldpassword3;
    private JButton JButtonlogin3;
    private JButton JButtonclose3;
    private JPanel Jpanelbutton3;
    private JPanel Jpanelcenter4;
    private JPanel framepanel4;
    private JLabel JLabeltitle4;
    private JLabel JLabelusername4;
    private JLabel JLabelpassword4;
    private JTextField JTextFieldusername4;
    private JPasswordField JPasswordFieldpassword4;
    private JButton JButtonlogin4;
    private JButton JButtonclose4;
    private JPanel Jpanelbutton4;
    private JPanel Jpanelcenter5;
    private JPanel framepanel5;
    private JLabel JLabeltitle5;
    private JLabel JLabelusername5;
    private JLabel JLabelpassword5;
    private JTextField JTextFieldusername5;
    private JPasswordField JPasswordFieldpassword5;
    private JButton JButtonlogin5;
    private JButton JButtonclose5;
    private JPanel Jpanelbutton5;
    private JPanel Jpanelcenter6;
    private JPanel framepanel6;
    private JLabel JLabeltitle6;
    private JLabel JLabelusername6;
    private JLabel JLabelpassword6;
    private JTextField JTextFieldusername6;
    private JPasswordField JPasswordFieldpassword6;
    private JButton JButtonlogin6;
    private JButton JButtonclose6;
    private JPanel Jpanelbutton6;
    private JPanel Jpanelcenter7;
    private JPanel framepanel7;
    private JLabel JLabeltitle7;
    private JLabel JLabelusername7;
    private JLabel JLabelpassword7;
    private JTextField JTextFieldusername7;
    private JPasswordField JPasswordFieldpassword7;
    private JButton JButtonlogin7;
    private JButton JButtonclose7;
    private JPanel Jpanelbutton7;
    private JPanel Jpanelcenter8;
    private JPanel framepanel8;
    private JLabel JLabeltitle8;
    private JLabel JLabelusername8;
    private JLabel JLabelpassword8;
    private JButton logoutButton;
    private JButton JButtonRent;

    public LoginForm() {
        framepanel = new JFrame("Vehicle Rental System - Login");
        framepanel.setSize(400, 250);
        framepanel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        framepanel.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Vehicle Rental Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2, 2, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        center.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        center.add(txtUsername);

        center.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        center.add(txtPassword);

        panel.add(center, BorderLayout.CENTER);

        JButton btnLogin = new JButton("Login");
        panel.add(btnLogin, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> login());

        framepanel.setContentPane(panel);
        framepanel.setVisible(true);
    }

    private void login() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        if (user.equals("admin") && pass.equals("1234")) {
            framepanel.dispose();
            new MainMenu();
        } else {
            JOptionPane.showMessageDialog(framepanel,
                    "Invalid Login Details",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
