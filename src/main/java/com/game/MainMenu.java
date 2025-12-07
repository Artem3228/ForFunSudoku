package com.game;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainMenu extends JPanel {

    private final Runnable newGameAction;
    private final Runnable settingsAction;
    private final Runnable exitAction;

    public MainMenu(Runnable newGameAction, Runnable settingsAction, Runnable exitAction) {
        this.newGameAction = newGameAction;
        this.settingsAction = settingsAction;
        this.exitAction = exitAction;

        setLayout(new BorderLayout());
        add(createHeader(), BorderLayout.NORTH);
        add(createButtonPanel(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel panel = new JPanel();
        JLabel title = new JLabel("Меню");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        panel.add(title);
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(100, 100, 100, 100));

        JButton newGameButton = createMenuButton("Новая игра");
        newGameButton.addActionListener(e -> newGameAction.run());

        JButton settingsButton = createMenuButton("Настройки");
        settingsButton.addActionListener(e -> settingsAction.run());

        JButton exitButton = createMenuButton("Выход");
        exitButton.addActionListener(e -> exitAction.run());

        panel.add(newGameButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(settingsButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(exitButton);

        return panel;
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(200, 40));
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }
}
