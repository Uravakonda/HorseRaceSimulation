
/**
 * Represents the individual race participants
 * 
 * @author Adithya Uravakonda
 * @version 8
 */


public class Horse {
    private String name;
    private String symbol;
    private String originalSymbol;
    private int distance;
    private boolean fallen;
    private double confidence;
    private String breed;
    private String horseshoe;
    private int x;
    private int y;
    private int wins;
    private int races;
    private int endurance;
    private String saddle;
    private double averageSpeed;
    private long fellTime;


    public Horse(String horseSymbol,String horseName,double horseConfidence, String horseBreed,String horseHorseshoe,int horseEndurance, String horseSaddle) {
        if (horseConfidence < 0 || horseConfidence > 1) {
            throw new IllegalArgumentException("Confidence level must be between 0 and 1.");
        }
        symbol = horseSymbol;
        originalSymbol = horseSymbol;
        name = horseName;
        confidence = horseConfidence;
        breed = horseBreed;
        horseshoe = horseHorseshoe;
        saddle = horseSaddle;
        fallen = false;
        distance = 0;
        x = 0;
        y = 0;
        wins = 0;
        races = 0;
        endurance = horseEndurance;
        averageSpeed = 0.0;
        fellTime = 0;

    }

    public String getOriginalSymbol() {
        return originalSymbol;
    }

    public double getConfidence() {
        return this.confidence;
    }

    public int getDistanceTravelled() {
        return this.distance;
    }

    public String getName() {
        return this.name;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public boolean hasFallen() {
        return this.fallen;
    }

    public void goBackToStart() {
        this.distance = 0;
        this.x = 0;
        this.y = 0;
    }

    public void moveForward() {
        this.distance += 1;
    }

    public void setConfidence(double newConfidence) {
        if (newConfidence < 0 || newConfidence > 1) {
            this.confidence = -1;
        } else {
            this.confidence = newConfidence;
        }
    }

    public void setSymbol(String newSymbol) {
        this.symbol = newSymbol;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void fall() {
        this.fallen = true;
    }

    public void risen() {
        this.fallen = false;
    }

    public String getBreed() {
        return breed;
    }

    public String getHorseshoe() {
        return horseshoe;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWins() {
        return wins;
    }

    public void incrementWins() {
        this.wins++;
    }

    public void incrementRaces() {
        this.races++;
    }

    public double getWinRatio() {
        return races > 0 ? (double) wins / races : 0.0;
    }

    public int getEndurance() {
        return endurance;
    }

    public void setEndurance(int endurance) {
        this.endurance = endurance;
    }

    public String getSaddle() {
        return saddle;
    }

    public void setSaddle(String saddle) {
        this.saddle = saddle;
    }

    public double getAverageSpeed() {
        return averageSpeed;
    }

    public void setAverageSpeed(double averageSpeed) {
        this.averageSpeed = averageSpeed;
    }

    public long getFellTime() {
        return fellTime;
    }

    public void setFellTime(long fellTime) {
        this.fellTime = fellTime;
    }

    public int getRaces() {
        return races;
    }
}

