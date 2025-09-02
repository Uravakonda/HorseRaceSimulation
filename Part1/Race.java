import java.util.concurrent.TimeUnit;
import java.util.ArrayList;
import java.util.List;
import java.lang.Math;

/**
 * A horse race simulator that can handle any number of horses.
 * Each horse runs in its own lane for a given distance.
 *
 * @author McRaceface, Adithya Uravakonda
 * @version 2.0
 */
public class Race {
    private int raceLength;
    private List<Horse> horses;

    /**
     * Constructor for objects of class Race
     * Initially, there are no horses in the race.
     *
     * @param distance the length of the racetrack (in metres/yards...)
     */
    public Race(int distance) {
        raceLength = distance;
        horses = new ArrayList<>();
    }
    /**
     * Adds a horse to the race.
     *
     * @param theHorse the horse to be added to the race
     */
    public void addHorse(Horse theHorse) {
        horses.add(theHorse);
    }
    /**
     * Start the race
     * The horses are brought to the start and then repeatedly moved forward until the race is finished.
     */
    public void startRaceTwo() {
        boolean finished = false;
        //The loop below is to reset all the ehorses before race begins
        for (Horse horse : horses) {
            horse.goBackToStart();
            horse.risen();
        }
        while (!finished) {
            for (Horse horse : horses) {
                moveHorse(horse);
            }
            printRace();
            finished = horses.stream().anyMatch(this::raceWonBy) || horses.stream().allMatch(Horse::hasFallen);

            try {
                TimeUnit.MILLISECONDS.sleep(100);
            } catch (Exception e) {}
        }
        //code below to display the winning horse message for user t see
        Horse winhorse = null;
        for (Horse horse : horses) {
            if (raceWonBy(horse)) {
                winhorse = horse;
                break;
            }
        }
        if (winhorse != null) {
            System.out.println("And the winner is " + winhorse.getName());
        } else if (horses.stream().allMatch(Horse::hasFallen)) {
            System.out.println("All the horses have fallen, so there is no winner.");
        }
    }
    /**
     * Randomly make a horse move forward or fall depending on its confidence rating.
     * A fallen horse cannot move.
     *
     * @param theHorse the horse to be moved
     */
    private void moveHorse(Horse theHorse) {
        if (!theHorse.hasFallen()) {
            if (Math.random() < theHorse.getConfidence()) {
                theHorse.moveForward();
            }
            if (Math.random() < (0.1 * theHorse.getConfidence() * theHorse.getConfidence())) {
                theHorse.fall();
                if (theHorse.getConfidence() <= 0.1) {
                    theHorse.setConfidence(0.0);
                } else {
                    double newconfval = theHorse.getConfidence() - 0.1;
                    theHorse.setConfidence(Math.round(newconfval * 10.0) / 10.0);
                }
            }
        }
    }

    /**
     * Determines if a horse has won the race.
     *
     * @param theHorse the horse we are testing
     * @return true if the horse has won, false otherwise.
     */
    private boolean raceWonBy(Horse theHorse) {
        return theHorse.getDistanceTravelled() == raceLength;
    }

    /**
     * Print the race on the terminal.
     */
    private void printRace() {
        System.out.print('\u000C'); // Clear the terminal window
        multiplePrint('=', raceLength + 3);
        System.out.println();

        for (Horse horse : horses) {
            printLane(horse);
        }
        multiplePrint('=', raceLength + 3);
        System.out.println();
    }
    /**
     * Print a horse's lane during the race.
     *
     * @param theHorse the horse whose lane is to be printed
     */
    private void printLane(Horse theHorse) {
        int spacesBefore = theHorse.getDistanceTravelled();
        int spacesAfter = raceLength - theHorse.getDistanceTravelled();
        System.out.print("|");
        multiplePrint(' ',spacesBefore);
        if (theHorse.hasFallen()) {
            System.out.print('X');
        } else {
            System.out.print(theHorse.getSymbol());
        }
        multiplePrint(' ', spacesAfter);
        System.out.print("|" + theHorse.getName() + "(Current confidence " +theHorse.getConfidence() +")");
        System.out.println();
    }

    /**
     * Print a character a given number of times.
     *
     * @param aChar the character to print
     * @param times the number of times to print the character
     */
    private void multiplePrint(char aChar,int times) {
        for (int i = 0; i < times; i++) {
            System.out.print(aChar);
        }
    }

    public static void startRace() {
        main(null);
    }

    public static void main(String[] args) {
        Race r1 = new Race(15);
        Horse h2 = new Horse("🐴", "Steve", 0.5,"Thoroughbred","Regular",3,"Bar");
        Horse h3 = new Horse("🐑", "John",0.8,"Thoroughbred", "Regular",3,"Bar");
        Horse h4 = new Horse("🦁", "Matthew", 0.3, "Thoroughbred", "Regular",3,"Bar");
        Horse h5 = new Horse("🐎", "Mark",0.7, "Thoroughbred","Regular",3,"Bar");
        Horse h6 = new Horse("❤️", "Luke",0.6,"Thoroughbred","Regular",3,"Bar");
        r1.addHorse(h2);
        r1.addHorse(h3);
        r1.addHorse(h4);
        r1.addHorse(h5);
        r1.addHorse(h6);
        r1.startRaceTwo();
    }
}

