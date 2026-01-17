// frontend

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RPSGUI extends JFrame implements ActionListener {
    // player buttons
    JButton rockButton, paperButton, scissorsButton;

    // display choice of computer
    JLabel computerChoice;

    // display score of player and computer
    JLabel computerScoreLabel, playerScoreLabel;

    // backend obj
    RPS rockPaperScissors;

    public RPSGUI(){
        // invoke jframe constructor, add title to GUI
        super("Stolen RPS Idea");

        // set size of GUI
        setSize(450, 574);

        // set layout to null to disable layout management so we can use absolute positioning for elements
        setLayout(null);

        // terminate JVM when closing GUI
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // set GUI to center of screen for each launch
        setLocationRelativeTo(null);

        // initialize backend obj
        rockPaperScissors = new RPS();

        // add GUI components
        addGuiComponents();
    }

    private void addGuiComponents() {
        // create computer score label
        computerScoreLabel = new JLabel("Computer: 0");

        // set x/y coordinates and width/height values
        computerScoreLabel.setBounds(0, 43, 450, 30);

        // set font
        computerScoreLabel.setFont(new Font("Serif", Font.BOLD, 30));

        // place text in center
        computerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // add to GUI
        add(computerScoreLabel);

        // add computer's choice
        computerChoice = new JLabel("?");
        computerChoice.setBounds(175, 118, 98, 81);
        computerChoice.setFont(new Font("Serif", Font.PLAIN, 20));
        computerChoice.setHorizontalAlignment(SwingConstants.CENTER);

        // create red border around
        computerChoice.setBorder(BorderFactory.createLineBorder(Color.RED));
        add(computerChoice);

        // create player score label
        playerScoreLabel = new JLabel("Player: 0");
        playerScoreLabel.setBounds(0, 317, 450, 30);
        playerScoreLabel.setFont(new Font("Serif", Font.BOLD, 20));
        playerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(playerScoreLabel);

        // player buttons

        // rock button
        rockButton = new JButton("Rock");
        rockButton.setBounds(40, 387, 105, 81);
        rockButton.setFont(new Font("Serif", Font.PLAIN, 18));
        rockButton.addActionListener(this);
        add(rockButton);

        // paper button
        paperButton = new JButton("Paper");
        paperButton.setBounds(165, 387, 105, 81);
        paperButton.setFont(new Font("Serif", Font.PLAIN, 18));
        paperButton.addActionListener(this);
        add(paperButton);

        // scissors button
        scissorsButton = new JButton("Scissors");
        scissorsButton.setBounds(290, 387, 105, 81);
        scissorsButton.setFont(new Font("Serif", Font.PLAIN, 18));
        scissorsButton.addActionListener(this);
        add(scissorsButton);
    }

    // display message dialog which will show winner and a try again button to play again
    private void showDialog(String message) {
        JDialog resultDialog = new JDialog(this, "Result", true);
        resultDialog.setSize(227, 124);
        resultDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        resultDialog.setResizable(false);

        // message label
        JLabel resultLabel = new JLabel(message);
        resultLabel.setFont(new Font("Serif", Font.BOLD, 18));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultDialog.add(resultLabel, BorderLayout.CENTER);

        // try again button
        JButton tryAgainButton = new JButton("Try again?");
        tryAgainButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                // reset computer choice
                computerChoice.setText("?");

                // close dialog box so user can choose again
                resultDialog.dispose();
            }
        });
        resultDialog.add(tryAgainButton, BorderLayout.SOUTH);

        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // get player choice
        String playerChoice = e.getActionCommand().toString();

        // play RPS and store result into a string var
        String result = rockPaperScissors.playRPS(playerChoice);

        // load computer's choice
        computerChoice.setText(rockPaperScissors.getComputerChoice());

        // update score
        computerScoreLabel.setText("Computer: " + rockPaperScissors.getComputerScore());
        playerScoreLabel.setText("Player: " + rockPaperScissors.getPlayerScore());

        // display result dialog
        showDialog(result);
    }
}
