import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * TrackSelectionForm.java
 * this is for selecting the track type and conditions
 * Created by Adithya Uravakonda
 * Version 3.0
 */

public class TrackSelectionForm extends JFrame {
    private JComboBox<String> tracktypeselect;
    private JComboBox<String> weatherselect;
    private JTextField distanceselect;
    private JButton nextbtn;

    public TrackSelectionForm() {
        setTitle("SELECT YOUR RACE TRACK"); // this is window title
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        Font customFont = new Font("Arial", Font.PLAIN, 18); // the standard font for text in all GUIs
        Color textcolour = new Color(51,146,220);

        tracktypeselect = new JComboBox<>(new String[]{"Straight", "Zig Zag","Oval","Square"});
        weatherselect = new JComboBox<>(new String[]{"Dry","Wet", "Icy"});
        distanceselect = new JTextField(15);
        nextbtn = new JButton("Next");
        //the stuff bellow is all for formatting and colour grading so that there is consistency
        tracktypeselect.setFont(customFont);
        weatherselect.setFont(customFont);
        distanceselect.setFont(customFont);
        nextbtn.setFont(customFont);
        tracktypeselect.setForeground(textcolour);
        weatherselect.setForeground(textcolour);
        distanceselect.setForeground(textcolour);
        nextbtn.setForeground(textcolour);
        nextbtn.setBackground(new Color(0, 0,139));
        nextbtn.setPreferredSize(new Dimension(200,50));
        nextbtn.setBorder(BorderFactory.createLineBorder(new Color(51, 146,220),1,true));
        // This is for the gradient background
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;  // this must be used for getting gradient background affect as it is a graphic
                int width = getWidth();
                int height = getHeight();
                Color color1 = Color.WHITE;
                Color color2 = new Color(173, 216, 230); // Light blue
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, width, height);
            }
        };
        // this section is for all the title related formatting stuff
        JLabel titletext = new JLabel("Welcome to Horse Race Simulator");
        titletext.setFont(new Font("Arial",Font.PLAIN, 50));
        titletext.setForeground(textcolour);
        JPanel titleplace = new JPanel();
        titleplace.add(titletext);
        titleplace.setBackground(new Color(255, 254,254)); // Match the background color
        add(titleplace,BorderLayout.NORTH);

        // this section i
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20,10, 20,20); // This is for getting spacing between hte things on the central GUI
        // these are all the central bits of the gui
        JLabel tracktypelbl = new JLabel("Track Type:");
        JLabel weatherconlbl = new JLabel("Weather:");
        JLabel distancelbl = new JLabel("Distance:");
        tracktypelbl.setFont(customFont);
        weatherconlbl.setFont(customFont);
        distancelbl.setFont(customFont);
        tracktypelbl.setForeground(textcolour);
        weatherconlbl.setForeground(textcolour);
        distancelbl.setForeground(textcolour);
        // setting positions of all the contents for hte central part of th GUI
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(tracktypelbl, gbc);
        gbc.gridx = 1;
        panel.add(tracktypeselect, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(weatherconlbl, gbc);
        gbc.gridx = 1;
        panel.add(weatherselect, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(distancelbl, gbc);
        gbc.gridx = 1;
        panel.add(distanceselect, gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.PAGE_END;
        panel.add(nextbtn, gbc);
        add(panel, BorderLayout.CENTER);
        //below is for the button functionality to send to next page, giving all parameters required
        nextbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {                                                                           // this is a try-catch loop for validating the distance field value
                    String trackType = (String) tracktypeselect.getSelectedItem();
                    String weather = (String) weatherselect.getSelectedItem();
                    int distance = Integer.parseInt(distanceselect.getText());
                    new HorseSelectionForm(trackType,weather,distance).setVisible(true);
                    dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TrackSelectionForm.this,"Oh No! Distance Value must Only Be A Whole Number","Distance Value Incorrect",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public static void startRaceGUI (){
        main(null);
    }
    //this psvm method will run the application, this is teh main one to run
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrackSelectionForm().setVisible(true));
    }
}
