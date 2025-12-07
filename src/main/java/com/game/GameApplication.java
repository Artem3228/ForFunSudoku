package com.game;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class GameApplication extends JPanel {

    private final SudokuGrid sudokuGrid;
    private final Runnable returnToMenuAction;
    private JButton[][] cellButtons;
    private JPanel sudokuPanel;
    private JPanel controlPanel;

    public GameApplication(Runnable returnToMenuAction) {
        this.sudokuGrid = new SudokuGrid();
        this.returnToMenuAction = returnToMenuAction;
        initializeUi();
    }

    private void initializeUi() {
        setLayout(new BorderLayout());

        createSudokuPanel();
        createControlPanel();
    }

    private void createSudokuPanel() {
        sudokuPanel = new JPanel(new GridLayout(9, 9));
        sudokuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cellButtons = new JButton[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(50, 50)); // 50 пикселей
                button.setFont(new Font("Arial", Font.BOLD, 18));
                button.setBackground(Color.WHITE);
                button.setOpaque(true);
                button.setBorder(createCellBorder(i, j));
                int value = sudokuGrid.getCellValue(i, j);
                if (value != 0) {
                    button.setText(String.valueOf(value));
                    if (sudokuGrid.isCellFixed(i, j)) {
                        button.setForeground(Color.BLUE);
                        button.setEnabled(false);
                    }
                }
                final int row = i;
                final int col = j;
                button.addActionListener(e -> cellClicked(row, col));

                cellButtons[i][j] = button;
                sudokuPanel.add(button);
            }
        }
        add(sudokuPanel, BorderLayout.CENTER);
    }

    private void createControlPanel() {

        controlPanel = new JPanel();

        JButton newGameButton = new JButton("Новая игра");
        newGameButton.addActionListener(e -> newGame());

        JButton checkButton = new JButton("Проверить");
        checkButton.addActionListener(e -> checkSolution());

        JButton exitButton = new JButton("Вернуться в меню");
        exitButton.addActionListener(e -> returnToMenu());

        controlPanel.add(newGameButton);
        controlPanel.add(checkButton);
        controlPanel.add(exitButton);

        add(controlPanel, BorderLayout.SOUTH);
    }

    private void cellClicked(int row, int col) {
        String input = JOptionPane.showInputDialog(this,
                "Введите число (1-9) или 0 для очистки",
                "Ввод числа",
                JOptionPane.QUESTION_MESSAGE);
        if (input == null) {
            return; // Пользователь отменил ввод
        }
        try {
            int value = Integer.parseInt(input);
            if (value >= 0 && value <= 9) {
                if (sudokuGrid.setCellValue(row, col, value)) {
                    updateCellDisplay(row, col, value);
                }
            }
        } catch (NumberFormatException e) {
            // Игнорируем некорректный ввод
        }
    }

    private void updateCellDisplay(int row, int col, int value) {
        JButton button = cellButtons[row][col];
        if (value == 0) {
            button.setText("");
        } else {
            button.setText(String.valueOf(value));
            button.setForeground(Color.BLACK);
        }
    }

    private void newGame() {
        sudokuGrid.generateNewPuzzle();
        refreshDisplay();
    }

    private void checkSolution() {
        if (sudokuGrid.isSolved()) {
            JOptionPane.showMessageDialog(this,
                    "Победа!",
                    "Вы решили судоку",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Вы решили неверно!",
                    "Немного не то",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void refreshDisplay() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                JButton button = cellButtons[i][j];
                button.setBorder(createCellBorder(i, j));
                int value = sudokuGrid.getCellValue(i, j);

                if (value != 0) {
                    button.setText(String.valueOf(value));
                    if (sudokuGrid.isCellFixed(i, j)) {
                        button.setForeground((Color.BLUE));
                        button.setEnabled(false);
                    } else {
                        button.setForeground(Color.BLACK);
                        button.setEnabled(true);
                    }
                } else {
                    button.setText("");
                    button.setEnabled(true);
                }
            }
        }
    }

    private void returnToMenu() {
        if (returnToMenuAction != null) {
            returnToMenuAction.run();
        }
    }

    public void startNewGame() {
        newGame();
    }

    private static javax.swing.border.Border createCellBorder(int row, int col) {
        int top = (row % 3 == 0) ? 3 : 1;
        int left = (col % 3 == 0) ? 3 : 1;
        int bottom = (row == 8) ? 3 : 1;
        int right = (col == 8) ? 3 : 1;
        return BorderFactory.createMatteBorder(top, left, bottom, right, Color.GRAY);
    }
}
