

package classes;




import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main implements MouseListener, ActionListener{

    // Declare cart panels as instance variables
    
    JPanel burgerPanel, pizzaPanel, sandwichPanel, shawarmaPanel, pastaPanel, drinksPanel;
    JFrame j;

    JLabel burgersDescription, pizzasDescription, sandwichsDescription, shawarmasDescription, pastasDescription, drinkssDescription;

    JFrame burgerDp, pizzaDp, sandwichDp, shawarmaDp, pastaDp, drinksDp;

    JButton viewCart;


    // Constructor
    public Main(){

        


        // Creating the main frame
        j = new JFrame("Welcome");
        j.setSize(1400,900);
        j.setLayout(null);
        // setting the frame to close properly and show
        j.setVisible(true);
        j.setBackground(Color.BLACK);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //j.setResizable(false);

                    
        ImageIcon gifIcon = new ImageIcon("images/BG.jpg");  

        
        Image bgImage = gifIcon.getImage().getScaledInstance(1400, 900, Image.SCALE_SMOOTH);

        
        JLabel backgroundLabel = new JLabel(new ImageIcon(bgImage));

        
        backgroundLabel.setLayout(null);

       
        backgroundLabel.setBounds(0, 0, 1400, 900);

        
        j.setContentPane(backgroundLabel); // Set the background label as the content pane
        

        
        // Calling the method to create multiple panels
        burgerPanel = createFoodPanel(1, "Burger","images/burger.jpg", "BDT 250/-", 100, 90);
        pizzaPanel = createFoodPanel(2, "Pizza", "images/pizza.jpg", "BDT 450/-", 450, 90);
        sandwichPanel = createFoodPanel(3, "Sandwich", "images/sandwich.jpg", "BDT 150/-", 850, 90);
        shawarmaPanel = createFoodPanel(4, "Shawarma", "images/shawarma.jpg", "BDT 200/-", 100, 440);
        pastaPanel = createFoodPanel(5, "Pasta", "images/pasta.jpg", "BDT 150/-", 450, 440);
        drinksPanel = createFoodPanel(6, "Soft Drinks", "images/drinks.jpg", "BDT 40/-", 850, 440);
        
        // Add MouseListener to each panel
        burgerPanel.addMouseListener(this);
        pizzaPanel.addMouseListener(this);
        sandwichPanel.addMouseListener(this);
        shawarmaPanel.addMouseListener(this);
        pastaPanel.addMouseListener(this);
        drinksPanel.addMouseListener(this);


        backgroundLabel.add(burgerPanel);
        backgroundLabel.add(pizzaPanel);
        backgroundLabel.add(sandwichPanel);
        backgroundLabel.add(shawarmaPanel);
        backgroundLabel.add(pastaPanel);
        backgroundLabel.add(drinksPanel);

        
        
        burgersDescription = shortDescription("<html>Our special Burger<br>Click to learn more!!</html>", 100, 190);
        pizzasDescription = shortDescription("<html>Delicious Pizza<br>Click to learn more!!</html>", 455, 190);
        sandwichsDescription = shortDescription("<html>Fresh Sandwich<br>Click to learn more!!</html>", 855, 190);
        shawarmasDescription = shortDescription("<html>Tasty Shawarma<br>Click to learn more!!</html>", 100, 520);
        pastasDescription = shortDescription("<html>Creamy Pasta<br>Click to learn more!!</html>", 455, 520);
        drinkssDescription = shortDescription("<html>Refreshing Drinks<br>Click to learn more!!</html>", 855, 520);


        

        // Cart button

        viewCart = new JButton("Order Now");
        viewCart.setBackground(Color.LIGHT_GRAY);
        viewCart.setBounds(1200, 450, 100, 30);
        viewCart.addActionListener(this);
        j.add(viewCart);
        backgroundLabel.add(viewCart);

        

    }



        // ActionListener methods
        public void actionPerformed(ActionEvent e) {
            
            // if cart, then go to cart pg
            
            
            if(e.getSource() == viewCart){
                
                
                
                new Cart();
                j.setVisible(false);
                
            }
            

           

            

            
        }

        public JFrame foodDP(String text) {
            JFrame foodDPframe = new JFrame();
            foodDPframe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
            foodDPframe.setBounds(400, 400, 300, 300);
            foodDPframe.setLayout(null); 

            // Load the GIF as an ImageIcon
            ImageIcon gifIcon = new ImageIcon("images/burgerMaking.gif");

            // Create a JLabel for the GIF
            JLabel background = new JLabel(gifIcon);
            background.setLayout(new BorderLayout());
            background.setBounds(0, 0, 300, 300); // Fill the frame

            // Add the background JLabel to the frame
            foodDPframe.add(background);

            // Create a JLabel for the text
            JLabel f = new JLabel(text);
            f.setBounds(50, 10, 200, 100); // Adjust the position as needed
            f.setFont(new Font("Dialog", Font.BOLD, 16)); // Optional: Customize font
            f.setForeground(Color.WHITE); // Optional: Change text color to contrast with the background
            background.add(f); // Add text label to the background

            // Add a MouseListener to close the frame when clicked
            foodDPframe.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    foodDPframe.setVisible(false); // Hide the frame when clicked
                }
            });

            foodDPframe.setVisible(true); // Make the frame visible
            return foodDPframe;
        }

            

           

        


        
        public JLabel shortDescription(String text, int x, int y){
            
            JLabel foodDescription = new JLabel(text);
            foodDescription.setBounds(x,y, 200, 300);
            foodDescription.setVisible(false);
            foodDescription.setFont(new Font("Dialog", Font.BOLD, 20));
            foodDescription.setForeground(Color.WHITE);
            j.add(foodDescription);
            return foodDescription;
        }
        


       
       // Method to create the food item panel

       public JPanel createFoodPanel(int serialNumber, String name, String imagePath, String price, int x, int y){
        JPanel foodPanel = new JPanel();
        //foodPanel.setVisible(false);
        foodPanel.setLayout(null);
        foodPanel.setBounds(x, y, 210, 210);
        foodPanel.setBackground(Color.LIGHT_GRAY);
        j.add(foodPanel);

        // Add food image to the panel
        JLabel imageLable = new JLabel();
        ImageIcon foodImage = new ImageIcon(imagePath);
        Image img = foodImage.getImage().getScaledInstance(200,200, Image.SCALE_SMOOTH);
        imageLable.setIcon(new ImageIcon(img));
        imageLable.setBounds(15,30,180,150);
        foodPanel.add(imageLable);

        // Add name label to the panel
        JLabel nameLabel = new JLabel(name);
        nameLabel.setBounds(50,1,100,30);
        foodPanel.add(nameLabel);

        // Add price label to the panel
        JLabel priceLabel = new JLabel(price);
        priceLabel.setBounds(120,1,100,30);
        foodPanel.add(priceLabel);

        return foodPanel;
}

        



       // MouseListener methods (all of them manually added)

        public void mouseClicked(MouseEvent e) {
            JPanel panel = (JPanel) e.getSource();

            if (panel == burgerPanel) {
        burgerDp = foodDP("<html>Our juicy burger packed with<br> succulent beef, fresh veggies, and <br>topped with melted cheese.</html>");
    } else if (panel == pizzaPanel) {
        pizzaDp = foodDP("<html>Our delicious pizza topped with<br> fresh ingredients and melted cheese.</html>");
    } else if (panel == sandwichPanel) {
        sandwichDp = foodDP("<html>Fresh sandwich with a variety of fillings,<br> made with crispy bread and served with sauce.</html>");
    } else if (panel == shawarmaPanel) {
        shawarmaDp = foodDP("<html>Tasty shawarma wrapped in fresh pita,<br> filled with marinated chicken, veggies, and sauce.</html>");
    } else if (panel == pastaPanel) {
        pastaDp = foodDP("<html>Creamy pasta made with fresh ingredients,<br> topped with herbs and cheese.</html>");
    } else if (panel == drinksPanel) {
        drinksDp = foodDP("<html>Refreshing drinks to quench your thirst,<br> available in a variety of flavors.</html>");
    }
    }

        

        
  

    public void mousePressed(MouseEvent e) {}

    public void mouseReleased(MouseEvent e) {}

    public void mouseEntered(MouseEvent e) {
        JPanel panel = (JPanel) e.getSource();
        panel.setBackground(Color.LIGHT_GRAY.brighter());  // Highlight on hover
        
        if (panel == burgerPanel) {
            burgersDescription.setVisible(true);
        } else if (panel == pizzaPanel) {
            pizzasDescription.setVisible(true);
        } else if (panel == sandwichPanel) {
            sandwichsDescription.setVisible(true);
        } else if (panel == shawarmaPanel) {
            shawarmasDescription.setVisible(true);
        } else if (panel == pastaPanel) {
            pastasDescription.setVisible(true);
        } else if (panel == drinksPanel) {
            drinkssDescription.setVisible(true);
        }
    }

    public void mouseExited(MouseEvent e) {
        JPanel panel = (JPanel) e.getSource();
        panel.setBackground(Color.LIGHT_GRAY);  // Reset color when mouse exits
        if (panel == burgerPanel) {
            burgersDescription.setVisible(false);
        } else if (panel == pizzaPanel) {
            pizzasDescription.setVisible(false);
        } else if (panel == sandwichPanel) {
            sandwichsDescription.setVisible(false);
        } else if (panel == shawarmaPanel) {
            shawarmasDescription.setVisible(false);
        } else if (panel == pastaPanel) {
            pastasDescription.setVisible(false);
        } else if (panel == drinksPanel) {
            drinkssDescription.setVisible(false);
        }
    }
}

    /*
    public static void main(String args[]){
        Main m = new Main();
    }
    */
  







