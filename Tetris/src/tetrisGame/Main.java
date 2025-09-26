package tetrisGame;

import javax.swing.*;

import tetrisController.GameLoop;
import tetrisView.MainMenu;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tetris");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 700);
            frame.setLocationRelativeTo(null);

            CardLayout cardLayout = new CardLayout();
            JPanel mainPanel = new JPanel(cardLayout);

            // Menü erstellen
            MainMenu menu = new MainMenu(() -> {
                GameLoop game = new GameLoop(() -> {
                    cardLayout.show(mainPanel, "menu");
                });
                mainPanel.add(game.getView(), "game");
                cardLayout.show(mainPanel, "game");
            });

            mainPanel.add(menu, "menu");

            frame.setContentPane(mainPanel);
            frame.setVisible(true);
        });
    }
}
