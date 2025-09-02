HORSE RACING SIMULATOR READ ME FILE
- By Adithya Uravakonda

SET UP INSTRUCTIONS:
1. First save the zipped file locally
2. Unzip the file, it should be all within a folder called HorseRaceSimulation
3. If you want to run on terminal:
	- Navigate to project directory using cd
	- compile all the java files using javac Part1/*.java Part2/*.java
	- For running text-based race do javac Part1.Race
	- FOr running GUI race simulator do javac Part2.TrackSelectionForm
4. If you want to run on an IDE:
	- open the directory on the IDE
	- for text-based race, run Race.java in Part1 folder
	- for GUI race simulator, run TrackSelectionForm.java in Part2 folder
	- TrackSelectionForm.java contains startRaceGUI as well as a main method both can run the GUI
If there are setup issues contact: ec24315@qmul.ac.uk

DEPENDENCIES REQUIRED:
1. This project requires Java to be installed on your computer
	- available at: https://www.java.com/en/download/manual.jsp
2. This project requires javax libraries, commonly found in all IDEs built-in
	- available at: https://mvnrepository.com/artifact/javax

HORSE GUIDELINES:
1. SYMBOL: Horses can have a symbol, which is an emoji to represent them during a race
2. DISTANCE: Stores the distance they have travelled in the race
3. CONFIDENCE: Between 0.0 to 1.0, this governs the likelihood of a horse falling, and how fast it moves. Higher confidence means faster but more prone to falling
4. BREED: Stores breed of the horse, used in GUI-based simulator
5. HORSESHOE: Stores horseshoe type for the horse, usedin GUI-based simulator
6. X and Y: Two attributes to store horses position in gui
7. ENDURANCE: between 1 to 5, dictates how fast a horse moves and manipulates bets
8. SADDLE: Describes what saddle the horse wears, used in GUI simulator

GUIDELINES FOR TEXT-BASED SIMULATOR
1. For this, only the files in Part1 are needed
2. To run the program, run the startRace method or even the main method
3. There is test data that i have added in Race.java main method, but this can be changed however you want. Remember to fulfil the parameters required for horse class constructor.
4. You can add how much ever horses you want for the text-based simulator.


GUIDELINES FOR GUI-BASED RACING SIMULATOR
1. To run, you must run the TrackSelectionForm.java in the Part2 folder.
2. There are four windows, track selection, horse selection, race window, and betting window, in that order.
3. In Track Selection, you can choose the shapes of tracks from OVAL, STRAIGHT, SQUARE, ZIGZAG. The horses go slower on corners and turns.
	- OVAL: In this shape the base betting odds are multipled by 0.9
	- ZIGZAG: In this shape, the base betting odds are multiplied by 1.1
	- SQUARE: In this shape, the base betting odds are multipled by 1.05
4. In Track Selection, there is also distance which governs number of steps the horses take.
5. In Track Selection, there is also Weather Conditions to choose from: WET, DRY, ICY.
	- DRY: all horses in the race get a +0.1 in confidence level
	- WET: There is no change to horses
	- ICY: all horses in the race get a -0.3 in confidence level
6. In Horse Selection, there is Breed Selection from: Thoroughbred, Arabian horse, Standardbred, Italian Stallion, French Trotter.
	- STANDARDBRED: Confidence is given -0.1 AND Endurance is given -1
	- FRENCH TROTTER: Confidence is given -0.2
	- ITALIAN STALLION: Confidence is given +0.1 AND Endurance is given +1
	- AMERICAN QUARTER HORSE: Confidence is given +0.1
	- ARABIAN HORSE: Endurance is given + 1
	- THOROUGHBRED: No changes to base values
7. In Horse Selection, there is horse shoe selection from: LIGHTWEIGHT, REGULAR, BAR, TURBO.
	- REGULAR: NO CHANGES
	- LIGHTWEIGHT AND BAR: Confidence level is given +0.1
	- TURBO: Confidence level is given +0.3
8. In Horse Selection, there is saddle selection from: RANCH SADDLE, JUMPING SADDLE, FLAT RACING SADDLE.
	- RANCH SADDLE: Confidence level is given -0.2
	- JUMPING SADDLE: Confidence level is given +0.1
	- FLAT RACING SADDLE: Confidence level is given +0.2
9. In Horse Selection, there is also ability to select name, emoji symbol, endurance and confidence and all the above
10. In the race window, before starting the first race click place bet if you want to place bets
11. In the betting window, you will be given £1000 to spend on bets.
12. BEFORE BETTING INITIALLY, click refresh bets to see the odds.
13. Odds update dynamically after each race based on confidence, endurance, race wins, win ratio, track shape, and average speed of a horse.
14. There will be a list where you can see the odds for each horse. A horse with lower odds is more likely to win, hence lower odds are offered.
15. Once you place a bet you can see the placed bets, and also any past bets, on the list on the right of the screen.
16. AFTER placing all bets, click start race.
17. WHEN THE RACE IS OVER, CLICK REFRESH BETS to see the OUTCOME of your bets and how much money you now have.
18. It will show how much you lost or gained and whether the bet was successful or not.


SIDE NOTES:
I named the folder HorseRaceSimulation instead of HorseRaceSimulator but the project document did not state it was compulsory for that, and I followed all other naming conventions for the other files.

