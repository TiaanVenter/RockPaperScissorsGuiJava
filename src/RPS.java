// backend

import java.util.Random;

public class RPS {
    // all choices the computer can choose
    private static final String[] computerChoices = {"Rock", "Paper", "Scissors"};

    // store computer choice so we can retrieve the value and display to frontend
    private String computerChoice;

    public String getComputerChoice() {
        return computerChoice;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public int getComputerScore() {
        return computerScore;
    }

    // store the scores so we can retrieve values and display on frontend
    private int playerScore, computerScore;

    // rng for computer choice
    private Random random;

    // constructor - to initialize random obj
    public RPS(){
        random = new Random();
    }

    // call this method to begin game
    // playerChoice - choice made by player, e.g. R, P or S
    // method returns result of the game (i.e. computer win, player win, draw)
    public String playRPS(String playerChoice) {
        // generate computer choice
        computerChoice = computerChoices[random.nextInt(computerChoices.length)];

        // contains returning msg indicating result of the game
        String result;

        // evaluate winner
        if(computerChoice.equals("Rock")){
            if(playerChoice.equals("Paper")){
                result = "Player Wins!";
                playerScore++;
            } else if(playerChoice.equals("Scissors")){
                result = "Computer Wins :(";
                computerScore++;
            } else {
                result = "Draw";
            }
        } else if(computerChoice.equals("Paper")){
            if(playerChoice.equals("Scissors")){
                result = "Player Wins!";
                playerScore++;
            } else if(playerChoice.equals("Rock")){
                result = "Computer Wins :(";
                computerScore++;
            } else {
                result = "Draw";
            }
        } else {
            if(playerChoice.equals("Rock")){
                result = "Player Wins!";
                playerScore++;
            } else if(playerChoice.equals("Paper")){
                result = "Computer Wins :(";
                computerScore++;
            } else {
                result = "Draw";
            }
        }

        return result;
    }
}
