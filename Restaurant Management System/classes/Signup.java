package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class Signup extends JFrame implements ActionListener {

    JButton back;
    JButton signUp;
    JTextField usernameField, emailField;
    JPasswordField passwordField;

    public Signup() {
        JFrame j = new JFrame("Sign up page");
        int frameWidth = 1200;
        int frameHeight = 700;
        j.setSize(frameWidth, frameHeight);
        j.setLayout(null);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setLocationRelativeTo(null);
        ImageIcon backgroundIcon = new ImageIcon("C:/Users/Farnaz Faria/Downloads/Green Illustrative Food Journal Presentation.jpg");
        JLabel background = new JLabel(backgroundIcon);
        background.setBounds(0, 0, frameWidth, frameHeight);
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, frameWidth, frameHeight);
        panel.setOpaque(false);
        panel.setLayout(null);

        back = new JButton("Back");
        back.setBounds(150, 300, 100, 40);
        back.setBackground(Color.decode("#0080FF"));
        back.addActionListener(this);
        panel.add(back);

        signUp = new JButton("Sign up");
        signUp.setBounds(300, 300, 100, 40);
        signUp.setBackground(Color.decode("#0080FF"));
        panel.add(signUp);

        JLabel S1 = new JLabel("Sign up");
        S1.setBounds(100, 50, 100, 40);
        panel.add(S1);
        
        JLabel L2 = new JLabel("User Name: ");
        L2.setBounds(100, 100, 100, 40);
        panel.add(L2);
        
        usernameField = new JTextField();
        usernameField.setBounds(250, 100, 150, 40);
        panel.add(usernameField);
        
        JLabel L1 = new JLabel("User Email: ");
        L1.setBounds(100, 150, 100, 40);
        panel.add(L1);
        
        emailField = new JTextField();
        emailField.setBounds(250, 150, 150, 40);
        panel.add(emailField);
        
        JLabel L3 = new JLabel("Password: ");
        L3.setBounds(100, 200, 100, 40);
        panel.add(L3);
        
        L3.setForeground(Color.decode("#063970"));
        passwordField = new JPasswordField();
        passwordField.setBounds(250, 200, 150, 40);
        panel.add(passwordField);
        
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(250, 250, 150, 40);
        panel.add(showPassword);
        showPassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPassword.isSelected()) {
                    passwordField.setEchoChar((char) 0);
                } else {
                    passwordField.setEchoChar('*');
                }
            }
        });

        signUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean isEmpty = false;
                if (usernameField.getText().trim().isEmpty()) {
                    usernameField.setBackground(Color.RED);
                    isEmpty = true;
                }
                if (emailField.getText().trim().isEmpty()) {
                    emailField.setBackground(Color.RED);
                    isEmpty = true;
                }
                if (new String(passwordField.getPassword()).trim().isEmpty()) {
                    passwordField.setBackground(Color.RED);
                    isEmpty = true;
                }
                if (isEmpty) {
                    JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter("UserData.txt", true))) {
                        writer.write(usernameField.getText().trim() + "," + emailField.getText().trim() + "," + new String(passwordField.getPassword()).trim());
                        writer.newLine();
                        JOptionPane.showMessageDialog(null, "Sign up successfully.");
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginFrame();
                j.setVisible(false);
            }
        });

        j.add(panel);
        j.add(background);
        j.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    }
}


































/*

package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Signup extends JFrame implements ActionListener {

    JButton back;
    JButton signUp;

    public Signup(){
        JFrame j = new JFrame("Sign up page");
        int frameWidth = 1200;
        int frameHeight = 700;
        j.setSize(frameWidth, frameHeight);
        j.setLayout(null);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setLocationRelativeTo(null);
        ImageIcon backgroundIcon = new ImageIcon("C:/Users/Farnaz Faria/Downloads/Green Illustrative Food Journal Presentation.jpg");
        JLabel background = new JLabel(backgroundIcon);
        background.setBounds(0, 0, frameWidth, frameHeight);
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, frameWidth, frameHeight);
        panel.setOpaque(false);
        panel.setLayout(null);
        back = new JButton("Back");
        back.setBounds(150, 300, 100, 40);
        back.setBackground(Color.decode("#0080FF"));
        back.addActionListener(this);
        panel.add(back);
        signUp = new JButton("Sign up");
        signUp.setBounds(300, 300, 100, 40);
        signUp.setBackground(Color.decode("#0080FF"));
        signUp.addActionListener(this);
        panel.add(signUp);
        JLabel S1 = new JLabel("Sign up");
        S1.setBounds(100, 50, 100, 40);
        panel.add(S1);
        JLabel L2 = new JLabel("User Name: ");
        L2.setBounds(100, 100, 100, 40);
        panel.add(L2);
        JTextField text1 = new JTextField();
        text1.setBounds(250, 100, 150, 40);
        panel.add(text1);
        JLabel L1 = new JLabel("User Email: ");
        L1.setBounds(100, 150, 100, 40);
        panel.add(L1);
        JTextField text2 = new JTextField();
        text2.setBounds(250, 150, 150, 40);
        panel.add(text2);
        JLabel L3 = new JLabel("Password: ");
        L3.setBounds(100, 200, 100, 40);
        panel.add(L3);
        L3.setForeground(Color.decode("#063970"));
        JPasswordField pass1 = new JPasswordField();
        pass1.setBounds(250, 200, 150, 40);
        panel.add(pass1);
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(250, 250, 150, 40);
        panel.add(showPassword);
        showPassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPassword.isSelected()) {
                    pass1.setEchoChar((char) 0);
                } else {
                    pass1.setEchoChar('*');
                }
            }
        });
        signUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text1.setBackground(Color.WHITE);
                text2.setBackground(Color.WHITE);
                pass1.setBackground(Color.WHITE);
                boolean isEmpty = false;
                if (text1.getText().trim().isEmpty()) {
                    text1.setBackground(Color.RED);
                    isEmpty = true;
                }
                if (text2.getText().trim().isEmpty()) {
                    text2.setBackground(Color.RED);
                    isEmpty = true;
                }
                if (new String(pass1.getPassword()).trim().isEmpty()) {
                    pass1.setBackground(Color.RED);
                    isEmpty = true;
                }
                if (isEmpty) {
                    JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Sign up successfully.");
                }
            }
        });
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginFrame();
                j.setVisible(false);
            }
        });
        j.add(panel);
        j.add(background);
        j.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    }
}


*/

















































/*
package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Signup extends JFrame implements ActionListener {

    JButton back;
    JButton signUp;

    public Signup(){
        // Creating a new JFrame
        JFrame j = new JFrame("Sign up page");

        // Set size and basic settings of JFrame
        int frameWidth = 1200;
        int frameHeight = 700;
        j.setSize(frameWidth, frameHeight);
        j.setLayout(null);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setLocationRelativeTo(null);

        // Load background image with the correct path (use escaped backslashes or forward slashes)
        ImageIcon backgroundIcon = new ImageIcon("C:/Users/Farnaz Faria/Downloads/Green Illustrative Food Journal Presentation.jpg");

        /*
        // Check if the image was loaded correctly
        if (backgroundIcon.getImageLoadStatus() == MediaTracker.ERRORED) {
            System.out.println("Error: Background image not loaded.");
            return; // Exit if the image wasn't loaded correctly
        }
        

        // Create JLabel for the background image
        JLabel background = new JLabel(backgroundIcon);
        background.setBounds(0, 0, frameWidth, frameHeight); // Set JLabel size to match the frame size

        // Create a JPanel to hold the components and set it transparent
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, frameWidth, frameHeight);
        panel.setOpaque(false); // Make panel transparent to show the background image
        panel.setLayout(null);

        // Adding components to the transparent panel

        // Creating and setting position for "Back" button
        back = new JButton("Back");
        back.setBounds(150, 300, 100, 40);
        back.setBackground(Color.decode("#0080FF"));
        back.addActionListener(this);
        panel.add(back);

        // Creating and setting position for "Sign up" button
        signUp = new JButton("Sign up");
        signUp.setBounds(300, 300, 100, 40);
        signUp.setBackground(Color.decode("#0080FF"));
        signUp.addActionListener(this);
        panel.add(signUp);

        // Label for "Sign up"
        JLabel S1 = new JLabel("Sign up");
        S1.setBounds(100, 50, 100, 40);
        panel.add(S1);

        // Label for "User Name"
        JLabel L2 = new JLabel("User Name: ");
        L2.setBounds(100, 100, 100, 40);
        panel.add(L2);

        // TextField for User Name
        JTextField text1 = new JTextField();
        text1.setBounds(250, 100, 150, 40);
        panel.add(text1);

        // Label for "User Email"
        JLabel L1 = new JLabel("User Email: ");
        L1.setBounds(100, 150, 100, 40);
        panel.add(L1);

        // TextField for User Email Address
        JTextField text2 = new JTextField();
        text2.setBounds(250, 150, 150, 40);
        panel.add(text2);

        // Label for "Password"
        JLabel L3 = new JLabel("Password: ");
        L3.setBounds(100, 200, 100, 40);
        panel.add(L3);

        // Set the text color of the password label
        L3.setForeground(Color.decode("#063970"));

        // PasswordField for Password
        JPasswordField pass1 = new JPasswordField();
        pass1.setBounds(250, 200, 150, 40);
        panel.add(pass1);

        // Show/Hide Password Checkbox
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(250, 250, 150, 40);
        panel.add(showPassword);

        // Add action listener to the checkbox
        showPassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(e.getSource() == back){
                    new LoginFrame();
                    j.setVisible(false);
                }

                if(e.getSource() == signUp){
                    new LoginFrame();
                    j.setVisible(false);
                }





                if (showPassword.isSelected()) {
                    pass1.setEchoChar((char) 0); // Show password
                } else {
                    pass1.setEchoChar('*'); // Hide password
                }
            }
        });

        // Add action listener for the sign-up button
        signUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Reset all field backgrounds to white
                text1.setBackground(Color.WHITE);
                text2.setBackground(Color.WHITE);
                pass1.setBackground(Color.WHITE);

                // Check if any fields are empty
                boolean isEmpty = false;
                if (text1.getText().trim().isEmpty()) {
                    text1.setBackground(Color.RED); // Mark empty fields in red
                    isEmpty = true;
                }
                if (text2.getText().trim().isEmpty()) {
                    text2.setBackground(Color.RED);
                    isEmpty = true;
                }
                if (new String(pass1.getPassword()).trim().isEmpty()) {
                    pass1.setBackground(Color.RED);
                    isEmpty = true;
                }

                if (isEmpty) {
                    // Show error message if any fields are empty
                    JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Show success message if all fields are filled
                    JOptionPane.showMessageDialog(null, "Sign up successfully.");
                }
            }
        });

        // Add panel to JFrame and set it in front of the background
        j.add(panel);
        // Add the background JLabel as the last element so it appears behind everything
        j.add(background);

        j.setVisible(true);  // Show JFrame after components are added
    }
}

*/
