
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyGame extends JFrame implements ActionListener {

    // ---------------- GUI VARIABLES ----------------

    JLabel heading, scoreboard;
    Font font = new Font("", Font.BOLD, 40);
    JPanel mainpanel;
    JButton[] btn = new JButton[9];

    // Game images
    ImageIcon oicon, xicon;


    // ---------------- SCOREBOARD VARIABLES ----------------

    int player0Wins;
    int playerXWins;
    int draws;


    // ---------------- GAME VARIABLES ----------------

    // 2 = Empty, 0 = Player 0, 1 = Player X
    int[] gameChances = {2, 2, 2, 2, 2, 2, 2, 2, 2};

    // Player 0 starts first
    int activePlayer = 0;

    // All 8 possible winning combinations
    int[][] wps = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8},
            {0, 3, 6},
            {1, 4, 7},
            {2, 5, 8},
            {0, 4, 8},
            {2, 4, 6}
    };

    int winner = 2;

    // Tracks whether the game has ended
    boolean gameover = false;


    // ---------------- CONSTRUCTORS ----------------

    // First application launch: all scores start at zero
    MyGame() {
        this(0, 0, 0);
    }

    // Used when restarting a game to preserve scores
    MyGame(int player0Wins, int playerXWins, int draws) {

        this.player0Wins = player0Wins;
        this.playerXWins = playerXWins;
        this.draws = draws;

        setTitle("Tic-Tac-Toe");

        // Set application icon
        ImageIcon icon = new ImageIcon("src/images/icon.png");
        setIconImage(icon.getImage());

        setSize(650, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createGUI();

        setVisible(true);
    }


    // ---------------- CREATE GUI ----------------

    private void createGUI() {

        setLayout(new BorderLayout());

        // Heading
        heading = new JLabel("Tic Tac Toe");
        heading.setFont(font);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        add(heading, BorderLayout.NORTH);


        // Scoreboard
        scoreboard = new JLabel(
                "Player 0 Wins: " + player0Wins
                        + "     Player X Wins: " + playerXWins
                        + "     Draws: " + draws
        );

        scoreboard.setFont(new Font("", Font.BOLD, 20));
        scoreboard.setHorizontalAlignment(SwingConstants.CENTER);
        add(scoreboard, BorderLayout.SOUTH);


        // Main game panel
        mainpanel = new JPanel();
        mainpanel.setLayout(new GridLayout(3, 3));


        // Load and resize O and X images
        oicon = new ImageIcon(
                new ImageIcon("src/images/o.png")
                        .getImage()
                        .getScaledInstance(120, 120, Image.SCALE_SMOOTH)
        );

        xicon = new ImageIcon(
                new ImageIcon("src/images/x.png")
                        .getImage()
                        .getScaledInstance(120, 120, Image.SCALE_SMOOTH)
        );


        // Create 9 buttons
        for (int i = 0; i < 9; i++) {

            btn[i] = new JButton();
            btn[i].setFont(font);

            // Register button click listener
            btn[i].addActionListener(this);

            // Store button position
            btn[i].setName(String.valueOf(i));

            mainpanel.add(btn[i]);
        }

        add(mainpanel, BorderLayout.CENTER);
    }


    // ---------------- HANDLE BUTTON CLICKS ----------------

    @Override
    public void actionPerformed(ActionEvent e) {

        // Identify clicked button
        JButton currentButton = (JButton) e.getSource();

        String nameStr = currentButton.getName();

        System.out.println("Clicked button: " + nameStr);

        // Convert button name into integer position
        int name = Integer.parseInt(nameStr);


        // Check whether game is already over
        if (gameover == true) {

            JOptionPane.showMessageDialog(
                    this, "Game already over....."
            );

            return;
        }


        // Check whether position is already occupied
        if (gameChances[name] != 2) {

            JOptionPane.showMessageDialog(
                    this, "Position already occupied"
            );

            return;
        }


        // ---------------- PLAYER TURN ----------------

        if (activePlayer == 0) {

            currentButton.setIcon(oicon);

            gameChances[name] = activePlayer;

            activePlayer = 1;

        } else {

            currentButton.setIcon(xicon);

            gameChances[name] = activePlayer;

            activePlayer = 0;
        }


        // ---------------- CHECK WINNER ----------------

        for (int[] temp : wps) {

            // Check whether all three positions contain the same player
            if ((gameChances[temp[0]] == gameChances[temp[1]])
                    && (gameChances[temp[1]] == gameChances[temp[2]])
                    && (gameChances[temp[2]] != 2)) {

                winner = gameChances[temp[0]];

                gameover = true;


                // Update winner's score
                if (winner == 0) {
                    player0Wins++;
                } else {
                    playerXWins++;
                }


                // Update scoreboard display
                scoreboard.setText(
                        "Player 0 Wins: " + player0Wins
                                + "     Player X Wins: " + playerXWins
                                + "     Draws: " + draws
                );


                // Display winner message
                String message = (winner == 0)
                        ? "Player 0 has won the game"
                        : "Player X has won the game";

                JOptionPane.showMessageDialog(this, message);


                // Ask whether players want to restart
                int i = JOptionPane.showConfirmDialog(
                        this, "Do you want to play more ?"
                );

                if (i == JOptionPane.YES_OPTION) {

                    this.dispose();
                    new MyGame(player0Wins, playerXWins, draws);

                } else if (i == JOptionPane.NO_OPTION) {

                    System.exit(0);
                }

                return;
            }
        }


        // ---------------- CHECK DRAW ----------------

        int c = 0;

        // Check whether any empty position remains
        for (int x : gameChances) {

            if (x == 2) {
                c++;
                break;
            }
        }


        // No empty position and no winner means draw
        if (c == 0 && gameover == false) {

            gameover = true;

            // Increase draw count
            draws++;


            // Update scoreboard display
            scoreboard.setText(
                    "Player 0 Wins: " + player0Wins
                            + "     Player X Wins: " + playerXWins
                            + "     Draws: " + draws
            );


            JOptionPane.showMessageDialog(this, "Its a DRAW");

            int j = JOptionPane.showConfirmDialog(
                    this, "Play more ??"
            );

            if (j == JOptionPane.YES_OPTION) {

                this.dispose();
                new MyGame(player0Wins, playerXWins, draws);

            } else if (j == JOptionPane.NO_OPTION) {

                System.exit(0);
            }
        }
    }
}
