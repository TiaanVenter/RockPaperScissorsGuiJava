import javax.swing.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // instantiate RPSGUI object
                RPSGUI rockPaperScissorsGUI = new RPSGUI();

                // display GUI
                rockPaperScissorsGUI.setVisible(true);
            }
        });
    }
}
