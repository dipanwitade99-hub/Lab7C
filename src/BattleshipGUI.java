import javax.swing.*;
import java.awt.*;

public class BattleshipGUI extends JFrame {
    private JButton[][] buttons = new JButton[Board.SIZE][Board.SIZE];
    private Board board = new Board();
    private int missCounter = 0, strikeCounter = 0, totalMiss = 0, totalHit = 0;

    private JLabel missLabel = new JLabel("MISS: 0");
    private JLabel strikeLabel = new JLabel("STRIKE: 0");
    private JLabel totalMissLabel = new JLabel("TOTAL MISS: 0");
    private JLabel totalHitLabel = new JLabel("TOTAL HIT: 0");

    public BattleshipGUI() {
        setTitle("Battleship Game");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        JPanel boardPanel = new JPanel(new GridLayout(Board.SIZE, Board.SIZE));
        for (int i = 0; i < Board.SIZE; i++) {
            for (int j = 0; j < Board.SIZE; j++) {
                JButton btn = new JButton("~");
                btn.setFont(new Font("Arial", Font.BOLD, 20));
                btn.setBackground(Color.CYAN);
                final int row = i, col = j;
                btn.addActionListener(e -> fire(row, col, btn));
                buttons[i][j] = btn;
                boardPanel.add(btn);
            }
        }


        JPanel statusPanel = new JPanel(new GridLayout(2, 2));
        statusPanel.add(missLabel);
        statusPanel.add(strikeLabel);
        statusPanel.add(totalMissLabel);
        statusPanel.add(totalHitLabel);


        JPanel controlPanel = new JPanel();
        JButton playAgain = new JButton("Play Again");
        playAgain.addActionListener(e -> restart());
        JButton quit = new JButton("Quit");
        quit.addActionListener(e -> System.exit(0));
        controlPanel.add(playAgain);
        controlPanel.add(quit);

        add(boardPanel, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    private void fire(int row, int col, JButton btn) {
        btn.setEnabled(false);
        char result = board.fireAt(row, col);

        if (result == 'H') {
            btn.setText("X");
            btn.setBackground(Color.RED);
            totalHit++;
            missCounter = 0;
        } else if (result == 'X') {
            btn.setText("X");
            btn.setBackground(Color.RED);
            totalHit++;
            JOptionPane.showMessageDialog(this, "Ship Sunk!");
        } else { // Miss
            btn.setText("M");
            btn.setBackground(Color.YELLOW);
            missCounter++;
            totalMiss++;
            if (missCounter >= 5) {
                strikeCounter++;
                missCounter = 0;
            }
        }

        updateLabels();

        if (strikeCounter >= 3) {
            JOptionPane.showMessageDialog(this, "You lose! Too many strikes.");
            restart();
        } else if (board.allShipsSunk()) {
            JOptionPane.showMessageDialog(this, "You win! All ships sunk.");
            restart();
        }
    }

    private void updateLabels() {
        missLabel.setText("MISS: " + missCounter);
        strikeLabel.setText("STRIKE: " + strikeCounter);
        totalMissLabel.setText("TOTAL MISS: " + totalMiss);
        totalHitLabel.setText("TOTAL HIT: " + totalHit);
    }

    private void restart() {
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to play again?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            board = new Board();
            missCounter = strikeCounter = totalMiss = totalHit = 0;
            for (int i = 0; i < Board.SIZE; i++) {
                for (int j = 0; j < Board.SIZE; j++) {
                    buttons[i][j].setText("~");
                    buttons[i][j].setEnabled(true);
                    buttons[i][j].setBackground(Color.CYAN);
                }
            }
            updateLabels();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BattleshipGUI());
    }
}