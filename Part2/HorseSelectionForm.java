import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * HorseSelectionForm.java
 * this is for selecting the characteristics and adding all horses to race
 * Created by Adithya Uravakonda
 * Version 3.0
 */

public class HorseSelectionForm extends JFrame {
    private JTextField horseNameShow;
    private JComboBox<String> breedselection;
    private JComboBox<String> emojiselection;
    private JComboBox<String> horseshoechoose;
    private JComboBox<String> saddleselection;
    private JComboBox<Double> confidenceselect;
    private JComboBox<Integer> enduranceselect;
    private JButton addhorsebtn;
    private JButton racestartbtn;
    private List<Horse> horses;
    //below three attributes ar not used here, oly used in next window as parameters to be passed over
    private String trackType;
    private String weather;
    private int distance;

    public HorseSelectionForm(String trackType,String weather,int distance) {
        this.trackType = trackType;
        this.weather = weather;
        this.distance = distance;
        horses = new ArrayList<>(); // for keeping track of all horses added, to pass in for next race window
        setTitle("ADD YOUR HORSES");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        Font myfont = new Font("Arial", Font.PLAIN, 18);
        Color textcolour = new Color(51, 146, 220);

        // Below are all input fields and data they hold
        horseNameShow = new JTextField(15);
        breedselection = new JComboBox<>(new String[]{"Thoroughbred","Arabian Horse", "American Quarter Horse", "Standardbred", "Italian Stallion", "French Trotter"});
        emojiselection = new JComboBox<>(new String[]{"🐴", "🦁","🐯", "👑", "🐲", "🤖","🍕","🛺","❤️","🍎"});
        horseshoechoose = new JComboBox<>(new String[]{"Regular","Lightweight", "Bar", "Turbo"});
        saddleselection = new JComboBox<>(new String[]{"Ranch Saddle", "Jumping Saddle","Flat Racing Saddle"});
        confidenceselect = new JComboBox<>();
        for (double i = 0.0; i <= 1.0; i += 0.1) {
            confidenceselect.addItem(Math.round(i * 10.0) / 10.0);
        }
        enduranceselect = new JComboBox<>(new Integer[]{1,2,3,4,5});
        addhorsebtn = new JButton("Add Horse");
        racestartbtn = new JButton("Race");

        // Below is all formatting for the various input fields
        horseNameShow.setFont(myfont);
        breedselection.setFont(myfont);
        emojiselection.setFont(myfont);
        horseshoechoose.setFont(myfont);
        saddleselection.setFont(myfont);
        confidenceselect.setFont(myfont);
        enduranceselect.setFont(myfont);
        addhorsebtn.setFont(myfont);
        racestartbtn.setFont(myfont);
        horseNameShow.setForeground(textcolour);
        breedselection.setForeground(textcolour);
        emojiselection.setForeground(textcolour);
        horseshoechoose.setForeground(textcolour);
        saddleselection.setForeground(textcolour);
        confidenceselect.setForeground(textcolour);
        enduranceselect.setForeground(textcolour);
        addhorsebtn.setForeground(textcolour);
        racestartbtn.setForeground(textcolour);
        addhorsebtn.setBackground(new Color(0, 0, 139));
        addhorsebtn.setPreferredSize(new Dimension(200, 50));
        addhorsebtn.setBorder(BorderFactory.createLineBorder(new Color(51, 146, 220), 2, true));
        racestartbtn.setBackground(new Color(0, 0, 139));
        racestartbtn.setPreferredSize(new Dimension(200, 50));
        racestartbtn.setBorder(BorderFactory.createLineBorder(new Color(51, 146, 220), 2, true));

        // This is for same gradient background as track selecting window
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int widthscreen = getWidth();
                int heightscreen = getHeight();
                Color colour1 = Color.WHITE;
                Color colourtwo = new Color(173, 216,230);
                GradientPaint gp = new GradientPaint(0, 0, colour1, 0, heightscreen, colourtwo);
                g2d.setPaint(gp);
                g2d.fillRect(0,0,widthscreen, heightscreen);
            }
        };
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20,20,20,20);

        // Adding colours and fonts to all the labels
        JLabel horsenamelbl = new JLabel("Horse Name:");
        JLabel breedtext = new JLabel("Breed:");
        JLabel emojitext = new JLabel("Emoji:");
        JLabel horseshoetxt = new JLabel("Horseshoe:");
        JLabel saddletxt = new JLabel("Saddle:");
        JLabel confidencelbl = new JLabel("Confidence:");
        JLabel endurancelbl = new JLabel("Endurance:");
        horsenamelbl.setFont(myfont);
        breedtext.setFont(myfont);
        emojitext.setFont(myfont);
        horseshoetxt.setFont(myfont);
        saddletxt.setFont(myfont);
        confidencelbl.setFont(myfont);
        endurancelbl.setFont(myfont);
        horsenamelbl.setForeground(textcolour);
        breedtext.setForeground(textcolour);
        emojitext.setForeground(textcolour);
        horseshoetxt.setForeground(textcolour);
        saddletxt.setForeground(textcolour);
        confidencelbl.setForeground(textcolour);
        endurancelbl.setForeground(textcolour);

        // Positioning all the stuff added so far
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(horsenamelbl, gbc);
        gbc.gridx = 1;
        panel.add(horseNameShow, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(breedtext, gbc);
        gbc.gridx = 1;
        panel.add(breedselection, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(emojitext, gbc);
        gbc.gridx = 1;
        panel.add(emojiselection, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(horseshoetxt, gbc);
        gbc.gridx = 1;
        panel.add(horseshoechoose, gbc);
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(saddletxt, gbc);
        gbc.gridx = 1;
        panel.add(saddleselection, gbc);
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(confidencelbl, gbc);
        gbc.gridx = 1;
        panel.add(confidenceselect, gbc);
        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(endurancelbl, gbc);
        gbc.gridx = 1;
        panel.add(enduranceselect, gbc);
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.PAGE_END;
        panel.add(addhorsebtn, gbc);
        gbc.gridx = 1;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.PAGE_END;
        panel.add(racestartbtn, gbc);
        add(panel, BorderLayout.CENTER);

        // The method below is to give the functionality of hte adding horse button to make new horse instance and add it to list
        addhorsebtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = horseNameShow.getText();
                if (name.isEmpty()) { // Error validation for checking if horse name is blank
                    JOptionPane.showMessageDialog(HorseSelectionForm.this, "Uh oh! Your Horse Needs A Name.", "Give Your Horse a Name", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double confidence = (Double) confidenceselect.getSelectedItem();
                if (confidence == 0.0) { // Error validation for confidence, as 0.0 will not make the horse move
                    JOptionPane.showMessageDialog(HorseSelectionForm.this, "Select a Confidence Level Higher Than 0.0 Please.", "Confidence Level Chosen", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                //code below ads horses based on inputs then it will reset all input fields after adding, so user cna add another horse
                String breed = (String) breedselection.getSelectedItem();
                String emoji = (String) emojiselection.getSelectedItem();
                String horseshoe = (String) horseshoechoose.getSelectedItem();
                String saddle = (String) saddleselection.getSelectedItem();
                int endurance = (Integer) enduranceselect.getSelectedItem();
                Horse newHorse = new Horse(emoji,name,confidence, breed,horseshoe, endurance,saddle);
                theBreedEffects(newHorse);
                getHorseshoeEffects(newHorse);
                getSaddleEffects(newHorse);
                horses.add(newHorse);
                horseNameShow.setText("");
                breedselection.setSelectedIndex(0);
                emojiselection.setSelectedIndex(0);
                horseshoechoose.setSelectedIndex(0);
                saddleselection.setSelectedIndex(0);
                enduranceselect.setSelectedIndex(0);
                confidenceselect.setSelectedIndex(0);
            }
        });

        // Adds functionality to the button that starts the raceand passes required parameters to the next window
        racestartbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RaceWindowForm(trackType, weather, distance, horses).setVisible(true);
                dispose();
            }
        });
    }

    private void theBreedEffects(Horse horse) {
        double confidence = horse.getConfidence();
        switch (horse.getBreed()) {
            case "Standardbred":
                horse.setConfidence(Math.max(0.1, Math.round((confidence - 0.1) * 10.0) / 10.0));
                horse.setEndurance(Math.max(1, horse.getEndurance() - 1));
                break;
            case "French Trotter":
                horse.setConfidence(Math.max(0.1, Math.round((confidence - 0.2) * 10.0) / 10.0));
                break;
            case "Italian Stallion":
                horse.setConfidence(Math.min(0.9, Math.round((confidence + 0.1) * 10.0) / 10.0));
                horse.setEndurance(Math.min(5, horse.getEndurance() + 1));
                break;
            case "American Quarter Horse":
                horse.setConfidence(Math.min(0.9, Math.round((confidence + 0.1) * 10.0) / 10.0));
                break;
            case "Arabian Horse":
                horse.setEndurance(Math.min(5,horse.getEndurance() + 1));
                break;
            //no change for Thoroughbred horses
        }
    }

    private void getHorseshoeEffects(Horse horse) {
        double confidence = horse.getConfidence();
        switch (horse.getHorseshoe()) {
            case "Lightweight":
            case "Bar":
                horse.setConfidence(Math.min(0.9,Math.round((confidence + 0.1) * 10.0) / 10.0));
                break;
            case "Turbo":
                horse.setConfidence(Math.min(0.9,Math.round((confidence + 0.3) * 10.0) / 10.0));
                break;
        }
    }

    private void getSaddleEffects(Horse horse) {
        double confidence = horse.getConfidence();
        switch (horse.getSaddle()) {
            case "Ranch Saddle":
                horse.setConfidence(Math.max(0.1, Math.round((confidence - 0.2) *10.0) /10.0));
                break;
            case "Jumping Saddle":
                horse.setConfidence(Math.min(0.9, Math.round((confidence + 0.1) *10.0) /10.0));
                break;
            case "Flat Racing Saddle":
                horse.setConfidence(Math.min(0.9, Math.round((confidence + 0.2) * 10.0) /10.0));
                break;
        }
    }

    // Below psvm method is for testing this window, not of significance for main program
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HorseSelectionForm("Straight","Dry",10).setVisible(true));
    }
}



