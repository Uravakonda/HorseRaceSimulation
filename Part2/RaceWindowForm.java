import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * RaceWindowForm.java
 * this is for viewing the main race
 * Created by Adithya Uravakonda
 * Version 3.0
 */

public class RaceWindowForm extends JFrame {
    private JPanel trackpanelone;
    private JList<String> horseslist;
    private JButton startracebtn;
    private String trackType;
    private String weather;
    private int distance;
    private List<Horse> horses;
    private BettingWindowForm bettingWindow;

    public RaceWindowForm(String trackType,String weather, int distance,List<Horse> horses) {
        this.trackType = trackType;
        this.weather = weather;
        this.distance = distance;
        this.horses = horses;
        setTitle("THE HORSE RACE SIMULATOR");
        setSize(800, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        trackpanelone = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawTrack(g);
            }
        };
        horseslist = new JList<>();
        add(trackpanelone,BorderLayout.CENTER);
        add(new JScrollPane(horseslist),BorderLayout.EAST);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        startracebtn = new JButton("Start Race");
        startracebtn.setPreferredSize(new Dimension(120,35));
        startracebtn.setFont(new Font("Arial",Font.BOLD,16));
        startracebtn.setBackground(new Color(0,0,139));
        startracebtn.setForeground(new Color(51, 146,220));
        startracebtn.setFocusPainted(false);
        startracebtn.setBorder(BorderFactory.createLineBorder(new Color(51,146,220),2, true));
        JButton placeBetButton = new JButton("Place Bet");
        placeBetButton.setPreferredSize(new Dimension(120,35));
        placeBetButton.setFont(new Font("Arial", Font.BOLD,16));
        placeBetButton.setBackground(new Color(51,146, 220));
        placeBetButton.setForeground(new Color(51, 146,220));
        placeBetButton.setFocusPainted(false);
        placeBetButton.setBorder(BorderFactory.createLineBorder(new Color(0,0,139),2, true));
        buttonPanel.add(startracebtn);
        buttonPanel.add(placeBetButton);
        add(buttonPanel,BorderLayout.SOUTH);
        startracebtn.addActionListener(e -> startRace());
        placeBetButton.addActionListener(e -> {
            if (bettingWindow == null || !bettingWindow.isVisible()) {
                bettingWindow = new BettingWindowForm(horses, trackType);
                bettingWindow.setLocation(this.getX() + this.getWidth(), this.getY()); //this makes sure that the beting window is next to the mainr ace window
                bettingWindow.setVisible(true);
            }
        });
    }

    private void startRace() {
        applyWeatherEffects();
        displayWeatherEffects();
        new Thread(() -> {              //allows for concurrent process to run making it smoother aswell
            boolean finished = false;
            long startTime = System.currentTimeMillis();
            for (Horse horse : horses) {
                horse.goBackToStart();
                horse.risen();
                horse.setSymbol(horse.getOriginalSymbol());
                horse.setFellTime(0);
            }
            while (!finished) {
                final long currentTime = System.currentTimeMillis();
                for (Horse horse : horses) {
                    if (!horse.hasFallen()) {
                        moveHorse(horse);
                    } else if (horse.getFellTime() == 0) {
                        horse.setFellTime(currentTime - startTime);
                    }
                }
                updateHorseList();
                trackpanelone.repaint();
                finished = horses.stream().anyMatch(this::raceWonBy) || horses.stream().allMatch(Horse::hasFallen);
                try {
                    TimeUnit.MILLISECONDS.sleep(100);
                } catch (InterruptedException e) {}
            }
            long endtime = System.currentTimeMillis();
            displayWinner(endtime - startTime);
        }).start();
    }

    private void moveHorse(Horse horse) {
        if (!horse.hasFallen()) {
            double fallchance = 0.03 * horse.getConfidence() * horse.getConfidence() / horse.getEndurance();
            if (Math.random() < horse.getConfidence()) {
                horse.moveForward();
            }
            if (Math.random() < fallchance) {
                horse.fall();
                horse.setSymbol("❌");
                if (horse.getConfidence() <= 0.1) {
                    horse.setConfidence(0.0);
                } else {
                    double newconfidence = horse.getConfidence()-0.1;
                    horse.setConfidence(Math.round(newconfidence *10.0) /10.0);
                }
            }
        }
        updateHorsePosition(horse);
    }

    private void updateHorsePosition(Horse horse) {
        int totalstep = distance *4; //4 steps per unit distance
        int step = horse.getDistanceTravelled() % totalstep;
        int laneHeight = trackpanelone.getHeight() /(horses.size() +1);
        int y = laneHeight -200;
        switch (trackType) {
            case "Oval":
                int ovalwidth = trackpanelone.getWidth() - 400;
                int ovalheight = trackpanelone.getHeight() - 400;
                int centrex = trackpanelone.getWidth() /2;
                int centrey = trackpanelone.getHeight() /2;
                double angle = (2 * Math.PI * step) /totalstep;
                horse.setX(centrex + (int) (ovalwidth /2 * Math.cos(angle)));
                horse.setY(centrey + (int) (ovalheight /2 *Math.sin(angle)) +y);
                break;
            case "Zig Zag":
                if (step < distance) {
                    horse.setX(100 +step *(trackpanelone.getWidth() - 400) / distance);
                    horse.setY(100 +y);
                } else if (step < 2 *distance) {
                    horse.setX(trackpanelone.getWidth() /2);
                    horse.setY(100+ y+ (step -distance) * (trackpanelone.getHeight() - 400) /distance);
                } else if (step < 3 *distance) {
                    horse.setX(trackpanelone.getWidth() -300 - (step - 2 * distance) * (trackpanelone.getWidth() -400) /distance);
                    horse.setY(trackpanelone.getHeight()/2 +y);
                } else {
                    horse.setX(trackpanelone.getWidth()/2);
                    horse.setY(trackpanelone.getHeight() -300 +y - (step -3 *distance) *(trackpanelone.getHeight() -400) /distance);
                }
                break;
            case "Square":
                if (step < distance) {
                    horse.setX(100 + step * (trackpanelone.getWidth() - 400) / distance);
                    horse.setY(100 + y);
                } else if (step < 2 * distance) {
                    horse.setX(trackpanelone.getWidth() - 300);
                    horse.setY(100 + y + (step - distance) * (trackpanelone.getHeight() - 400) / distance);
                } else if (step < 3 * distance) {
                    horse.setX(trackpanelone.getWidth() - 300 -(step - 2 *distance) * (trackpanelone.getWidth() -400) / distance);
                    horse.setY(trackpanelone.getHeight() -300 +y);
                } else {
                    horse.setX(100);
                    horse.setY(trackpanelone.getHeight() -300 +y -(step - 3 *distance) *(trackpanelone.getHeight() -400) /distance);
                }
                break;
            default:
                horse.setX(5 + step *(trackpanelone.getWidth() -450) /distance);
                horse.setY(100 +y);
                break;
        }
    }

    private boolean raceWonBy(Horse horse) {
        return horse.getDistanceTravelled() >= distance * 4;
    }

    private void updateHorseList() {
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (Horse horse : horses) {
            listModel.addElement("Name: " + horse.getName() +" " +(horse.hasFallen() ? "❌" : horse.getSymbol()));
            listModel.addElement("Avg Speed: " +String.format("%.2f m/s",horse.getAverageSpeed()));
            listModel.addElement("Confidence: " + horse.getConfidence());
            listModel.addElement("Breed: " +horse.getBreed());
            listModel.addElement("Wins: " + horse.getWins());
            listModel.addElement("Win Ratio: " +String.format("%.2f",horse.getWinRatio()));
            listModel.addElement(" ");
        }
        horseslist.setModel(listModel);
    }

    private void drawTrack(Graphics g) {
        int laneheight = trackpanelone.getHeight() / (horses.size() + 1);
        g.setColor(new Color(173,216,230));
        g.fillRect(0, 0, trackpanelone.getWidth(),trackpanelone.getHeight());
        g.setColor(Color.WHITE);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(20));
        switch (trackType) {
            case "Oval":
                g.drawOval(240,240,trackpanelone.getWidth() -450, trackpanelone.getHeight() -450);
                break;
            case "Zig Zag":
                int[] xPoints = {100, trackpanelone.getWidth() / 2, trackpanelone.getWidth() -300, trackpanelone.getWidth() /2};
                int[] yPoints = {100, trackpanelone.getHeight() / 4, trackpanelone.getHeight() /2, trackpanelone.getHeight() -300};
                g.drawPolyline(xPoints,yPoints,4);
                break;
            case "Square":
                g.drawRect(60, 100, trackpanelone.getWidth() -350, trackpanelone.getHeight() -350);
                break;
            default:
                g.drawLine(10,120, trackpanelone.getWidth() - 120,120);
                break;
        }
        for (Horse horse : horses) {
            g.drawString(horse.getSymbol(),horse.getX(),horse.getY() +laneheight /2);
        }
    }

    private void displayWinner(long raceTime) {
        Horse winHorse = null;
        for (Horse horse : horses) {
            if (raceWonBy(horse)) {
                winHorse = horse;
                break;
            }
        }
        if (winHorse != null) {
            bettingWindow.calcbets(winHorse.getName());
            winHorse.incrementWins();
            winHorse.incrementRaces();
            winHorse.setConfidence(Math.round((winHorse.getConfidence() + 0.1) * 10.0) / 10.0);
            winHorse.setAverageSpeed(winHorse.getDistanceTravelled() / (raceTime / 1000.0)); // Calculate average speed
            JOptionPane.showMessageDialog(this, "Our Winner Today Is " + winHorse.getName() +" With A Marvellous Time Of " + raceTime /1000.0 +" Seconds, Wow!");
            updateHorseList();
        } else if (horses.stream().allMatch(Horse::hasFallen)) {
            JOptionPane.showMessageDialog(this,"Oh no! All the Horses Have Fallen Down. There are No Winners Today!");
        }
        for (Horse horse : horses) {
            long totalracetime = raceTime;
            if (horse.hasFallen() && horse.getFellTime() >0) {
                totalracetime = horse.getFellTime();
            }
            if (totalracetime >0 && horse.getDistanceTravelled() >0) {
                double speed = (horse.getDistanceTravelled() /(totalracetime /1000.0));
                horse.setAverageSpeed(speed);
            } else {
                horse.setAverageSpeed(0.0);
            }
        }
        updateHorseList();
    }

    private void applyWeatherEffects() {
        for (Horse horse : horses) {
            double confidence = horse.getConfidence();
            switch (weather) {
                case "Icy":
                    if (confidence <= 0.3) {
                        horse.setConfidence(0.1);
                    } else {
                        horse.setConfidence(Math.round((confidence - 0.3) *10.0) /10.0);
                    }
                    break;
                case "Dry":
                    if (confidence >= 0.9) {
                        horse.setConfidence(1.0);
                    } else {
                        horse.setConfidence(Math.round((confidence + 0.1) *10.0) /10.0);
                    }
                    break;
                // there is no change for wet weahter condition
            }
        }
    }

    private void displayWeatherEffects() {
        String effects = "";
        switch (weather) {
            case "Icy":
                effects = "An Icy Track Means All Horses' Confidence is Decreased by 0.3";
                break;
            case "Dry":
                effects = "The Track Has Dry Conditions, So All Horses' Confidence Increase by 0.1";
                break;
            case "Wet":
                effects = "The Track Conditions Are Wet, But The Horses Are Fine With it";
                break;
        }
        JOptionPane.showMessageDialog(this,"TRACK WEATHER CONDITION UPDATE: " +weather +"\nEFFECTS: " +effects);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RaceWindowForm("Oval","Dry",10,new ArrayList<>()).setVisible(true));
    }
}

