
package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LoginFrame extends JFrame implements ActionListener {

    JFrame userFrame = new JFrame("Login Frame");

    Container container = userFrame.getContentPane();
    JLabel userLabel = new JLabel("Username");
    JLabel passwordLabel = new JLabel("Password");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JButton signupButton = new JButton("Sign Up");
    JCheckBox showPassword = new JCheckBox("Show Password");
    JLabel titleLabel = new JLabel("Login Page", SwingConstants.CENTER);
    JLabel signupLabel = new JLabel("Don't have an account? Sign up here.", SwingConstants.CENTER);
    JButton adminButton = new JButton("Admin Panel");

    public LoginFrame() {
        adminButton.setBackground(Color.YELLOW);
        adminButton.setBounds(700, 600, 120, 60);
        userFrame.add(adminButton);
        adminButton.addActionListener(this);

        setLayoutManager();
        
        titleLabel.setFont(new Font("Sherif", Font.ITALIC, 50));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(0, 60, 1000, 70);
        
        userLabel.setFont(new Font("Sherif", Font.BOLD, 18));
        Color c1 = Color.decode("#063970");
        userLabel.setForeground(c1);
        passwordLabel.setFont(new Font("Dialog", Font.BOLD, 19));
        Color c2 = Color.decode("#063970");
        passwordLabel.setForeground(c2);
       
        signupLabel.setFont(new Font("Dialog", Font.PLAIN, 16));
        signupLabel.setForeground(Color.BLACK);
        signupLabel.setBounds(250, 450, 500, 30);

        setLocationAndSize();        
        addComponentsToContainer();  
        addActionEvent();            

        container.add(titleLabel);
        container.add(signupLabel);
        container.add(signupButton);

        userFrame.setSize(1000, 1000);                
        userFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        userFrame.setResizable(false);                
        userFrame.setLocationRelativeTo(null);        
        userFrame.setVisible(true);                  
    }

    public void setLayoutManager() {
        container.setLayout(null);
    }

    public void setLocationAndSize() {
        userLabel.setBounds(350, 200, 100, 30);
        passwordLabel.setBounds(350, 270, 100, 30);
        userTextField.setBounds(500, 200, 200, 35);
        passwordField.setBounds(500, 270, 200, 35);
        showPassword.setBounds(450, 310, 150, 30);
        loginButton.setBounds(250, 380, 200, 30);
        resetButton.setBounds(550, 380, 200, 30);
        signupButton.setBounds(250, 490, 500, 30);

        userTextField.setBackground(new Color(236, 210, 181));
        passwordField.setBackground(new Color(236, 210, 181));

        userTextField.setFont(new Font("Ariel", Font.BOLD, 18));
        passwordField.setFont(new Font("Dialog", Font.BOLD, 18));
    }

    public void addComponentsToContainer() {
        container.add(userLabel);
        container.add(passwordLabel);
        container.add(userTextField);
        container.add(passwordField);
        container.add(showPassword);
        container.add(loginButton);
        container.add(resetButton);
        container.add(signupButton);
    }

    public void addActionEvent() {
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);
        showPassword.addActionListener(this);
        signupButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            try {
                String userText = userTextField.getText();
                String pwdText = new String(passwordField.getPassword());
                if (validateLogin(userText, pwdText)) {
                    JOptionPane.showMessageDialog(userFrame, "Login Successful");
                    new Main();
                    userFrame.setVisible(false);
                } else {
                    throw new Exception("Invalid Username or Password");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(userFrame, ex.getMessage());
            }
        }

        if (e.getSource() == resetButton) {
            userTextField.setText("");
            passwordField.setText("");
        }

        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('*');
            }
        }

        if (e.getSource() == adminButton) {
            new Admin();
            userFrame.setVisible(false);
        }

        if (e.getSource() == signupButton) {
            new Signup();
            userFrame.setVisible(false);
        }
    }

    private boolean validateLogin(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader("UserData.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] credentials = line.split(",");
                if (credentials.length == 3 && credentials[0].equals(username) && credentials[2].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}



















































/*

package classes;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
 
public class LoginFrame extends JFrame implements ActionListener {
 
    // Create the main frame for the login window
    JFrame userFrame = new JFrame("Login Frame");
 
    // Define components for the login window
    Container container = userFrame.getContentPane();
    JLabel userLabel = new JLabel("Username");
    JLabel passwordLabel = new JLabel("Password");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JButton signupButton = new JButton("Sign Up"); // New Sign Up button
    JCheckBox showPassword = new JCheckBox("Show Password");
    JLabel titleLabel = new JLabel("Login Page", SwingConstants.CENTER);
    JLabel signupLabel = new JLabel("Don't have an account? Sign up here.", SwingConstants.CENTER); // Sign Up message
 
    JButton adminButton = new JButton("Admin Panel");

    // Constructor for the login frame
    public LoginFrame() {


        adminButton.setBackground(Color.YELLOW);
        adminButton.setBounds(700, 600, 120, 60);
        
        userFrame.add(adminButton);
        adminButton.addActionListener(this);




        setLayoutManager();
 
        // Title Label configuration
        titleLabel.setFont(new Font("Sherif", Font.ITALIC, 50));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(0, 60, 1000, 70);
 
        // User and password label configuration
        userLabel.setFont(new Font("Sherif", Font.BOLD, 18));
        Color c1 = Color.decode("#063970");
        userLabel.setForeground(c1);
        passwordLabel.setFont(new Font("Dialog", Font.BOLD, 19));
        Color c2 = Color.decode("#063970");
        passwordLabel.setForeground(c2);
       
        // Sign Up message configuration
        signupLabel.setFont(new Font("Dialog", Font.PLAIN, 16));
        signupLabel.setForeground(Color.BLACK);
        signupLabel.setBounds(250, 450, 500, 30); // Adjust position
 
        setLocationAndSize();        
        addComponentsToContainer();  
        addActionEvent();            
 
        // Add the title label and signup message to the container
        container.add(titleLabel);
        container.add(signupLabel);
        container.add(signupButton); // Add Sign Up button to the container
 
        // Set frame properties for userFrame
        userFrame.setSize(1000, 1000);                
        userFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        userFrame.setResizable(false);                
        userFrame.setLocationRelativeTo(null);        
        userFrame.setVisible(true);                  
    }
 
    public void setLayoutManager() {
        container.setLayout(null);
    }
 
    public void setLocationAndSize() {
        userLabel.setBounds(350, 200, 100, 30);
        passwordLabel.setBounds(350, 270, 100, 30);
        userTextField.setBounds(500, 200, 200, 35);
        passwordField.setBounds(500, 270, 200, 35);
        showPassword.setBounds(450, 310, 150, 30);
        loginButton.setBounds(250, 380, 200, 30);
        resetButton.setBounds(550, 380, 200, 30);
        signupButton.setBounds(250, 490, 500, 30); // Position for the Sign Up button
 
        // Set background color for the text fields
        userTextField.setBackground(new Color(236, 210, 181));
        passwordField.setBackground(new Color(236, 210, 181));
 
        // Set font for text fields
        userTextField.setFont(new Font("Ariel", Font.BOLD, 18));
        passwordField.setFont(new Font("Dialog", Font.BOLD, 18));
    }
 
    public void addComponentsToContainer() {
        container.add(userLabel);
        container.add(passwordLabel);
        container.add(userTextField);
        container.add(passwordField);
        container.add(showPassword);
        container.add(loginButton);
        container.add(resetButton);
        container.add(signupButton); // Add Sign Up button to the container
    }
 
    public void addActionEvent() {
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);
        showPassword.addActionListener(this);
        signupButton.addActionListener(this); // Add action listener for Sign Up button
    }
 

    public void actionPerformed(ActionEvent e) {

    if (e.getSource() == loginButton) {
        try {
            String userText = userTextField.getText();
            String pwdText = new String(passwordField.getPassword());

            if (userText.equalsIgnoreCase("user") && pwdText.equals("user")) {
                JOptionPane.showMessageDialog(userFrame, "Login Successful");
                new Main();
                userFrame.setVisible(false);
            } else {
                throw new Exception("Invalid Username or Password");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(userFrame, ex.getMessage());
        }
    }

    if (e.getSource() == resetButton) {
        userTextField.setText("");
        passwordField.setText("");
    }

    if (e.getSource() == showPassword) {
        if (showPassword.isSelected()) {
            passwordField.setEchoChar((char) 0);
        } else {
            passwordField.setEchoChar('*');
        }
    }

    if (e.getSource() == adminButton) {
        new Admin();
        userFrame.setVisible(false);
    }

    if (e.getSource() == signupButton) {
        new Signup();
        userFrame.setVisible(false);
    }
}

*/
 
 
 
 
 
 
 
 
 
 
    /*
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == loginButton){
            new Main();
            userFrame.setVisible(false);
        }

        if(e.getSource() == adminButton){
            new Admin();
            userFrame.setVisible(false);
        }

        if(e.getSource() == signupButton){

            new Signup();
            userFrame.setVisible(false);

        }





        if (e.getSource() == loginButton) {
            String userText = userTextField.getText();
            String pwdText = new String(passwordField.getPassword());
 
            if (userText.equalsIgnoreCase("Tasfia") && pwdText.equals("1234")) {
                JOptionPane.showMessageDialog(userFrame, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(userFrame, "Invalid Username or Password");
            }
        }
 
        if (e.getSource() == resetButton) {
            userTextField.setText("");
            passwordField.setText("");
        }
 
        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0); // Show password
            } else {
                passwordField.setEchoChar('*'); // Hide password
            }
        }
 
        
    }
    
}

*/







































/*

package classes;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
 
public class LoginFrame extends JFrame implements ActionListener {
 
    // Create the main frame for the login window
    JFrame userFrame = new JFrame("Login Frame");
 
    // Define components for the login window
    Container container = userFrame.getContentPane(); // Use userFrame instead of this
    JLabel userLabel = new JLabel("Username");
    JLabel passwordLabel = new JLabel("Password");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JCheckBox showPassword = new JCheckBox("Show Password");
    JLabel titleLabel = new JLabel("Login Page", SwingConstants.CENTER); // Title Label

    JButton adminButton = new JButton("Admin Panel");
    

    //JButton adminButton;
 
    // Constructor for the login frame
    public LoginFrame() {


        
        
        adminButton.setBackground(Color.YELLOW);
        adminButton.setBounds(700, 600, 120, 60);
        
        userFrame.add(adminButton);
        adminButton.addActionListener(this);




        // Set the layout manager
        setLayoutManager();
 
        // Title Label configuration
        titleLabel.setFont(new Font("Sherif", Font.ITALIC, 50)); // Set font to italic
        titleLabel.setForeground(Color.BLACK); // Set text color to black
        titleLabel.setBounds(0, 60, 1000, 70); // Center the title
 
        // User and password label configuration
        userLabel.setFont(new Font("Sherif", Font.BOLD, 18)); // Set font for user label
        Color c1 = Color.decode("#063970");
        userLabel.setForeground(c1);
        passwordLabel.setFont(new Font("Dialog", Font.BOLD, 19)); // Set font for password label
        Color c2 = Color.decode("#063970");
        passwordLabel.setForeground(c2);
 
        setLocationAndSize();        // Position the components
        addComponentsToContainer();  // Add the components to the container
        addActionEvent();            // Set up the action listeners
 
        // Add the title label to the container
        container.add(titleLabel);
 
        // Set frame properties for userFrame
        userFrame.setSize(1000, 1000);                // Set the size of the frame
        userFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Set close operation
        userFrame.setResizable(false);                // Disable resizing
        userFrame.setLocationRelativeTo(null);        // Center the frame
        userFrame.setVisible(true);                   // Make the frame visible


                

    }
 
    public void setLayoutManager() {
        container.setLayout(null); // Use null layout for absolute positioning
    }
 
    public void setLocationAndSize() {
        userLabel.setBounds(350, 200, 100, 30);
        passwordLabel.setBounds(350, 270, 100, 30);
        userTextField.setBounds(500, 200, 200, 35);
        passwordField.setBounds(500, 270, 200, 35);
        showPassword.setBounds(450, 310, 150, 30);
        loginButton.setBounds(250, 380, 200, 30);
        resetButton.setBounds(550, 380, 200, 30);

        

 
        // Set background color for the text fields
        userTextField.setBackground(new Color(236, 210, 181));
        passwordField.setBackground(new Color(236, 210, 181));
 
        // Set font for text fields
        userTextField.setFont(new Font("Ariel", Font.BOLD, 18));
        passwordField.setFont(new Font("Dialog", Font.BOLD, 18));
    }
 
    public void addComponentsToContainer() {
        container.add(userLabel);
        container.add(passwordLabel);
        container.add(userTextField);
        container.add(passwordField);
        container.add(showPassword);
        container.add(loginButton);
        container.add(resetButton);
    }
 
    public void addActionEvent() {
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);
        showPassword.addActionListener(this);
    }
 
    public void actionPerformed(ActionEvent e) {


        if(e.getSource() == loginButton){
            new Main();
            userFrame.setVisible(false);
        }

        if(e.getSource() == adminButton){
            new Admin();
            userFrame.setVisible(false);
        }

       



        if (e.getSource() == loginButton) {
            String userText = userTextField.getText();
            String pwdText = new String(passwordField.getPassword());
 
            if (userText.equalsIgnoreCase("Tasfia") && pwdText.equals("1234")) {
                JOptionPane.showMessageDialog(userFrame, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(userFrame, "Invalid Username or Password");
            }
        }
 
        if (e.getSource() == resetButton) {
            userTextField.setText("");
            passwordField.setText("");
        }
 
        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0); // Show password
            } else {
                passwordField.setEchoChar('*'); // Hide password
            }
        }
    }
 
    public static void main(String[] args) {
        new LoginFrame();
    }
}


*/






































/*
package classes;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LoginFrame extends JFrame implements ActionListener {

    // Setting the frame width and height
    int frameWidth = 1000;
    int frameHeight = 1000;

    Container container = getContentPane();
    JLabel userLabel = new JLabel("Username");
    JLabel passwordLabel = new JLabel("Password");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JCheckBox showPassword = new JCheckBox("Show Password");
    JLabel titleLabel = new JLabel("Login Page", SwingConstants.CENTER); // Title Label

    JButton adminButton;

    // Constructor for the login frame
    public LoginFrame() {

        JButton adminButton;
        adminButton = new JButton("Admin Panel");
        adminButton.setBackground(Color.YELLOW);
        adminButton.setBounds(900, 600, 300, 300);



        // Set the layout manager
        setLayoutManager();

        // Title Label configuration
        titleLabel.setFont(new Font("Sherif", Font.ITALIC, 50)); // Set font to bold Comic Sans
        titleLabel.setForeground(Color.BLACK); // Set text color to black
        titleLabel.setBounds(0, 60, frameWidth, 70); // Center position

        // User and password label configuration
        userLabel.setFont(new Font("Sherif", Font.BOLD, 18)); // Set font to Comic Sans
        Color c1 = Color.decode("#063970");
        userLabel.setForeground(c1);
        passwordLabel.setFont(new Font("Dialog", Font.BOLD, 19)); // Set font to Comic Sans
        Color c2 = Color.decode("#063970");
        passwordLabel.setForeground(c2);

        setLocationAndSize();
        addComponentsToContainer();
        addActionEvent();

        // Add the title label to the container
        container.add(titleLabel);

        // Set frame properties
        setTitle("Login Form");
        setSize(frameWidth, frameHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); // Center the frame on the screen
        setVisible(true); // Make the frame visible
    }

    public void setLayoutManager() {
        container.setLayout(null); // Use null layout for absolute positioning
    }

    public void setLocationAndSize() {
        userLabel.setBounds(350, 200, 100, 30);
        passwordLabel.setBounds(350, 270, 100, 30);
        userTextField.setBounds(500, 200, 200, 35);
        passwordField.setBounds(500, 270, 200, 35);
        showPassword.setBounds(450, 310, 150, 30);
        loginButton.setBounds(250, 380, 200, 30);
        resetButton.setBounds(550, 380, 200, 30);

        // Set background color for the text fields
                  userTextField.setBackground(new Color(236, 210, 181)); // Light blue background for the username field
             passwordField.setBackground(new Color(236, 210, 181)); // Light blue background for the password field

        // Set font for text fields
        userTextField.setFont(new Font("Ariel", Font.BOLD, 18));
        passwordField.setFont(new Font("Dialog", Font.BOLD, 18));
    }

    public void addComponentsToContainer() {
        container.add(userLabel);
        container.add(passwordLabel);
        container.add(userTextField);
        container.add(passwordField);
        container.add(showPassword);
        container.add(loginButton);
        container.add(resetButton);
    }

    public void addActionEvent() {
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);
        showPassword.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == loginButton){
            new Main();
            //LoginFrame.setVisible(false);
        }


        if (e.getSource() == loginButton) {
            String userText = userTextField.getText();
            String pwdText = new String(passwordField.getPassword());

            if (userText.equalsIgnoreCase("Tasfia") && pwdText.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }
        }

        if (e.getSource() == resetButton) {
            userTextField.setText("");
            passwordField.setText("");
        }

        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0); // Show password
            } else {
                passwordField.setEchoChar('*'); // Hide password
            }
        }
    }
}

*/