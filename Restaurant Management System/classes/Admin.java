
package classes;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Admin implements ActionListener {

    JFrame j;
    JButton addAdmin;
    JButton addUser;
    JButton back;

    public Admin() {
        // Creating a new JFrame
        j = new JFrame("Admin page");

        // Set size and basic settings of JFrame
        int frameWidth = 1200;//788
        int frameHeight = 700;//434
        j.setSize(frameWidth, frameHeight);
        j.setLayout(null);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setLocationRelativeTo(null);

        // Load background image
        ImageIcon backgroundIcon = new ImageIcon("images/adminBG.png"); // Replace with your image path

        // Scale the image to fit the frame size without distortion
        Image image = backgroundIcon.getImage();
        Image scaledImage = image.getScaledInstance(frameWidth, frameHeight, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        // Set the scaled image as a JLabel background
        JLabel backgroundLabel = new JLabel(scaledIcon);
        backgroundLabel.setBounds(0, 0, frameWidth, frameHeight);
        backgroundLabel.setLayout(null);  // Set layout to null to allow positioning of buttons

        // Create and set "Back" button
        back = new JButton("Back");
        back.setBounds(280, 500, 100, 40);
        backgroundLabel.add(back); // Add button to backgroundLabel (which is the content pane)
        back.addActionListener(this);


        // Create and set "Add User" button
        addUser = new JButton("Add User");
        
        addUser.setBounds(150, 310, 100, 40);
        backgroundLabel.add(addUser); // Add button to backgroundLabel (which is the content pane)
        addUser.addActionListener(this);

        // Create and set "Add Admin" button
        addAdmin = new JButton("Add Admin");
        
        addAdmin.setBounds(150, 500, 100, 40);
        backgroundLabel.add(addAdmin); // Add button to backgroundLabel (which is the content pane)
        addAdmin.addActionListener(this);

        /*

        // Load the image for the "Add user" button
        ImageIcon addUserIcon = new ImageIcon("images/admin.png"); // Replace with your image path
        Image addUserImage = addUserIcon.getImage();
        Image scaledAddUserImage = addUserImage.getScaledInstance(100, 100, Image.SCALE_SMOOTH); // Scale image to fit the button
        ImageIcon scaledAddUserIcon = new ImageIcon(scaledAddUserImage);

        // Create and set "Add User" button with image
        JButton addUser = new JButton(scaledAddUserIcon); // Set the image as the button icon
        addUser.setBounds(150, 330, 100, 100);
        addUser.setContentAreaFilled(false); // Remove background fill to just show the image
        addUser.setBorderPainted(false); // Remove border
        backgroundLabel.add(addUser);

        // Load the image for the "Add Admin" button
        ImageIcon addAdminIcon = new ImageIcon("images/user.png"); // Replace with your image path
        Image addAdminImage = addAdminIcon.getImage();
        Image scaledAddAdminImage = addAdminImage.getScaledInstance(100, 100, Image.SCALE_SMOOTH); // Scale image to fit the button
        ImageIcon scaledAddAdminIcon = new ImageIcon(scaledAddAdminImage);

        // Create and set "Add Admin" button with image
        JButton addAdmin = new JButton(scaledAddAdminIcon); // Set the image as the button icon
        addAdmin.setBounds(150, 500, 100, 100);
        addAdmin.setContentAreaFilled(false); // Remove background fill to just show the image
        addAdmin.setBorderPainted(false); // Remove border
        backgroundLabel.add(addAdmin);

        */

        // Label for "Add Admin"
        JLabel A1 = new JLabel("Add Admin");
        A1.setBounds(150, 450, 100, 40);
        A1.setFont(new Font("Arial", Font.BOLD, 18));  // Set font to Arial, bold, size 18
        A1.setForeground(Color.WHITE);  // Set text color to yellow
        backgroundLabel.add(A1);  // Add label to backgroundLabel

        // Label for "Add User"
        JLabel U2 = new JLabel("Add User");
        U2.setBounds(150, 270, 100, 40);
        U2.setFont(new Font("Arial", Font.BOLD, 18));  // Set font to Arial, italic, size 18
        U2.setForeground(Color.WHITE);  // Set text color to cyan
        backgroundLabel.add(U2);  // Add label to backgroundLabel

        // Set background label as the content pane
        j.setContentPane(backgroundLabel);
        j.setVisible(true);




    }

    
    public void actionPerformed(ActionEvent e){

            
            if(e.getSource() == addAdmin){
                new AddAdmin();
                j.setVisible(false);
            }

            if(e.getSource()== addUser){
                new AddUser();
                j.setVisible(false);
            }

            if(e.getSource() == back){
                new LoginFrame();
                j.setVisible(false);
                
            }
            


        } 
}

/*

public class Admin {
    public static void main(String[] args) {
        // Creating an instance of the Frame3 class
        new Frame3();
    }
}

*/
