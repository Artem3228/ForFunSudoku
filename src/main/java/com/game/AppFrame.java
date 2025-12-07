package com.game;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class AppFrame extends JFrame {

    private static final String CARD_MENU = "menu";
    private static final String CARD_GAME = "game";

    private final CardLayout cardLayout;
    private final JPanel cardPanel;
    private final GameApplication gamePanel;
    private final MainMenu mainMenuPanel;

    public AppFrame() {
        setTitle("Динамическое судоку");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        gamePanel = new GameApplication(this::showMenu);
        mainMenuPanel = new MainMenu(this::startNewGame, this::openSettings, this::exitGame);

        cardPanel.add(mainMenuPanel, CARD_MENU);
        cardPanel.add(gamePanel, CARD_GAME);
        gamePanel.startNewGame();

        setContentPane(cardPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void startNewGame() {
        gamePanel.startNewGame();
        cardLayout.show(cardPanel, CARD_GAME);
        pack();
    }

    private void showMenu() {
        cardLayout.show(cardPanel, CARD_MENU);
        pack();
    }

    private void openSettings() {
        JOptionPane.showMessageDialog(this,
                "Настройки будут добавлены позже.",
                "Настройки",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void exitGame() {
        dispose();
        System.exit(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AppFrame::new);
    }
}
