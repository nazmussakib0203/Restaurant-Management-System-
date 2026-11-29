

package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Order {

    private static final String PAYMENT_BACKGROUND_IMAGE_PATH = "C:\\Users\\tasfi\\OneDrive\\Pictures\\Screenshots\\Screenshot 2024-09-28 033721.jpg";
    private static final String PAYMENT_METHOD_CASH = "Cash";
    private static final String PAYMENT_METHOD_BKASH = "Bkash";
    private static final Color LABEL_COLOR = Color.BLACK;
    private static final Color BUTTON_COLOR = Color.ORANGE;
    private static final Color FIELD_TEXT_COLOR = Color.BLACK;
    private static final Color FIELD_BACKGROUND_COLOR = Color.WHITE;

    public Order() {
        createPaymentPage();
    }

    public void createPaymentPage() {
        JFrame frame = new JFrame("Payment System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        frame.setLayout(null);

        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon backgroundImage = new ImageIcon(PAYMENT_BACKGROUND_IMAGE_PATH);
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setBounds(0, 0, 800, 700);
        backgroundPanel.setLayout(null);

        JLabel paymentMethodLabel = new JLabel("Payment Method");
        paymentMethodLabel.setBounds(200, 30, 200, 30);
        paymentMethodLabel.setFont(new Font("Dialog", Font.ITALIC, 20));
        paymentMethodLabel.setForeground(LABEL_COLOR);
        backgroundPanel.add(paymentMethodLabel);

        JRadioButton cashOption = new JRadioButton(PAYMENT_METHOD_CASH);
        JRadioButton bkashOption = new JRadioButton(PAYMENT_METHOD_BKASH);

        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cashOption);
        paymentGroup.add(bkashOption);

        cashOption.setBounds(200, 80, 100, 30);
        bkashOption.setBounds(300, 80, 100, 30);
        backgroundPanel.add(cashOption);
        backgroundPanel.add(bkashOption);

        JPanel bkashPanel = new JPanel();
        bkashPanel.setBounds(100, 130, 400, 200);
        bkashPanel.setLayout(null);
        bkashPanel.setVisible(false);
        bkashPanel.setOpaque(false);

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(10, 20, 120, 25);
        phoneLabel.setForeground(LABEL_COLOR);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(140, 20, 200, 30);
        phoneField.setBackground(FIELD_BACKGROUND_COLOR);
        phoneField.setForeground(FIELD_TEXT_COLOR);

        JLabel pinLabel = new JLabel("Bkash Pin:");
        pinLabel.setBounds(10, 70, 120, 25);
        pinLabel.setForeground(LABEL_COLOR);
        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(140, 70, 200, 30);
        pinField.setBackground(FIELD_BACKGROUND_COLOR);
        pinField.setForeground(FIELD_TEXT_COLOR);
        pinField.setEchoChar('*');

        JCheckBox showPinCheckbox = new JCheckBox("Show Pin");
        showPinCheckbox.setBounds(370, 70, 100, 30);
        showPinCheckbox.setOpaque(false);

        JLabel amountLabel = new JLabel("Amount :");
        amountLabel.setBounds(10, 120, 120, 25);
        amountLabel.setForeground(LABEL_COLOR);
        JTextField amountField = new JTextField();
        amountField.setBounds(140, 120, 200, 30);
        amountField.setBackground(FIELD_BACKGROUND_COLOR);
        amountField.setForeground(FIELD_TEXT_COLOR);

        bkashPanel.add(phoneLabel);
        bkashPanel.add(phoneField);
        bkashPanel.add(pinLabel);
        bkashPanel.add(pinField);
        bkashPanel.add(showPinCheckbox);
        bkashPanel.add(amountLabel);
        bkashPanel.add(amountField);

        backgroundPanel.add(bkashPanel);

        JLabel thankYouLabel = new JLabel("Thank you for your payment!", SwingConstants.CENTER);
        thankYouLabel.setBounds(150, 150, 300, 30);
        thankYouLabel.setFont(new Font("Arial", Font.BOLD, 18));
        thankYouLabel.setForeground(LABEL_COLOR);
        thankYouLabel.setVisible(false);
        backgroundPanel.add(thankYouLabel);

        JButton payButton = new JButton("Pay");
        payButton.setBounds(250, 400, 170, 40);
        payButton.setBackground(Color.GREEN);
        backgroundPanel.add(payButton);

        cashOption.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bkashPanel.setVisible(false);
                thankYouLabel.setVisible(true);
            }
        });

        bkashOption.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bkashPanel.setVisible(true);
                thankYouLabel.setVisible(false);
            }
        });

        payButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (cashOption.isSelected()) {
                    JOptionPane.showMessageDialog(frame, "Your food is on the way. Thank you for ordering.");
                    frame.dispose();
                    new Main();
                } else if (bkashOption.isSelected()) {
                    String phoneNumber = phoneField.getText();
                    String pinCode = new String(pinField.getPassword());
                    String amount = amountField.getText();

                    if (phoneNumber.isEmpty() || pinCode.isEmpty() || amount.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "Please fill out all Bkash payment details.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Bkash payment successful. Thank you.");
                        frame.dispose();
                        new Main();
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a payment method.");
                }
            }
        });

        showPinCheckbox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPinCheckbox.isSelected()) {
                    pinField.setEchoChar((char) 0);
                } else {
                    pinField.setEchoChar('*');
                }
            }
        });

        frame.add(backgroundPanel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Order();
    }
}




























































/*
package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
 
public class Order {
 
    // Paths for the background images
    private static final String PAYMENT_BACKGROUND_IMAGE_PATH = "C:\\Users\\tasfi\\OneDrive\\Pictures\\Screenshots\\Screenshot 2024-09-28 033721.jpg";
 
    // Payment Methods
    private static final String PAYMENT_METHOD_CASH = "Cash";
    private static final String PAYMENT_METHOD_BKASH = "Bkash";
 
    // Colors
    private static final Color LABEL_COLOR = Color.BLACK;
    private static final Color BUTTON_COLOR = Color.ORANGE;
    private static final Color FIELD_TEXT_COLOR = Color.BLACK;
    private static final Color FIELD_BACKGROUND_COLOR = Color.WHITE;
 
    // Constructor
    public Order() {
        createPaymentPage();
    }
 
    public void createPaymentPage() {
        // Create the frame
        JFrame frame = new JFrame("Payment System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        frame.setLayout(null);
 
        // Background Image Panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon backgroundImage = new ImageIcon(PAYMENT_BACKGROUND_IMAGE_PATH);
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setBounds(0, 0, 800, 700);
        backgroundPanel.setLayout(null); // for custom layout
 
        // "Payment Method" Label
        JLabel paymentMethodLabel = new JLabel("Payment Method");
        paymentMethodLabel.setBounds(200, 30, 200, 30);
        paymentMethodLabel.setFont(new Font("Dialog", Font.ITALIC, 20));
        paymentMethodLabel.setForeground(LABEL_COLOR);
        backgroundPanel.add(paymentMethodLabel);
 
        // Radio buttons for payment methods
        JRadioButton cashOption = new JRadioButton(PAYMENT_METHOD_CASH);
        JRadioButton bkashOption = new JRadioButton(PAYMENT_METHOD_BKASH);
 
        // Group radio buttons so only one can be selected
        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cashOption);
        paymentGroup.add(bkashOption);
 
        // Position the radio buttons
        cashOption.setBounds(200, 80, 100, 30);
        bkashOption.setBounds(300, 80, 100, 30);
        backgroundPanel.add(cashOption);
        backgroundPanel.add(bkashOption);
 
        // Panel for the Bkash payment form
        JPanel bkashPanel = new JPanel();
        bkashPanel.setBounds(100, 130, 400, 200);
        bkashPanel.setLayout(null);
        bkashPanel.setVisible(false); // Initially invisible
        bkashPanel.setOpaque(false); // To blend with background
 
        // Bkash phone number label and field
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(10, 20, 120, 25);
        phoneLabel.setForeground(LABEL_COLOR);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(140, 20, 200, 30);
        phoneField.setBackground(FIELD_BACKGROUND_COLOR);
        phoneField.setForeground(FIELD_TEXT_COLOR);
 
        // Bkash Pin code label and field (password field)
        JLabel pinLabel = new JLabel("Bkash Pin:");
        pinLabel.setBounds(10, 70, 120, 25);
        pinLabel.setForeground(LABEL_COLOR);
        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(140, 70, 200, 30);
        pinField.setBackground(FIELD_BACKGROUND_COLOR);
        pinField.setForeground(FIELD_TEXT_COLOR);
        pinField.setEchoChar('*'); // Hide pin by default
 
        // Show pin checkbox
        JCheckBox showPinCheckbox = new JCheckBox("Show Pin");
        showPinCheckbox.setBounds(370, 70, 100, 30);
        showPinCheckbox.setOpaque(false); // Transparent checkbox background
 
        // Bkash amount label and field
        JLabel amountLabel = new JLabel("Amount :");
        amountLabel.setBounds(10, 120, 120, 25);
        amountLabel.setForeground(LABEL_COLOR);
        JTextField amountField = new JTextField();
        amountField.setBounds(140, 120, 200, 30);
        amountField.setBackground(FIELD_BACKGROUND_COLOR);
        amountField.setForeground(FIELD_TEXT_COLOR);
 
        // Add components to the Bkash panel
        bkashPanel.add(phoneLabel);
        bkashPanel.add(phoneField);
        bkashPanel.add(pinLabel);
        bkashPanel.add(pinField);
        bkashPanel.add(showPinCheckbox);
        bkashPanel.add(amountLabel);
        bkashPanel.add(amountField);
 
        // Add the Bkash panel to the background panel
        backgroundPanel.add(bkashPanel);
 
        // Cash payment thank you label (visible only when cash is selected)
        JLabel thankYouLabel = new JLabel("Thank you for your payment!", SwingConstants.CENTER);
        thankYouLabel.setBounds(150, 150, 300, 30);
        thankYouLabel.setFont(new Font("Arial", Font.BOLD, 18));
        thankYouLabel.setForeground(LABEL_COLOR);
        thankYouLabel.setVisible(false);
        backgroundPanel.add(thankYouLabel);
 
        // Pay button
        JButton payButton = new JButton("Pay");
        payButton.setBounds(250, 400, 170, 40);
        payButton.setBackground(Color.GREEN);
        backgroundPanel.add(payButton);
 
        // Add action listeners to radio buttons
        cashOption.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bkashPanel.setVisible(false);
                thankYouLabel.setVisible(true);
            }
        });
 
        bkashOption.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bkashPanel.setVisible(true);
                thankYouLabel.setVisible(false);
            }
        });
 
        // Add action listener to the "Pay" button
        payButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (cashOption.isSelected()) {
                    JOptionPane.showMessageDialog(frame, "Your food is on the way. Thank you for ordering.");
                    // code
                    new Main();

                } else if (bkashOption.isSelected()) {
                    String phoneNumber = phoneField.getText();
                    String pinCode = new String(pinField.getPassword());
                    String amount = amountField.getText();
 
                    if (phoneNumber.isEmpty() || pinCode.isEmpty() || amount.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "Please fill out all Bkash payment details.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Bkash payment successful. Thank you.");
                        // code
                    }
                    new Main();
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a payment method.");
                }
            }
        });
 
        // Add action listener for "Show Pin" checkbox
        showPinCheckbox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPinCheckbox.isSelected()) {
                    pinField.setEchoChar((char) 0); // Show pin
                } else {
                    pinField.setEchoChar('*'); // Hide pin
                }
            }
        });
 
        // Add the background panel to the frame
        frame.add(backgroundPanel);
 
        // Display the frame
        frame.setVisible(true);
    }
 
    public static void main(String[] args) {
        // Instantiate the PaymentFrame class to run the application
        new Order();
    }
}

*/









































/*
package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Order {

    public Order(){
        createMainPage();
        //this.setVisible(true);
    }

    // Paths for the background images
   
    private static final String WELCOME_BACKGROUND_IMAGE_PATH = "C:\\Users\\tasfi\\OneDrive\\Pictures\\Screenshots\\Screenshot 2024-09-28 022334.png"; // Welcome page image path

    // Payment Methods
    private static final String PAYMENT_METHOD_CASH = "Cash";
    private static final String PAYMENT_METHOD_BKASH = "Bkash";

    // Colors
    private static final Color LABEL_COLOR = Color.BLACK;
    private static final Color BUTTON_COLOR = Color.orange;
    private static final Color FIELD_TEXT_COLOR = Color.BLACK;
    private static final Color FIELD_BACKGROUND_COLOR = Color.WHITE;

    public static void createPaymentPage() {
        // Create the frame
        JFrame frame = new JFrame("Payment System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        frame.setLayout(null);

        // Background Image Panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon backgroundImage = new ImageIcon("C:\\Users\\tasfi\\OneDrive\\Pictures\\Screenshots\\Screenshot 2024-09-28 033721.jpg");
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setBounds(0, 0, 600, 500);
        backgroundPanel.setLayout(null); // for custom layout

        // "Payment Method" Label
        JLabel paymentMethodLabel = new JLabel("Payment Method");
        paymentMethodLabel.setBounds(200, 30, 200, 30);
        paymentMethodLabel.setFont(new Font("Dialog", Font.ITALIC, 20));
        paymentMethodLabel.setForeground(LABEL_COLOR);
        backgroundPanel.add(paymentMethodLabel);

        // Radio buttons for payment methods
        JRadioButton cashOption = new JRadioButton(PAYMENT_METHOD_CASH);
        JRadioButton bkashOption = new JRadioButton(PAYMENT_METHOD_BKASH);

        // Group radio buttons so only one can be selected
        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cashOption);
        paymentGroup.add(bkashOption);

        // Position the radio buttons
        cashOption.setBounds(200, 80, 100, 30);
        bkashOption.setBounds(300, 80, 100, 30);
        backgroundPanel.add(cashOption);
        backgroundPanel.add(bkashOption);

        // Panel for the Bkash payment form
        JPanel bkashPanel = new JPanel();
        bkashPanel.setBounds(100, 130, 400, 200);
        bkashPanel.setLayout(null);
        bkashPanel.setVisible(false); // Initially invisible
        bkashPanel.setOpaque(false); // To blend with background

        // Bkash phone number label and field
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(10, 20, 120, 25);
        phoneLabel.setForeground(LABEL_COLOR);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(140, 20, 200, 30);
        phoneField.setBackground(FIELD_BACKGROUND_COLOR);
        phoneField.setForeground(FIELD_TEXT_COLOR);

        // Bkash Pin code label and field (password field)
        JLabel pinLabel = new JLabel("Bkash Pin:");
        pinLabel.setBounds(10, 70, 120, 25);
        pinLabel.setForeground(LABEL_COLOR);
        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(140, 70, 200, 30);
        pinField.setBackground(FIELD_BACKGROUND_COLOR);
        pinField.setForeground(FIELD_TEXT_COLOR);
        pinField.setEchoChar('*'); // Hide pin by default

        // Show pin checkbox
        JCheckBox showPinCheckbox = new JCheckBox("Show Pin");
        showPinCheckbox.setBounds(370, 70, 100, 30);
        showPinCheckbox.setOpaque(false); // Transparent checkbox background

        // Bkash amount label and field
        JLabel amountLabel = new JLabel("Amount :");
        amountLabel.setBounds(10, 120, 120, 25);
        amountLabel.setForeground(LABEL_COLOR);
        JTextField amountField = new JTextField();
        amountField.setBounds(140, 120, 200, 30);
        amountField.setBackground(FIELD_BACKGROUND_COLOR);
        amountField.setForeground(FIELD_TEXT_COLOR);

        // Add components to the Bkash panel
        bkashPanel.add(phoneLabel);
        bkashPanel.add(phoneField);
        bkashPanel.add(pinLabel);
        bkashPanel.add(pinField);
        bkashPanel.add(showPinCheckbox);
        bkashPanel.add(amountLabel);
        bkashPanel.add(amountField);

        // Add the Bkash panel to the background panel
        backgroundPanel.add(bkashPanel);

        // Cash payment thank you label (visible only when cash is selected)
        JLabel thankYouLabel = new JLabel("Thank you for your payment!", SwingConstants.CENTER);
        thankYouLabel.setBounds(150, 150, 300, 30);
        thankYouLabel.setFont(new Font("Arial", Font.BOLD, 18));
        thankYouLabel.setForeground(LABEL_COLOR);
        thankYouLabel.setVisible(false);
        backgroundPanel.add(thankYouLabel);

        // Pay button
        JButton payButton = new JButton("Pay");
        payButton.setBounds(250, 400, 170, 40);
        payButton.setBackground(Color.GREEN);
        backgroundPanel.add(payButton);

        // Add action listeners to radio buttons
        cashOption.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bkashPanel.setVisible(false);
                thankYouLabel.setVisible(true);
            }
        });

        bkashOption.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bkashPanel.setVisible(true);
                thankYouLabel.setVisible(false);
            }
        });

        // Add action listener to the "Pay" button
        payButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (cashOption.isSelected()) {
                    JOptionPane.showMessageDialog(frame, "Your food is on the way thank you for ordering.");
                    createMainPage(); // Navigate to main page after cash payment
                } else if (bkashOption.isSelected()) {
                    String phoneNumber = phoneField.getText();
                    String pinCode = new String(pinField.getPassword());
                    String amount = amountField.getText();

                    if (phoneNumber.isEmpty() || pinCode.isEmpty() || amount.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "Please fill out all Bkash payment details.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Bkash payment successful. Thank you ");
                        createMainPage(); // Navigate to main page after successful payment
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a payment method.");
                }
            }
        });

        // Add action listener for "Show Pin" checkbox
        showPinCheckbox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPinCheckbox.isSelected()) {
                    pinField.setEchoChar((char) 0); // Show pin
                } else {
                    pinField.setEchoChar('*'); // Hide pin
                }
            }
        });

        // Add the background panel to the frame
        frame.add(backgroundPanel);

        // Display the frame
        frame.setVisible(true);
    }

    public static void createMainPage() {
        // Create the frame for the welcome page
        JFrame welcomeFrame = new JFrame("Resturent Management System");
        welcomeFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        welcomeFrame.setSize(1200, 900);
        welcomeFrame.setLayout(null);

        // Background Image Panel
        JPanel welcomePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon welcomeBackgroundImage = new ImageIcon(WELCOME_BACKGROUND_IMAGE_PATH);
                g.drawImage(welcomeBackgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        welcomePanel.setBounds(0, 0, 1200, 900);
        welcomePanel.setLayout(null);

        // Welcome message
        JLabel welcomeLabel = new JLabel(".");
        welcomeLabel.setBounds(150, 30, 300, 250);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.WHITE);
        welcomePanel.add(welcomeLabel);

        // Start Button
        JButton startButton = new JButton("Start");
        startButton.setBounds(180, 745, 250, 70);
        startButton.setBackground(Color.CYAN);
        welcomePanel.add(startButton);

        // Exit Button
        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(700, 745, 250, 70);
        exitButton.setBackground(Color.PINK);
        welcomePanel.add(exitButton);

        // Action listener for Start button
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                welcomeFrame.dispose(); // Close welcome frame
                createPaymentPage(); // Open payment page
            }
        });

        // Action listener for Exit button
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Exit application
            }
        });

        // Add the welcome panel to the frame
        welcomeFrame.add(welcomePanel);

        // Display the welcome frame
        welcomeFrame.setVisible(true);
    }

    /*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createMainPage(); // Start with welcome page
            }
        });
    }
    
}

*/
