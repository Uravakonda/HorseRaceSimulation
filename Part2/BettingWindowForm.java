import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * BettingWindowForm.java
 * this is for placing bets on the next race
 * Created by Adithya Uravakonda
 * Version 3.0
 */

public class BettingWindowForm extends JFrame {
    private double balance = 500.0;
    private JLabel balancelbl;
    private JList<String> horseslist;
    private JList<String> historylist;
    private DefaultListModel<String> horseslistmodel;
    private DefaultListModel<String> betshistorymodel;
    private JComboBox<String> horseselect;
    private JTextField amountinput;
    private List<Horse> horses;
    private String trackType;
    private Map<String, Double> oddsMap = new HashMap<>();
    private List<Bet> currentbets = new ArrayList<>();
    private List<Bet> oldbets = new ArrayList<>();

    public BettingWindowForm(List<Horse> horses, String trackType) {
        this.horses = horses;
        this.trackType = trackType;
        initializeComponents();
        calculateodds();
        setLocationRelativeTo(null);
    }

    //this methodbelow is for all the gui initialising bits for all areas of the gui
    private void initializeComponents() {
        setTitle("PLACE YOUR BETS ON THE NEXT RACE");
        setSize(600,800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel balancedisplay = new JPanel();
        balancelbl = new JLabel("£" + String.format("%.2f",balance));
        balancelbl.setFont(new Font("Arial",Font.BOLD,36));
        balancedisplay.add(balancelbl);
        add(balancedisplay,BorderLayout.NORTH);
        JPanel mainarea = new JPanel(new GridLayout(1,2,10,10));
        horseslistmodel = new DefaultListModel<>();
        updateHorseList();
        horseslist = new JList<>(horseslistmodel);
        horseslist.setCellRenderer(new HorseListMaker());
        mainarea.add(new JScrollPane(horseslist));
        betshistorymodel = new DefaultListModel<>();
        historylist = new JList<>(betshistorymodel);
        mainarea.add(new JScrollPane(historylist));
        add(mainarea, BorderLayout.CENTER);
        JPanel controlpanel = new JPanel(new GridLayout(2,1));
        JPanel selectionarea = new JPanel();
        horseselect = new JComboBox<>();
        for (Horse horse : horses) {
            horseselect.addItem(horse.getName());
        }
        amountinput = new JTextField(10);
        JButton placeBetButton = new JButton("Place Bet");
        placeBetButton.addActionListener(e -> placeBet());
        selectionarea.add(new JLabel("Horse:"));
        selectionarea.add(horseselect);
        selectionarea.add(new JLabel("Amount:"));
        selectionarea.add(amountinput);
        selectionarea.add(placeBetButton);
        JPanel refresharea = new JPanel();
        JButton refreshButton = new JButton("Refresh Bets");
        refreshButton.addActionListener(e -> refreshbets());
        refresharea.add(refreshButton);
        controlpanel.add(selectionarea);
        controlpanel.add(refresharea);
        add(controlpanel,BorderLayout.SOUTH);
    }

    private void calculateodds() {
        for (Horse horse : horses) {
            double baseodds = 10.0 - (horse.getConfidence() *4);
            baseodds -= horse.getEndurance() *0.5;
            if (horse.getRaces() > 0) {
                baseodds -= horse.getWinRatio() *3;
                baseodds -= horse.getAverageSpeed() *0.2;
            }
            switch (trackType) {            // this is for track type influencing teh odds
                case "Oval":
                    baseodds *= 0.9;
                    break;
                case "Zig Zag":
                    baseodds *= 1.1;
                    break;
                case "Square":
                    baseodds *= 1.05;
                    break;
            }
            oddsMap.put(horse.getName(),Math.max(2.0,baseodds));
        }
    }

    private void updateHorseList() {
        horseslistmodel.clear();
        for (Horse horse : horses) {
            String entry = String.format("%s %s - Odds: %.2f | Speed: %.2f | Wins: %d/%d", horse.getSymbol(),horse.getName(),oddsMap.get(horse.getName()),horse.getAverageSpeed(),horse.getWins(), horse.getRaces());
            horseslistmodel.addElement(entry);
        }
    }

    private void placeBet() {
        try {
            double amount = Double.parseDouble(amountinput.getText());
            if (amount > balance) {  // error validationf or if they bet more than they have in balance
                JOptionPane.showMessageDialog(this, "Oops, You Do Not Have Enough Funds For That!");
                return;
            }
            String horseName = (String) horseselect.getSelectedItem();
            double odds = oddsMap.get(horseName);
            Bet bet = new Bet(horseName,amount,odds);
            currentbets.add(bet);
            balance -= amount;
            updatebalance();
            JOptionPane.showMessageDialog(this,
                    String.format("Woo hoo, Bet Placed! Potential Winnings: £%.2f",amount * odds));
            betshistorymodel.addElement(String.format("%s: £%.2f @ %.2f",horseName,amount,odds));
        } catch (NumberFormatException ex) {        //error validation for if they do not inputnumbers in teh input field
            JOptionPane.showMessageDialog(this,"Sorry, Invalid Bet Amount");
        }
    }

    public void calcbets(String winningHorse) {
        for (Bet bet : currentbets) {
            if (bet.getHorseName().equals(winningHorse)) {
                balance += bet.getAmount() *bet.getOdds();
                bet.setWon(true);
            }
            oldbets.add(bet);
        }
        currentbets.clear();
        updatebalance();
        bethistory();
    }

    private void bethistory() {
        betshistorymodel.clear();
        for (Bet bet : oldbets) {
            String outcome = bet.isWon() ? "+" : "-";
            betshistorymodel.addElement(String.format("%s %s£%.2f (%s @ %.2f)",
                    outcome,
                    outcome,
                    bet.getAmount() *(bet.isWon() ? bet.getOdds() : -1),
                    bet.getHorseName(),
                    bet.getOdds()));
        }
    }

    private void refreshbets() {
        updateHorseList();
        bethistory();
        repaint();
    }

    private void updatebalance() {
        balancelbl.setText("£" +String.format("%.2f",balance));
    }

    // this is a horselist making classwhich provides same format and settings when used
    private class HorseListMaker extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list,value, index,isSelected,cellHasFocus);
            String text = (String) value;
            label.setIconTextGap(10);
            label.setFont(new Font("Arial", Font.PLAIN, 16));
            return label;
        }
    }

    // this class is to keep records of the bets easier as wecan create bet instances
    private class Bet {
        private String horseName;
        private double amount;
        private double odds;
        private boolean won;

        public Bet(String horseName,double amount,double odds) {
            this.horseName = horseName;
            this.amount = amount;
            this.odds = odds;
        }

        //below are hte getters and setters for inner class bet

        public String getHorseName() {
            return horseName;
        }

        public double getAmount() {
            return amount;
        }

        public double getOdds() {
            return odds;
        }

        public boolean isWon() {
            if (this.won) {
                return true;
            } else {
                return false;
            }
        }

        public void setWon(boolean b) {
            this.won = b;
        }

    }
}
