import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File; // Import File class to check if image exists

public class RadioButtonDemo extends JFrame implements ActionListener {
    
    private JRadioButton jrbBird, jrbCat, jrbDog, jrbRabbit, jrbPig;
    private JLabel jlbImage;
    private ButtonGroup btgPets;

    public RadioButtonDemo() {
        super("RadioButtonDemo");
        setLayout(new GridLayout(1, 2));
        
        // --- Left Panel (Radio Buttons) ---
        JPanel jpButtons = new JPanel();
        jpButtons.setLayout(new GridLayout(5, 1));
        jpButtons.setBorder(BorderFactory.createTitledBorder("Select a Pet"));
        
        jrbBird = new JRadioButton("Bird");
        jrbCat = new JRadioButton("Cat");
        jrbDog = new JRadioButton("Dog");
        jrbRabbit = new JRadioButton("Rabbit");
        jrbPig = new JRadioButton("Pig");
        
        jrbBird.addActionListener(this);
        jrbCat.addActionListener(this);
        jrbDog.addActionListener(this);
        jrbRabbit.addActionListener(this);
        jrbPig.addActionListener(this);
        
        btgPets = new ButtonGroup();
        btgPets.add(jrbBird);
        btgPets.add(jrbCat);
        btgPets.add(jrbDog);
        btgPets.add(jrbRabbit);
        btgPets.add(jrbPig);
        
        jpButtons.add(jrbBird);
        jpButtons.add(jrbCat);
        jpButtons.add(jrbDog);
        jpButtons.add(jrbRabbit);
        jpButtons.add(jrbPig);
        
        // --- Right Panel (Image Display) ---
        jlbImage = new JLabel("", SwingConstants.CENTER);
        jlbImage.setFont(new Font("Serif", Font.BOLD, 20));
        
        // Use a panel with ScrollPane just in case images are large
        JPanel jpImage = new JPanel(new BorderLayout());
        jpImage.add(jlbImage, BorderLayout.CENTER);
        
        add(jpButtons);
        add(jpImage);
        
        // Set default selection
        jrbPig.setSelected(true);
        updateDisplay("pig"); 
        
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JRadioButton source = (JRadioButton) e.getSource();
        String petName = source.getText();
        
        // 1. Show Message Dialog (Assignment Requirement)
        JOptionPane.showMessageDialog(this, "You selected: " + petName);
        
        // 2. Update Image
        updateDisplay(petName.toLowerCase());
    }

    // Helper method to load images
    private void updateDisplay(String petName) {
        // Assumes the file is named "pig.jpg", "cat.jpg", etc.
        // Change .jpg to .png if your files are PNGs
        String filename = petName + ".jpg"; 
        
        File imageFile = new File(filename);
        
        if (imageFile.exists()) {
            // Image found: Load it
            ImageIcon icon = new ImageIcon(filename);
            // Resize image to fit nicely (150 pixels height)
            Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            jlbImage.setIcon(new ImageIcon(img));
            jlbImage.setText(""); // Clear text
        } else {
            // Image not found: Show error text
            jlbImage.setIcon(null);
            jlbImage.setText("Image missing: " + filename);
            System.out.println("Could not find file: " + imageFile.getAbsolutePath());
        }
    }

    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}