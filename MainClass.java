import java.nio.file.Paths;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;

import java.util.Scanner;
public class MainClass extends Application
{
    public int roundleft = 3;
    public int totalleft = 13;
    public boolean[] hold = {true, true, true, true, true}; // Used to determine which dice to roll
    public String track1 = "audio/Malkuth Battle1.mp3";
    public String track2 = "audio/Library of Ruina OST - Malkuth Battle Theme 2.mp3";
    public String track3 = "audio/Malkuth battle 3.mp3";
    public String effect1 = "audio/Library of Ruina SFX - Click Dice Roll Finger Snap.mp3";
    Music music = new Music();
    AudioClip rollSFX = new AudioClip(Paths.get(effect1).toUri().toString());
    @Override
    public void start(Stage YahtzeeStage)
    {
        
        music.playSong(track1);

        
        // Roll Button Set Up

        Button RollButton = new Button("Roll");
        RollButton.setPrefSize(1500,150);
        TextField ResultField = new TextField("Dice:");
        ResultField.setEditable(false);
        ResultField.setAlignment(Pos.CENTER);
        GridPane DiceGrid = new GridPane();
        int[] dice_vals = new int[5];
        Button[] DiceLabel = new Button[5];
        Button[][] ScoreButtons = new Button[2][7];
        
        final String[] dice_symbols = { // Used as the visual representation of the dice rolls
            "⚀", "⚁", "⚂", "⚃", "⚄", "⚅"
        };

        dice dice1 = new dice(); // Creates an instance of the dice class

        // Sets up the dice buttons

        for (int i = 0; i < 5; i++) 
        {
            DiceLabel[i] = new Button("?");

            DiceLabel[i].setPrefSize(300, 150);
            DiceLabel[i].setStyle("-fx-font-size: 125px;");

            DiceGrid.add(DiceLabel[i], i, 0);
        }

        TextField OptionField = new TextField("Options:");
        OptionField.setEditable(false);
        OptionField.setAlignment(Pos.CENTER);
        GridPane buttonGrid = new GridPane();

        // Used to determine if a score has been used or not
        boolean[][] buttonUsed ={ 
            {false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false}
        }; 

        // Sets up scoring buttons
        String[][] buttonLabels = 
        {
            {"Ones", "Twos", "Threes", "Fours", "Fives", "Sixes", "Chance"},
            {"3 of a Kind", "4 of a Kind", "Full House", "Small Straight", "Large Straight", "Yahtzee", "Bonus"}
        };
        for (int row = 0; row < buttonLabels.length; row++) 
        {
            for (int col = 0; col < buttonLabels[row].length; col++) 
            {
                ScoreButtons[row][col] = new Button(buttonLabels[row][col]);
                ScoreButtons[row][col].setPrefSize(225, 150);
                buttonGrid.add(ScoreButtons[row][col], col, row);
            }
        }

        // Visuals Setup for points and rolls left
        TextField PointField = new TextField("Points:");
        PointField.setEditable(false);
        PointField.setAlignment(Pos.CENTER);
        TextField PointDisplay = new TextField("0");
        PointDisplay.setEditable(false);
        PointDisplay.setAlignment(Pos.CENTER);
        PointDisplay.textProperty().addListener((obs, oldScore, newScore) -> {
            int currentPoints = Integer.parseInt(newScore);
            if (currentPoints >= 150){
                music.playSong(track3);
            }else if(currentPoints >= 100){
                music.playSong(track2);
            }
        });
        TextField RollsLeft = new TextField("Rolls Left This Round:");
        RollsLeft.setEditable(false);
        RollsLeft.setAlignment(Pos.CENTER);
        TextField RollsLeft2 = new TextField("Rounds Left:");
        RollsLeft2.setEditable(false);
        RollsLeft2.setAlignment(Pos.CENTER);
        TextField RollsLeftNumber = new TextField(String.valueOf((roundleft)));
        RollsLeftNumber.setEditable(false);
        RollsLeftNumber.setAlignment(Pos.CENTER);
        TextField RollsLeftNumber2 = new TextField(String.valueOf(totalleft));
        RollsLeftNumber2.setEditable(false);
        RollsLeftNumber2.setAlignment(Pos.CENTER);
        RollsLeftNumber.setPrefWidth(150);
        RollsLeftNumber2.setPrefWidth(150);
        HBox.setHgrow(RollsLeft, Priority.ALWAYS);
        HBox.setHgrow(RollsLeft2, Priority.ALWAYS);
        HBox.setHgrow(RollsLeftNumber, Priority.ALWAYS);
        HBox.setHgrow(RollsLeftNumber2, Priority.ALWAYS);
        HBox RollsLeftBox = new HBox(0, RollsLeftNumber, RollsLeftNumber2);
        HBox RollsLeftDisplay = new HBox(0, RollsLeft, RollsLeft2);
        VBox vbox = new VBox(10, PointField, PointDisplay, RollsLeftDisplay, RollsLeftBox, 
            RollButton, ResultField, DiceGrid, OptionField, buttonGrid);
        Scene scene = new Scene(vbox, 1500, 1000);
        YahtzeeStage.setScene(scene);

        Scanner newScanner=new Scanner(System.in);

        String user="";
        do{
            System.out.print("Enter your username: ");
            user=newScanner.nextLine();
        }while(user.length()<1);

        YahtzeeStage.setTitle(user+"'s Yahtzee");
        YahtzeeStage.show();
        RollButton.setOnAction(event -> {
            if(roundleft >= 1 && totalleft > 0)
            {
                rollSFX.play();
                updateDice(roundleft, totalleft, dice_symbols, DiceLabel, dice1, hold);
                roundleft--;
                RollsLeftNumber.setText(String.valueOf((roundleft)));
                RollsLeftNumber2.setText(String.valueOf(totalleft));
            }
        });

        ScoreButtons[0][0].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,0,0,"ones", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[0][1].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,0,1,"twos", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[0][2].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,0,2,"threes", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[0][3].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,0,3,"fours", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[0][4].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,0,4,"fives", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[0][5].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,0,5,"sixes", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[0][6].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,0,6,"Chance", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[1][0].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,1,0,"ThreeOfAKind", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[1][1].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,1,1,"FourOfAKind", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[1][2].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,1,2,"FullHouse", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[1][3].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,1,3,"SmallStraight", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[1][4].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,1,4,"LargeStraight", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[1][5].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,1,5,"Yahtzee", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        ScoreButtons[1][6].setOnAction(e -> updateScorecards(buttonLabels, buttonUsed, dice1, PointDisplay, ScoreButtons,1,6,"Bonus", RollsLeftNumber, RollsLeftNumber2, DiceLabel));
        DiceLabel[0].setOnAction(e -> updateHold(hold, DiceLabel, 0));
        DiceLabel[1].setOnAction(e -> updateHold(hold, DiceLabel, 1));
        DiceLabel[2].setOnAction(e -> updateHold(hold, DiceLabel, 2));
        DiceLabel[3].setOnAction(e -> updateHold(hold, DiceLabel, 3));
        DiceLabel[4].setOnAction(e -> updateHold(hold, DiceLabel, 4));
    }
    public static void main(String[] args) // Main Method
    {
        launch(args);
    }
    public void updateHold(boolean[] hold, Button[] DiceLabel, int index) // Event that updates the dice to be held during a ro
    {
        if (!DiceLabel[index].getText().equals("?"))
            if (hold[index])
            {
                hold[index] = false;
                DiceLabel[index].setStyle("-fx-font-size: 125px; -fx-background-color: red;");
            }
            else if (!hold[index])
            {
                hold[index] = true;
                DiceLabel[index].setStyle("-fx-font-size: 125px;");
            }
    }
    
    public void updateDice(int dicevariable, int dicevariablename, String[] dice_symbols, Button[] DiceLabel, dice dice1, boolean[] hold) // Event that runs when the roll button is pressed. Used to update the dice visual.
    {
        String DiceLabelCurrentText = String.valueOf(DiceLabel[0].getText());

        if (DiceLabelCurrentText.equals("?") && dicevariable == 4) 
        {
            for (int i = 0; i < hold.length; i++)
            {
                hold[i] = true;
                DiceLabel[i].setStyle("-fx-font-size: 125px;");
            }
        }

        if(dicevariable==0)
        {
            dice1.resetDice();
            for(int c=1;c<=DiceLabel.length;c++){
                DiceLabel[c-1].setText("?");
            }
        }
        dice1.diceRoll(hold);
        int[] dice_vals = dice1.getResults();
        dice1.displayResults();
        for (int i = 0; i < 5; i++) 
        {
            DiceLabel[i].setText(dice_symbols[dice_vals[i]-1]);
        }    
    }

    //Scorecard update methods.
    public void updateScorecards(String[][] buttonLabels, boolean[][] buttonUsed, dice dice1, TextField PointDisplay, Button[][] ScoreButtons, int row, int col, String checker, TextField RollsLeftNumber, TextField RollsLeftNumber2, Button[] DiceLabel){
        if (totalleft <= 0)
        {
            return;
        }
        if ((buttonUsed[row][col] == false) && !(row == 1 && col == 6))
        {   
            buttonUsed[row][col] = true;
            int val = dice1.checkDice(checker);
            ScoreButtons[row][col].setStyle("-fx-background-color: red;");
            int currentPoints = Integer.parseInt(PointDisplay.getText());
            PointDisplay.setText(String.valueOf(currentPoints + val));
            roundleft = 3;
            totalleft--;
            RollsLeftNumber.setText(String.valueOf(((roundleft))));
            RollsLeftNumber2.setText(String.valueOf(totalleft));
            for (int i = 0; i < 5; i++)
            {
                DiceLabel[i].setText("?");
            }
            dice1.resetDice();
        }
        else if ((buttonUsed[row][col] == false) && (row == 1 && col == 6) && (buttonUsed[1][5] == true))
        {  
            int val = dice1.checkDice("Yahtzee");
            int currentPoints = Integer.parseInt(PointDisplay.getText());
            PointDisplay.setText(String.valueOf(currentPoints + val));
            roundleft = 3;
            totalleft--;
            RollsLeftNumber.setText(String.valueOf(((roundleft))));
            RollsLeftNumber2.setText(String.valueOf(totalleft));
            for (int i = 0; i < 5; i++)
            {
                DiceLabel[i].setText("?");
            }
            dice1.resetDice();
        }
        else
        {    
            return;
        }
        if(totalleft <= 0) return;
        roundleft = 3;
        dice1.resetDice();
        for (int i = 0; i < 5; i++)
        {
            DiceLabel[i].setText("?");
            hold[i] = true;
            DiceLabel[i].setStyle("-fx-font-size: 125px;");
        }
        
    }
}

